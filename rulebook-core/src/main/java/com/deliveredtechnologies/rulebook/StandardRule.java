package com.deliveredtechnologies.rulebook;

import com.deliveredtechnologies.rulebook.util.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static com.deliveredtechnologies.rulebook.RuleState.BREAK;
import static com.deliveredtechnologies.rulebook.RuleState.NEXT;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * StandardRule is a standard rule implementation that can be used with a {@link RuleBook}.
 */
@Deprecated
public class StandardRule<T> implements Rule<T> {

    private static Logger LOGGER = LoggerFactory.getLogger(StandardRule.class);

    private Class<T> _factType;

    private Optional<Rule<T>> _nextRule = Optional.empty();

    private FactMap _facts = new FactMap();

    private Predicate<FactMap<T>> _test;

    private List<Object> _actionChain = new ArrayList<>();

    private Map<Integer, List<String>> _factNameMap = new HashMap<>();

    private RuleState _ruleState = NEXT;

    /**
     * This create() method is a convenience method to avoid using new and generic syntax.
     *
     * @param factType the type of object stored in facts for this Rule
     * @param <T>      the type of Fact
     * @return a new instance of a StandardRule
     */
    public static <T> StandardRule<T> create(Class<T> factType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This create() method is a convenience method to create a non-type specific StandardRule.
     * @return a new instance of a StandardRule
     */
    public static StandardRule<Object> create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected StandardRule() {
    }

    public StandardRule(Class<T> clazz) {
        this();
        _factType = clazz;
    }

    /**
     * The run(Object[]) method runs the {@link Predicate} supplied by the when() method. <br/>
     * If it evaluates to true then the action(s) supplied by the then() method(s) are executed. <br/>
     * If the stop() method was invoked then no further rules are evaluated. <br/>
     * Otherwise, the next rule in the chain is evaluated.
     */
    @Override
    @SuppressWarnings("unchecked")
    public void run(Object... otherArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The given() method accepts a name/value pair to be used as a Fact.
     * @param name  name of the Fact
     * @param value object provided as the Fact with the given name
     * @return      the current object
     */
    @Override
    @SuppressWarnings("unchecked")
    public Rule<T> given(String name, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The given() method accepts Facts to be evaluated in the Rule.
     * @param facts Facts to be used by the Rule
     * @return      the current object
     */
    @Override
    @SuppressWarnings("unchecked")
    public Rule<T> given(Fact<T>... facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The given() method accepts Facts to be evaluated in the Rule.
     * @param facts a List of Facts to be used by the Rule
     * @return      the current object
     */
    @SuppressWarnings("unchecked")
    @Override
    public Rule<T> given(List<Fact<T>> facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The given() method accepts Facts to be evaluated in the Rule.
     * @param facts a {@link FactMap}
     * @return      the current object
     */
    @Override
    public Rule<T> given(FactMap<T> facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Rule<T> givenUnTyped(FactMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FactMap getFactMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The when() method accepts a {@link Predicate} that returns true or false based on Facts.
     * @param test  the condition(s) to be evaluated against the Facts
     * @return      the current object
     */
    @Override
    public Rule<T> when(Predicate<FactMap<T>> test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The then() method accepts a {@link Consumer} that performs an action based on Facts.
     *
     * @param action  the action to be performed
     * @return        the current object
     */
    @Override
    @SuppressWarnings("unchecked")
    public Rule<T> then(Consumer<FactMap<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The stop() method causes the rule chain to stop if the when() condition true and only
     * after the then() actions have been executed.
     * @return  the current object
     */
    @Override
    public Rule<T> stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The using() method reduces the facts to those specifically named here.
     * The using() method only applies to the then() method immediately following it.
     * @param factNames the names of the facts to be used
     * @return          the current object
     */
    @Override
    @SuppressWarnings("unchecked")
    public StandardRule<T> using(String... factNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The setNextRule() method sets the next Rule in the chain.
     * @param rule the next Rule to add to the chain
     */
    @Override
    public void setNextRule(Rule<T> rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The getWhen() method returns the {@link Predicate} to be used for the condition of the Rule.
     * @return  the Predicate condition
     */
    @Override
    public Predicate<FactMap<T>> getWhen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The getThen() method returns a {@link List} of {@link Consumer} objects that combined
     * together in sequence represent the then() action(s).
     * @return  a List of Consumer objects
     */
    @Override
    public List<Object> getThen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
