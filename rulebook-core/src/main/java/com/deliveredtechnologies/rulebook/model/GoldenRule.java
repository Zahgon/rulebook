package com.deliveredtechnologies.rulebook.model;

import com.deliveredtechnologies.rulebook.NameValueReferable;
import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.TypeConvertibleFactMap;
import com.deliveredtechnologies.rulebook.NameValueReferableTypeConvertibleMap;
import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.FactMap;
import com.deliveredtechnologies.rulebook.util.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import static com.deliveredtechnologies.rulebook.model.RuleChainActionType.CONTINUE_ON_FAILURE;
import static com.deliveredtechnologies.rulebook.model.RuleChainActionType.STOP_ON_FAILURE;
import static com.deliveredtechnologies.rulebook.model.RuleChainActionType.ERROR_ON_FAILURE;

/**
 * A standard implementation of {@link Rule}.
 * @param <T> the fact type
 * @param <U> the Result type
 */
public class GoldenRule<T, U> implements Rule<T, U> {

    private static Logger LOGGER = LoggerFactory.getLogger(GoldenRule.class);

    private NameValueReferableMap _facts = new FactMap();

    private Result<U> _result;

    private Predicate<NameValueReferableTypeConvertibleMap<T>> _condition;

    private List<Object> _actionChain = new ArrayList<>();

    private Map<Integer, List<String>> _factNames = new HashMap<>();

    private RuleState _ruleState = RuleState.NEXT;

    private Class<T> _factType;

    private RuleChainActionType _actionType;

    public GoldenRule(Class<T> factType) {
        this(factType, CONTINUE_ON_FAILURE);
    }

    public GoldenRule(Class<T> factType, RuleChainActionType actionType) {
        _factType = factType;
        _actionType = actionType;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void addFacts(NameValueReferable... facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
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
    @SuppressWarnings("unchecked")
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
}
