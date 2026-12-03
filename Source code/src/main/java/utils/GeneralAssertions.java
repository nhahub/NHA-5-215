package utils;

import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneralAssertions {

    private static final double AMOUNT_DELTA = 0.01;

    public static void assertUrlEquals(String actualUrl, String expectedUrl) {
        Assert.assertEquals(actualUrl, expectedUrl, "Unexpected page URL");
    }

    public static void assertUrlNotEquals(String actualUrl, String unexpectedUrl) {
        Assert.assertNotEquals(actualUrl, unexpectedUrl, "User is on a page that should not be reachable");
    }

    public static void assertUrlContains(String actualUrl, String expectedPart) {
        Assert.assertTrue(actualUrl.contains(expectedPart),
                "Expected URL to contain '" + expectedPart + "' but was: " + actualUrl);
    }

    public static void assertAmountEquals(double actual, double expected) {
        Assert.assertEquals(actual, expected, AMOUNT_DELTA);
    }

    public static <T extends Comparable<? super T>> void assertSorted(
            List<T> actual, boolean descending, String message) {
        List<T> expected = new ArrayList<>(actual);
        if (descending) {
            expected.sort(Collections.reverseOrder());
        } else {
            Collections.sort(expected);
        }
        Assert.assertEquals(actual, expected, message);
    }
}