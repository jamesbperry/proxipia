# Network setup for the Newton

How to put a MessagePad 2100 with a Lucent WaveLAN card on the air, and let it reach the
Proxipia proxy on a Mac and nothing else.

Commands here are for a GL.iNet travel router (the GL-AR300M) running its OpenWrt-based
firmware. Names such as `radio0` and `guest2g` differ between models and firmware versions:
each section starts with a command that shows yours.

**How far this has been tried:** the Wi-Fi settings for the card and the ROM dump were done
on the real hardware. The upstream link by `uci` took the router's networks down (see
"When it goes wrong"). The firewall rule is written from OpenWrt's rules and has not been
confirmed on the router.

## The picture

    Newton  ))) open 2.4 GHz guest network (((  travel router  ))) home Wi-Fi (((  Mac
    WaveLAN card, 802.11b, no encryption        one rule: TCP to the Mac, port 8081

- The Newton's card only does 802.11b and no modern encryption, so it needs an **open**
  network. The router's **guest** network is the place for it: guests cannot reach the
  router's admin page or each other.
- The router joins your **home Wi-Fi** as a client. The Mac is on the home network.
- The router's firewall lets the guest network reach **one address and port**: the proxy.
- Anyone in range can still listen to an open network. See "What this protects".

## 1. Getting into the router

    ssh root@192.168.8.1

Do every step from the router's main (password-protected) Wi-Fi or from a cable in its LAN
port. Never from the guest network: a mistake there locks you out.

## 2. A guest network the Newton can join

See what is there:

    uci show wireless | grep -E "=wifi-(device|iface)|ssid|encryption|legacy|disabled|mode|channel"

Then, with your own names in place of `radio0` and `guest2g`:

    uci set wireless.radio0.legacy_rates='1'
    uci set wireless.radio0.htmode='HT20'

    uci set wireless.guest2g.disabled='0'
    uci set wireless.guest2g.ssid='NewtonNet'
    uci set wireless.guest2g.encryption='none'
    uci -q delete wireless.guest2g.key

    uci commit wireless
    wifi reload

What each setting is for:

- `legacy_rates='1'` turns the 802.11b speeds back on. OpenWrt switches them off by
  default, and without them the card cannot join. **This is the one that matters most.**
- `htmode='HT20'` keeps the radio to a plain 20 MHz channel.
- `encryption='none'` makes the network open. A leftover `key` is ignored when the
  encryption is `none`; deleting it is only tidiness.
- `hwmode='11g'` in the output is fine. It only means the 2.4 GHz band.
- Leave `isolate` on for the guest network. It keeps guests away from each other, and the
  Mac is not on this network.

Things that undo this:

- **Saving the Wi-Fi page in the router's web dashboard** can rewrite these settings,
  `legacy_rates` above all. Check them again after any change made there.
- **A firmware update** may reset them.

To check, on the router:

    iwinfo                                   # the guest network, encryption "none"
    iw dev wlan0-1 station dump              # who has joined (interface name from iwinfo)
    cat /tmp/dhcp.leases                     # who has been given an address

The Newton shows up in the station list as soon as its card is powered, but it only asks
for an address when something opens its Internet connection. Until then it is missing from
the lease list and from the dashboard's client list, even though it says it is connected.

## 3. Joining the home Wi-Fi

**Use the dashboard's Repeater page** (`http://192.168.8.1`) to join your home network.
Then run the commands in section 2 again, since the dashboard may have reset them.

Why not `uci`: the GL-AR300M has **one radio**. It is the Newton's access point and the
client of your home network at the same time, and when the client side cannot connect, the
access points on that radio do not start. A mistyped password by `uci` therefore takes away
both of the router's own networks. The dashboard handles that case.

What one radio means:

- The guest network uses **the home network's channel**. Do not set a fixed channel on the
  router. If your home network is on channel 12 or 13, the WaveLAN card may not see the
  guest network: move the home router to a channel from 1 to 11.
- The home network must offer **2.4 GHz** with **WPA2**. This router cannot join a network
  that is 5 GHz only or WPA3 only.
- If your home network also uses 192.168.8.x addresses, change the travel router's own
  range first, or nothing will route.

For reference, the `uci` form on a router with a second radio:

    uci set wireless.upstream=wifi-iface
    uci set wireless.upstream.device='radio1'
    uci set wireless.upstream.mode='sta'
    uci set wireless.upstream.network='wwan'
    uci set wireless.upstream.ssid='YourHomeNetwork'
    uci set wireless.upstream.encryption='psk2'
    uci set wireless.upstream.key='your-wifi-password'
    uci set network.wwan=interface
    uci set network.wwan.proto='dhcp'
    uci show firewall | grep "name='wan'"          # note the zone's index N
    uci add_list firewall.@zone[N].network='wwan'
    uci commit
    wifi reload
    /etc/init.d/network reload
    /etc/init.d/firewall restart

`ifstatus wwan` then shows the link. `"code": "NO_DEVICE"` there means no Wi-Fi interface is
attached to it: a wrong radio name, or a client that never connected.

## 4. Two addresses to write down

On the router, its address on the home network:

    ifstatus wwan | grep '"address"'

On the Mac, its address on the home network:

    ipconfig getifaddr en0

Give both a fixed address on your home router (a DHCP reservation). The firewall rule and
the Newton's Prefs point at the Mac's address, and the proxy's `--allow-client` option
points at the router's.

## 5. First make it work with everything open

Start the proxy on the Mac so the network can reach it (see `RUNNING.md`), write the Mac's
address in the Newton's Prefs, and load a page from the guest network.

If that fails, the firewall is not the problem yet. Look at the Log in the Newton app, and
at the station and lease lists from section 2.

## 6. Then close everything but the proxy

See the names your router uses:

    uci show firewall | grep -E "=zone|=forwarding|\.name=|\.src=|\.dest=|\.network="

Find the guest zone's name (often `guestzone` or `guest`) and the forwarding entry from it
to `wan` (often `firewall.guestzone_fwd`, or an unnamed `firewall.@forwarding[N]`). With
your own names in their place:

    uci delete firewall.guestzone_fwd

    uci set firewall.newton_proxy=rule
    uci set firewall.newton_proxy.name='Newton-to-proxy'
    uci set firewall.newton_proxy.src='guestzone'
    uci set firewall.newton_proxy.dest='wan'
    uci set firewall.newton_proxy.dest_ip='MAC_HOME_ADDRESS'
    uci set firewall.newton_proxy.dest_port='8081'
    uci set firewall.newton_proxy.proto='tcp'
    uci set firewall.newton_proxy.target='ACCEPT'

    uci commit firewall
    /etc/init.d/firewall restart

This touches the guest zone only. The router's main network keeps its internet access and
the admin page.

Check both halves:

- **Allowed:** the Newton still loads a page.
- **Blocked:** a phone on the guest network cannot open any website, and cannot open
  `http://192.168.8.1` either. The second depends on the guest zone having
  `input='REJECT'`, which the command above shows.

To undo it:

    uci delete firewall.newton_proxy
    uci set firewall.guestzone_fwd=forwarding
    uci set firewall.guestzone_fwd.src='guestzone'
    uci set firewall.guestzone_fwd.dest='wan'
    uci commit firewall
    /etc/init.d/firewall restart

## What this protects

- **Someone who joins the open network** can reach one thing: port 8081 on the Mac, which
  refuses any request without the key (see `RUNNING.md`).
- **Someone who only listens** can still read everything the Newton sends and receives.
  The Wi-Fi is unencrypted and so is the link to the proxy. The key proves who is asking;
  it hides nothing.
- **The home network** must let its clients talk to each other. Home networks do; hotel
  and some guest networks do not.

## When it goes wrong

**The Newton says it is connected, but the router does not list it.** Normal until the
Newton opens its Internet connection. Check `iw dev ... station dump` for its card. If it
is not there either, check `legacy_rates`, the open encryption and the network name.

**"Couldn't connect to the DHCP server" on the Newton.** The card never joined the
network: the same three things.

**Both of the router's networks have gone.** The upstream client could not connect. Plug
the Mac into the router's LAN port and switch the client off:

    ssh root@192.168.8.1
    uci set wireless.upstream.disabled='1'
    uci commit wireless
    wifi reload

Without a cable: hold the router's reset button for about 3 seconds. That restored the
default Wi-Fi here; the guest network and the upstream link then had to be set up again.
About 10 seconds is a full factory reset.

**To see why the upstream link fails**, from a cable:

    iwinfo
    logread | grep -i -E "wlan|assoc|auth|wpa|sta" | tail -30
    uci show wireless.upstream | grep -v key

The usual causes: the network name or password, `psk2` against a WPA3-only network, a
home network with no 2.4 GHz, or a second client entry left by the dashboard's repeater.

## Appendix: the ROM image for the Einstein emulator

Einstein needs a ROM image from your own MessagePad. With the Newton on the network:

1. Install `ROMDumper.pkg` on the Newton. It is in the Einstein repository under
   `Packages/ROMDumper/`.
2. Open ROM Dumper and tap Start. It opens the Internet connection and listens on port
   10080.
3. Find the Newton's address: match its card in `cat /tmp/dhcp.leases` on the router.
4. On the Mac: `nc NEWTON_ADDRESS 10080 > 717006` and wait for about 8 MB.
5. Check it: `md5 717006`. The US MessagePad 2x00 ROM gives
   `70dc5f5f3102e44f15dc93f356b98add`.

`717006` is Apple's part number for that ROM, and the file name Einstein looks for.
