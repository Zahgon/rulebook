package com.deliveredtechnologies.rulebook;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * RuleBook is an abstract class that follows the Template Method design pattern, leaving the defineRules() method
 * implementation for subclasses. This class facilitates the aggregation and chaining together of Rules.
 */
@Deprecated
public abstract class RuleBook<T> {

    protected Optional<Rule<T>> _headRule = Optional.empty();

    protected Rule<T> _tailRule;

    protected List<Fact<T>> _facts = new ArrayList<>();

    public RuleBook() {
    }

    /**
     * The run() method adds the rules [via defineRules()] and runs the rules as long as at least one rule was
     * added.
     */
    public final void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The given() method accepts the Facts for this RuleBook.
     * The facts passed in will also be applied to all rules added to this RuleBook.
     *
     * @param facts Facts to be added to the RuleBook and applied to all the Rules in the RuleBook
     * @return the current RuleBook object
     */
    @SafeVarargs
    public final RuleBook<T> given(Fact<T>... facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The given() method accepts a key/value pair as a Fact for this RuleBook.
     *
     * @param name  the name of the Fact
     * @param value the value of the Fact
     * @return      the current RuleBook object
     */
    public RuleBook<T> given(String name, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The addRule() method adds a rule to the end of the Rules chain.
     *
     * @param rule the Rule to be added
     */
    public void addRule(Rule<T> rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * this is where the rules can be specified in the subclass; it will be executed by run().
     */
    protected abstract void defineRules();
}
