package com.deliveredtechnologies.rulebook.lang;

import com.deliveredtechnologies.rulebook.model.Rule;
import com.deliveredtechnologies.rulebook.model.RuleBook;
import java.util.function.Consumer;

/**
 * Builds the portion of the RuleBook that adds rules.
 */
public class RuleBookAddRuleBuilder<T> implements TerminatingRuleBookBuilder<T> {

    private RuleBook<T> _ruleBook;

    RuleBookAddRuleBuilder(RuleBook<T> ruleBook) {
        _ruleBook = ruleBook;
    }

    RuleBookAddRuleBuilder(RuleBook<T> ruleBook, Consumer<RuleBookRuleBuilder<T>> consumer) {
        this(ruleBook);
        addRule(consumer);
    }

    <U> RuleBookAddRuleBuilder(RuleBook<T> ruleBook, Rule<U, T> rule) {
        this(ruleBook);
        addRule(rule);
    }

    /**
     * Adds a rule to the RuleBook.
     * @param consumer  functional interface that supplies a RuleBookRuleBuilder for building a Rule
     * @return          a builder with the added Rule
     */
    public RuleBookAddRuleBuilder<T> addRule(Consumer<RuleBookRuleBuilder<T>> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a rule to the RuleBook.
     * @param rule  Rule to be added into the RuleBook
     * @param <U>   the fact type of the Rule
     * @return      RuleBookBuilder with the added Rule
     */
    public <U> RuleBookAddRuleBuilder<T> addRule(Rule<U, T> rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RuleBook<T> build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
