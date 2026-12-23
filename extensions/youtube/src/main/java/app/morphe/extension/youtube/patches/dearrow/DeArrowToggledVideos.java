/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-patches
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to this code.
 */

package app.morphe.extension.youtube.patches.dearrow;

import java.util.Collections;
import java.util.Set;

import app.morphe.extension.shared.Utils;

/**
 * Videos whose DeArrow icon was tapped, which show the other title and thumbnail than the default.
 * Can be used on any thread.
 */
final class DeArrowToggledVideos {

    /**
     * If the videos show the original title and thumbnail until their icon is tapped.
     */
    private final boolean originalByDefault;

    private final Set<String> videoIds = Collections.newSetFromMap(
            Collections.synchronizedMap(Utils.createSizeRestrictedMap(1000)));

    DeArrowToggledVideos(boolean originalByDefault) {
        this.originalByDefault = originalByDefault;
    }

    /**
     * @return If the video shows its original title and thumbnail.
     */
    boolean showsOriginal(String videoId) {
        return originalByDefault != isToggled(videoId);
    }

    void setShowsOriginal(String videoId, boolean showsOriginal) {
        if (showsOriginal != originalByDefault) {
            videoIds.add(videoId);
        } else {
            videoIds.remove(videoId);
        }
    }

    /**
     * @return If the video does not show the default title and thumbnail.
     */
    boolean isToggled(String videoId) {
        return videoIds.contains(videoId);
    }

    /**
     * @return If any video does not show the default title and thumbnail.
     */
    boolean isAnyToggled() {
        return !videoIds.isEmpty();
    }
}
