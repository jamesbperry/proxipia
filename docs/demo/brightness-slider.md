# One slider, three photographs

**Proxipia's "Lighten pictures" control, running on a Newton MessagePad 2100.**

A MessagePad's display has sixteen grays and only a faint backlight. A photograph that
looks balanced on a modern display arrives there dark and heavy. Proxipia's Settings include
a slider to compensate: every image loaded after you adjust it has its mid-tones lifted
before it is sent to the Newton.

Every image on this page is the Newton's own screen, pixel for pixel, at twice the size.
The app was built, installed, opened and operated entirely from the command line, and the
screen was read directly from the emulator's display memory.

## The slider

Settings > Lighten pictures runs from 1.0 (pictures as they are) to 2.0. In each picture
below the slider was set, the page was loaded again, and Settings was opened once more: the
photograph behind the slip is at the brightness the slider shows.

| 1.0 | 1.5 | 2.0 |
|:---:|:---:|:---:|
| <img src="img/prefs-10.png" width="300"> | <img src="img/prefs-15.png" width="300"> | <img src="img/prefs-20.png" width="300"> |

Each setting is a real pen drag along the slider, sent to the Newton as digitizer samples:

    bin/newton tap 249 422                  # Menu
    bin/newton tap 180 409                  # Settings
    bin/newton drag 160 271 46 271 600      # the knob, from 1.5 down to 1.0
    bin/newton tap 269 303                  # close Settings, which keeps the setting
    bin/newton tap 302 29                   # load the page again
    bin/newton tap 249 422                  # Menu, then Settings again, for the picture
    bin/newton tap 180 409
    bin/newton shot prefs-10.png

## What it does to a photograph

The same New York Times article, loaded three times. Only the slider changed.

| 1.0: as the photograph is | 1.5: the default | 2.0: as light as it goes |
|:---:|:---:|:---:|
| <img src="img/photo-10.png" width="300"> | <img src="img/photo-15.png" width="300"> | <img src="img/photo-20.png" width="300"> |

Closer in, at three times the size:

| 1.0 | 1.5 | 2.0 |
|:---:|:---:|:---:|
| <img src="img/face-10.png" width="300"> | <img src="img/face-15.png" width="300"> | <img src="img/face-20.png" width="300"> |

At 1.0 the shadow under the hat brim and the beard close up into black. At 1.5 the eyes
emerge from the shadow. At 2.0 the coat and the hillside behind open up as well, at the
cost of some depth in the darkest tones. The right setting depends on the individual
display, which is why it is adjustable.

## How it works

- The slider holds a gamma in tenths, 10 to 20, in the app's settings.
- Each picture request carries it: `img WIDTH,GAMMA URL`.
- The proxy applies the curve, reduces the image to sixteen grays and sends a Newton
  bitmap. The Newton does no image processing.
- It applies to pictures loaded from then on, so loading the page again shows the change.

## How these pictures were made

    bin/newton start                        # a Newton, running out of sight
    bin/newton app                          # build Proxipia, install it, open it
    bin/newton ns 'GetRoot().|Proxipia:TRH|:Go("https://www.nytimes.com/...")'
    bin/newton shot photo.png               # the screen, 320 x 480, sixteen grays

`bin/newton` drives a headless build of the Einstein emulator: see
`tools/einstein-headless.md`. The key in the Settings pictures has been blanked out.
