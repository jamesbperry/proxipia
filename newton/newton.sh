# What the shared bin/newton (optickit) needs to know about Proxipia, and the
# commands Proxipia adds to it. docs/projects.md there describes what can go here.
newton_api=1

app_symbol='Proxipia:TRH'
app_package="$project/build/Proxipia.pkg"
app_build="$project/build.sh"
app_network=yes                 # it asks the Internet Enabler for a connection at every opening
app_refs="$project/ref"
app_alert=alert-title.png       # "Not connected.", a network error: all titled Proxipia
app_alert_close="176 121"
NEWTON_HOME="${NEWTON_HOME:-$HOME/.proxipia/einstein}"

#: go URL [SECONDS]  load a page and wait for it; fails if the app did not take it
# The app ignores an address while it is still loading something, and says nothing: so
# watch the address bar and the status line under it for a change.
cmd_go() {
    local url="${1:?bin/newton go URL}" limit="${2:-90}" before="$data/.go-before.png" i=0
    case "$url" in *'"'*) die "An address with a double quote in it cannot be sent." ;; esac
    screen
    send "screenshot $before"
    send "ns GetRoot().|$app_symbol|:Go(\"$url\")"
    while :; do
        send "screenshot $look"
        "$png" same "$before" "$look" 0 18 "$screen_w" 34 || break
        i=$((i + 1))
        [ $i -le 40 ] || die "The app did not take the address: is it open (bin/newton open), or stuck loading (bin/newton reopen)?"
        sleep 0.2
    done
    sleep 3
    settle "$limit" || die "The page was still changing after $limit seconds."
    no_alert "The app answered with an alert, not the page"
}
