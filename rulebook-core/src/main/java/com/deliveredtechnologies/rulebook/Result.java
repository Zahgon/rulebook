package com.deliveredtechnologies.rulebook;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Supplier;

/**
 * This is a wrapper class for the actual result.
 * This is needed to ensure that an instance is available and that a reference is maintained to the actual that
 * can be manipulated in the then {@link java.util.function.BiFunction}.
 * The <code>Result</code> object can then contain a pointer to any instance, which can be shared with lamda calls
 * and across other objects (i.e. DecisionBook and Decision objects)
 */
public class Result<T> implements Referable<T> {

    private Map<Long, T> _valueMap = new HashMap<>();

    private final ReentrantReadWriteLock _lock = new ReentrantReadWriteLock();

    private T _defaultValue = null;

    private Supplier<T> _supplier = null;

    public Result() {
    }

    /**
     * Creates an instance of Result with a default value.
     *
     * @param value the default value.
     */
    public Result(T value) {
        _defaultValue = value;
    }

    /**
     * Creates an instance of Result with a default supplier function.
     *
     * @param supplier the default value.
     */
    public Result(Supplier<T> supplier) {
        if (supplier != null) {
            _supplier = supplier;
            _defaultValue = supplier.get();
        }
    }

    /**
     * Resets the value of the Result to its default value.
     */
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The method getValue() returns the object contained in the Result object.
     *
     * @return the object stored in the Result object
     */
    @Override
    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The method setValue() sets the object to be contained in the Result object.
     *
     * @param value the object to be stored in the Result object
     */
    @Override
    public void setValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
