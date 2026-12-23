package app.morphe.extension.youtube.patches.dearrow;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import app.morphe.extension.youtube.patches.dearrow.DeArrowPatch.DeArrowIconOption;

public class DeArrowIconOptionTest {
    private static void check(DeArrowIconOption option, boolean titles, boolean thumbnails, boolean expected) {
        assertEquals(option + " titles: " + titles + " thumbnails: " + thumbnails,
                expected, option.isShownForAll(titles, thumbnails));
    }

    @Test
    public void everythingReplacedMustHaveTheIcon() {
        for (DeArrowIconOption option : DeArrowIconOption.values()) {
            check(option, true, false, option.showForTitles);
            check(option, false, true, option.showForThumbnails);
            check(option, true, true, option == DeArrowIconOption.TITLES_AND_THUMBNAILS);
        }
    }
}
