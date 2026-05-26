package com.deliveredtechnologies.rulebook.model;

import com.deliveredtechnologies.rulebook.NameValueReferable;
import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.NameValueReferableTypeConvertibleMap;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.RuleState;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Rule decorator that provides auditing when added to an {@link Auditor}.
 */
public class AuditableRule<T, U> implements Rule<T, U>, Auditable {

    private Rule<T, U> _rule;

    private String _name = getClass().getSimpleName();

    private Auditor _auditor;

    public AuditableRule(Rule<T, U> rule) {
        _rule = rule;
    }

    public AuditableRule(Rule<T, U> rule, String name) {
        this(rule);
        _name = name;
    }

    @Override
    public void addFacts(NameValueReferable... facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFacts(NameValueReferableMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFacts(NameValueReferableMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCondition(Predicate<NameValueReferableTypeConvertibleMap<T>> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRuleState(RuleState ruleState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addAction(Consumer<NameValueReferableTypeConvertibleMap<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addAction(BiConsumer<NameValueReferableTypeConvertibleMap<T>, Result<U>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFactNameFilter(String... factNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NameValueReferableMap getFacts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Predicate<NameValueReferableTypeConvertibleMap<T>> getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RuleState getRuleState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Object> getActions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invoke(NameValueReferableMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setResult(Result<U> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Result<U>> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAuditor(Auditor auditor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
