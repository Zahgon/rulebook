package com.deliveredtechnologies.rulebook.model.rulechain.cor;

import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.model.Rule;
import com.deliveredtechnologies.rulebook.model.RuleBook;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A RuleBook implementation that chains Rules together using the Chain of Responsibility (CoR) pattern.
 * @param <T> the Result type
 */
public class CoRRuleBook<T> implements RuleBook<T> {

    private Handler<Rule> _headRule = null;

    private Handler<Rule> _tailRule = null;

    private Result<T> _result = null;

    @Override
    public void addRule(Rule rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void run(NameValueReferableMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDefaultResult(T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDefaultResult(Supplier<T> result) {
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
