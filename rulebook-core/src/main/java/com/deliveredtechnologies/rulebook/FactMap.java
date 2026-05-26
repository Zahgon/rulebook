package com.deliveredtechnologies.rulebook;

import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.util.Set;
import java.util.Collection;

/**
 * A FactMap decorates {@link Map}; it stores facts by their name and provides convenience methods for
 * accessing {@link Fact} objects.
 */
public class FactMap<T> implements NameValueReferableMap<T> {

    private Map<String, NameValueReferable<T>> _facts;

    public FactMap(Map<String, NameValueReferable<T>> facts) {
        _facts = facts;
    }

    /**
     * Constructor allows a FactMap to be created by specifying NameValueReferable facts.
     * @param facts an array of NameValueReferable facts
     */
    @SafeVarargs
    public FactMap(NameValueReferable<T>... facts) {
        this();
        for (NameValueReferable<T> fact : facts) {
            this.put(fact);
        }
    }

    public FactMap() {
        _facts = new HashMap<>();
    }

    /**
     * The method getOne() gets the value of the single Fact in the FactMap.
     * @return the value of a fact stored if only one fact is stored, otherwise null
     */
    @Override
    public T getOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The method getValue() returns the value of the Fact associated with the name passed in.
     * @param name  the name of the Fact
     * @return      the value of the Fact
     */
    @Override
    public T getValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method getStrVal() gets the String value of a Fact in the FactMap.
     * @param name  the name of the Fact in the FactMap
     * @return      the String value of the Fact specified
     */
    @Deprecated
    public String getStrVal(String name) {
        if (getValue(name) instanceof String) {
            return (String) getValue(name);
        }
        return String.valueOf(getValue(name));
    }

    /**
     * Method getIntVal() gets the Integer value of a Fact in the FactMap.
     * @param name  the name of the Fact in the FactMap
     * @return      the Integer value of the Fact specified
     */
    @Deprecated
    public Integer getIntVal(String name) {
        Object value = getValue(name);
        if (value != null) {
            if (Integer.class == value.getClass()) {
                return (Integer) value;
            }
            if (value.getClass() == String.class) {
                return Integer.valueOf((String) value);
            }
        }
        return null;
    }

    /**
     * Method getDblVal() gets the Double value of a Fact in the FactMap.
     * @param name  the name of the Fact in the FactMap
     * @return      the Double value of the Fact specified
     */
    @Deprecated
    public Double getDblVal(String name) {
        Object value = getValue(name);
        if (value != null) {
            if (Float.class == value.getClass()) {
                return Double.valueOf((Float) value);
            }
            if (Double.class == value.getClass()) {
                return (Double) value;
            }
            if (Integer.class == value.getClass()) {
                return Double.valueOf((Integer) value);
            }
            if (Long.class == value.getClass()) {
                return Double.valueOf((Long) value);
            }
            if (String.class == value.getClass()) {
                return Double.parseDouble((String) value);
            }
        }
        return null;
    }

    /**
     * The method setValue sets the value of the Fact by its name.<br/>
     * If no Fact exists with the associated name, a new fact is created with the specified name and value.<br/>
     * @param name  the name of the Fact
     * @param value the value object of the Fact
     */
    public void setValue(String name, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This put() method is a convenience method for adding a Fact to a FactMap.<br/>
     * It uses the name of the Fact as the key and the Fact as the value.
     * @param fact  the Fact to be added to the FactMap
     * @return      the Fact that was just added
     */
    @Override
    public Fact<T> put(NameValueReferable<T> fact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fact<T> put(String key, NameValueReferable<T> fact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fact<T> get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Fact<T> remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putAll(Map<? extends String, ? extends NameValueReferable<T>> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<NameValueReferable<T>> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Entry<String, NameValueReferable<T>>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The toString() method gets the FactMap converted a string.<br/>
     * If there is only one Fact, the String value is the String value of the Fact.<br/>
     * Otherwise, the String value is the value of the parent {@link HashMap}.
     * @return  the String value of the FactMap
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
