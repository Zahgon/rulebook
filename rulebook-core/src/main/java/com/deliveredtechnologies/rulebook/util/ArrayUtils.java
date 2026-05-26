package com.deliveredtechnologies.rulebook.util;

import java.lang.reflect.Array;
import java.util.List;
import java.util.stream.Stream;

/**
 * ArrayUtils is a utility class for arrays.
 */
public final class ArrayUtils {

    private ArrayUtils() {
    }

    /**
     * The combine() static method combines the contents of two arrays into a single array of the same type.
     * @param array1  the array to be concatenated on the left
     * @param array2  the array to be concatenated on the right
     * @param <T>     the type of array
     * @return        a concatenation of array1 and array2
     */
    @SuppressWarnings("unchecked")
    public static <T> T[] combine(T[] array1, T[] array2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The combine() static method combines the contents of two arrays into a single array of the same type that contains
     * no more than the maxElements number of elements.
     * @param array1      the array to be concatenated on the left
     * @param array2      the array to be concatenated on the right
     * @param maxElements the maximum number of elements in the resulting array
     * @param <T>         the type of array
     * @return            a concatenation of array1 and array2
     */
    @SuppressWarnings("unchecked")
    public static <T> T[] combine(T[] array1, T[] array2, int maxElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
