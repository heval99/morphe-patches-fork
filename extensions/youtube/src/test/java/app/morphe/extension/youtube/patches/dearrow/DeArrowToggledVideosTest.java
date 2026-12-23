package app.morphe.extension.youtube.patches.dearrow;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class DeArrowToggledVideosTest {
    private static final String VIDEO = "dQw4w9WgXcQ";
    private static final String OTHER_VIDEO = "jNQXAC9IVRw";

    @Test
    public void deArrowIsShownUntilTapped() {
        DeArrowToggledVideos videos = new DeArrowToggledVideos(false);
        assertFalse(videos.showsOriginal(VIDEO));

        videos.setShowsOriginal(VIDEO, true);
        assertTrue(videos.showsOriginal(VIDEO));
        assertTrue(videos.isToggled(VIDEO));
        assertFalse(videos.showsOriginal(OTHER_VIDEO));

        videos.setShowsOriginal(VIDEO, false);
        assertFalse(videos.showsOriginal(VIDEO));
        assertFalse(videos.isAnyToggled());
    }

    @Test
    public void originalIsShownUntilTapped() {
        DeArrowToggledVideos videos = new DeArrowToggledVideos(true);
        assertTrue(videos.showsOriginal(VIDEO));

        videos.setShowsOriginal(VIDEO, false);
        assertFalse(videos.showsOriginal(VIDEO));
        assertTrue(videos.showsOriginal(OTHER_VIDEO));

        videos.setShowsOriginal(VIDEO, true);
        assertTrue(videos.showsOriginal(VIDEO));
    }

    @Test
    public void onlyVideosThatDifferFromTheDefaultAreToggled() {
        DeArrowToggledVideos videos = new DeArrowToggledVideos(true);
        // Already the default, such as if the icon is tapped before the title is laid out again.
        videos.setShowsOriginal(VIDEO, true);
        assertFalse(videos.isToggled(VIDEO));
        assertFalse(videos.isAnyToggled());

        videos.setShowsOriginal(VIDEO, false);
        assertTrue(videos.isToggled(VIDEO));
        assertFalse(videos.isToggled(OTHER_VIDEO));
        assertTrue(videos.isAnyToggled());
    }
}
