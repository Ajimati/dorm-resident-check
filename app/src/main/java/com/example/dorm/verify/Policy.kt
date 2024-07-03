package com.example.dorm.verify

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Dorm entry: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.82f
    const val LIVENESS = 0.55f
    const val COOLDOWN_SEC = 8
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "resident"
    const val ID_LABEL = "room no."

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
