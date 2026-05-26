package com.deliveredtechnologies.rulebook;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/**
 * A decorator for NameValueReferableMap that adds common type conversions.
 * @param <T> the type of objects contained in the NameValueReferable objects
 */
public class TypeConvertibleFactMap<T> implements NameValueReferableTypeConvertibleMap<T> {

    NameValueReferableMap<T> _map;

    public TypeConvertibleFactMap(NameValueReferableMap<T> map) {
        _map = map;
    }

    @Override
    public String getStrVal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getIntVal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Double getDblVal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean getBoolVal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBigDeciVal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(String name, T obj) {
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
    public NameValueReferable<T> get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NameValueReferable<T> put(NameValueReferable<T> ref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NameValueReferable<T> put(String key, NameValueReferable<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NameValueReferable<T> remove(Object key) {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
