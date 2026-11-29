package support;

import java.util.Arrays;

public final class ArrayPreview {
    private ArrayPreview() {}

    public static String preview(Object[] values) {
        if (values.length <= 8) {
            return Arrays.deepToString(values);
        }
        Object[] sample = new Object[9];
        System.arraycopy(values, 0, sample, 0, 4);
        sample[4] = "...";
        System.arraycopy(values, values.length - 4, sample, 5, 4);
        return Arrays.deepToString(sample) + " (길이 " + values.length + ")";
    }

    public static String preview(int[] values) {
        if (values.length <= 8) {
            return Arrays.toString(values);
        }
        return "[%d, %d, %d, %d, ..., %d, %d, %d, %d] (길이 %d)".formatted(
                values[0], values[1], values[2], values[3],
                values[values.length - 4], values[values.length - 3],
                values[values.length - 2], values[values.length - 1], values.length);
    }
}
