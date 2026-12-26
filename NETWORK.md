# Connecting a Newton to a modern network

A worked example: a MessagePad 2100 with a Lucent WaveLAN card, connected through a travel
router so that it can reach the Proxipia proxy and nothing else.

The commands are for a GL.iNet GL-AR300M travel router running its OpenWrt-based firmware.
Interface names such as `radio0` and `guest2g` vary between models and firmware versions,
so each section begins with a command that shows the names on your device. Host-side
commands are shown for macOS.

**Verification status.** The Wi-Fi settings for the card and the ROM dump were performed on
real hardware. Configuring the upstream link with `uci` took the router's networks down
(see "Recovery"). The firewall rule is derived from OpenWrt's documentation and has not
been confirmed on the router.

## Topology

    Newton  ))) open 2.4 GHz guest network (((  travel router  ))) home Wi-Fi (((  host
    WaveLAN card, 802.11b, no encryption        one rule: TCP to the host, port 8081

- The Newton's card supports only 802.11b and no modern encryption, so it requires an
  **open** network. The router's **guest** network suits this: guest clients are isolated
  from the router's admin interface and from each other.
- The router joins your **home Wi-Fi** as a client. The host running the proxy is on the
  home network.
- The router's firewall permits the guest network to reach **one address and port**: the
  proxy.
- An open network can still be monitored by anyone in range. See "What this protects".

## 1. Access the router

    ssh root@192.168.8.1

Perform every step from the router's main (password-protected) Wi-Fi or over a cable to
its LAN port, never from the guest network: a mistake there locks you out.

## 2. Configure a guest network the Newton can join

Inspect the current configuration:

    uci show wireless | grep -E "=wifi-(device|iface)|ssid|encryption|legacy|disabled|mode|channel"

Then apply the following, substituting your own names for `radio0` and `guest2g`:

    uci set wireless.radio0.legacy_rates='1'
    uci set wireless.radio0.htmode='HT20'

    uci set wireless.guest2g.disabled='0'
    uci set wireless.guest2g.ssid='NewtonNet'
    uci set wireless.guest2g.encryption='none'
    uci -q delete wireless.guest2g.key

    uci commit wireless
    wifi reload

What each setting does:

- `legacy_rates='1'` re-enables the 802.11b data rates. OpenWrt disables them by default,
  and without them the card cannot associate. **This is the most important setting.**
- `htmode='HT20'` restricts the radio to a standard 20 MHz channel.
- `encryption='none'` makes the network open. A leftover `key` is ignored when encryption
  is `none`; deleting it is only housekeeping.
- `hwmode='11g'` in the output is expected. It simply indicates the 2.4 GHz band.
- Leave `isolate` enabled on the guest network. It keeps guest clients apart, and the host
  is not on this network.

These settings can be reverted without warning:

- **Saving the Wi-Fi page in the router's web dashboard** can overwrite them,
  `legacy_rates` in particular. Re-check after any change made there.
- **A firmware update** may reset them.

To verify, on the router:

    iwinfo                                   # the guest network, encryption "none"
    iw dev wlan0-1 station dump              # who has joined (interface name from iwinfo)
    cat /tmp/dhcp.leases                     # who has been given an address

The Newton appears in the station list as soon as its card is powered, but it requests an
address only when something opens its Internet connection. Until then it is absent from
the lease list and from the dashboard's client list, even though it reports itself as
connected.

## 3. Join the home Wi-Fi

**Use the dashboard's Repeater page** (`http://192.168.8.1`) to join your home network,
then repeat the commands in section 2, because the dashboard may have reset them.

Avoid `uci` for this step. The GL-AR300M has **a single radio**, which serves as the
Newton's access point and as the client of your home network simultaneously. When the
client side fails to connect, the access points on that radio do not start, so a mistyped
password entered through `uci` takes down both of the router's own networks. The dashboard
handles that failure gracefully.

Consequences of a single radio:

- The guest network shares **the home network's channel**. Do not set a fixed channel on
  the router. If your home network uses channel 12 or 13, the WaveLAN card may not see the
  guest network; move the home router to a channel between 1 and 11.
- The home network must offer **2.4 GHz** with **WPA2**. This router cannot join a network
  that is 5 GHz only or WPA3 only.
- If your home network also uses the 192.168.8.x range, change the travel router's own
  range first, or traffic will not route.

For reference, the equivalent `uci` configuration on a router with a second radio:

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

`ifstatus wwan` then reports the link. `"code": "NO_DEVICE"` means no Wi-Fi interface is
attached to it: either the radio name is wrong or the client never connected.

## 4. Record two addresses

The router's address on the home network, from the router:

    ifstatus wwan | grep '"address"'

The host's address on the home network, from the host:

    ipconfig getifaddr en0

Reserve both addresses on your home router (a DHCP reservation). The firewall rule and the
Newton's Settings refer to the host's address, and the proxy's `--allow-client` option refers
to the router's.

## 5. Test with the firewall open

Start the proxy so that the network can reach it (see "Quick start" in the
[README](README.md#quick-start)), enter the host's address in the Newton's Settings, and load
a page from the guest network.

If this fails, the firewall is not yet the cause. Check the Log in the Newton app, and the
station and lease lists from section 2.

## 6. Restrict the guest network to the proxy

List the names your router uses:

    uci show firewall | grep -E "=zone|=forwarding|\.name=|\.src=|\.dest=|\.network="

Identify the guest zone (often `guestzone` or `guest`) and its forwarding entry to `wan`
(often `firewall.guestzone_fwd`, or an unnamed `firewall.@forwarding[N]`). Substituting
your own names:

    uci delete firewall.guestzone_fwd

    uci set firewall.newton_proxy=rule
    uci set firewall.newton_proxy.name='Newton-to-proxy'
    uci set firewall.newton_proxy.src='guestzone'
    uci set firewall.newton_proxy.dest='wan'
    uci set firewall.newton_proxy.dest_ip='HOST_ADDRESS'
    uci set firewall.newton_proxy.dest_port='8081'
    uci set firewall.newton_proxy.proto='tcp'
    uci set firewall.newton_proxy.target='ACCEPT'

    uci commit firewall
    /etc/init.d/firewall restart

This affects the guest zone only. The router's main network retains its internet access
and admin interface.

Verify both outcomes:

- **Permitted:** the Newton still loads a page.
- **Blocked:** a phone on the guest network cannot open any website, nor
  `http://192.168.8.1`. The latter depends on the guest zone having `input='REJECT'`,
  which the listing above shows.

To revert:

    uci delete firewall.newton_proxy
    uci set firewall.guestzone_fwd=forwarding
    uci set firewall.guestzone_fwd.src='guestzone'
    uci set firewall.guestzone_fwd.dest='wan'
    uci commit firewall
    /etc/init.d/firewall restart

## What this protects

- **Someone who joins the open network** can reach exactly one thing: port 8081 on the
  host, which rejects any request made without the key (see "Security" in the
  [README](README.md#security)).
- **A passive listener** can still read everything the Newton sends and receives. Neither
  the Wi-Fi link nor the connection to the proxy is encrypted. The key provides
  authentication and integrity, not confidentiality.
- **The home network** must allow its clients to reach one another. Home networks
  generally do; hotel networks and some guest networks do not.

## Recovery

**The Newton reports that it is connected, but the router does not list it.** This is
normal until the Newton opens its Internet connection. Look for its card in
`iw dev ... station dump`. If it is absent there too, check `legacy_rates`, the open
encryption setting and the network name.

**"Couldn't connect to the DHCP server" on the Newton.** The card never associated with
the network. Check the same three settings.

**Both of the router's networks have disappeared.** The upstream client failed to connect.
Connect the host to the router's LAN port by cable and disable the client:

    ssh root@192.168.8.1
    uci set wireless.upstream.disabled='1'
    uci commit wireless
    wifi reload

Without a cable, hold the router's reset button for about 3 seconds. In testing this
restored the default Wi-Fi, after which the guest network and the upstream link had to be
configured again. Holding it for about 10 seconds performs a full factory reset.

**To diagnose a failing upstream link**, over a cable:

    iwinfo
    logread | grep -i -E "wlan|assoc|auth|wpa|sta" | tail -30
    uci show wireless.upstream | grep -v key

Common causes are an incorrect network name or password, `psk2` against a WPA3-only
network, a home network without 2.4 GHz, or a duplicate client entry left behind by the
dashboard's repeater.

## Appendix: obtaining a ROM image for Einstein

Einstein requires a ROM image from your own MessagePad. With the Newton on the network:

1. Install `ROMDumper.pkg` on the Newton. It is in the Einstein repository under
   `Packages/ROMDumper/`.
2. Open ROM Dumper and tap Start. It opens the Internet connection and listens on port
   10080.
3. Find the Newton's address by matching its card in `cat /tmp/dhcp.leases` on the router.
4. On the host, run `nc NEWTON_ADDRESS 10080 > 717006` and wait for about 8 MB.
5. Verify it with `md5 717006`. The US MessagePad 2x00 ROM gives
   `70dc5f5f3102e44f15dc93f356b98add`.

`717006` is Apple's part number for that ROM, and the file name Einstein expects.
