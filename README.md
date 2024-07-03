# dorm-resident-check

![Android 7+](https://img.shields.io/badge/Android-7.0%2B-3DDC84) ![on-device](https://img.shields.io/badge/inference-on--device-orange)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

Compares a live capture with one reference photo for the resident and says pass or fail, with the reason.

Both images go through `FaceDetector.detect`, each must contain exactly one face, the live one has to clear the liveness limit, and then the two templates are compared with `FaceDetector.similarity`. Liveness is checked before the match on purpose, so a spoof never gets a similarity score.

## Architecture

```
  reference photo ---+
                     +--> FaceDetector --> liveness gate --> similarity --> pass / fail
  live photo --------+
```

Files:

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`
- `Verifier.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.82 | similarity needed to count as the same resident |
| `Policy.LIVENESS` | 0.55 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 8 | seconds before the same resident can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

## Build and run

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`. Sync Gradle in Android Studio (JDK 17). Plug in an arm64 phone and run the `app` configuration. Pick a reference photo and a live photo; the result shows up under the buttons.

## See also

- The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
- Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check.
