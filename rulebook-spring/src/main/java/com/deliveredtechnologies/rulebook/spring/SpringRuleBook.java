package com.deliveredtechnologies.rulebook.spring;

import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.model.Rule;
import com.deliveredtechnologies.rulebook.model.RuleBook;
import com.deliveredtechnologies.rulebook.model.runner.RuleAdapter;
import java.io.InvalidClassException;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * RuleBook decorator for Spring that allows Rules to be created from either Spring annotated POJO Rules or
 * by building Rules.
 */
@Deprecated
public class SpringRuleBook<T> implements RuleBook<T> {

    private RuleBook<T> _ruleBook;

    public SpringRuleBook(RuleBook<T> ruleBook) {
        _ruleBook = ruleBook;
    }

    @Override
    public void addRule(Rule rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRule(Object rule) throws InvalidClassException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void run(NameValueReferableMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDefaultResult(T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDefaultResult(Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Result<T>> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
