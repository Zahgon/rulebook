package com.deliveredtechnologies.rulebook.model.runner;

import com.deliveredtechnologies.rulebook.NameValueReferable;
import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.annotation.Given;
import com.deliveredtechnologies.rulebook.annotation.Then;
import com.deliveredtechnologies.rulebook.annotation.When;
import com.deliveredtechnologies.rulebook.model.GoldenRule;
import com.deliveredtechnologies.rulebook.model.Rule;
import com.deliveredtechnologies.rulebook.model.RuleChainActionType;
import com.deliveredtechnologies.rulebook.model.RuleException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collections;
import com.google.common.util.concurrent.UncheckedExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.InvalidClassException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Arrays;
import java.util.Optional;
import java.util.Collection;
import java.util.Set;
import java.util.Map;
import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static com.deliveredtechnologies.rulebook.util.AnnotationUtils.getAnnotatedField;
import static com.deliveredtechnologies.rulebook.util.AnnotationUtils.getAnnotatedMethods;
import static com.deliveredtechnologies.rulebook.util.AnnotationUtils.getAnnotatedFields;
import static com.deliveredtechnologies.rulebook.util.AnnotationUtils.getAnnotation;

/**
 * Adapts a {@link com.deliveredtechnologies.rulebook.annotation.Rule} annotated POJO to a
 * {@link Rule}.
 */
public class RuleAdapter implements Rule {

    private static Logger LOGGER = LoggerFactory.getLogger(RuleAdapter.class);

    private Rule _rule;

    private Object _pojoRule;

    private RuleChainActionType _actionType;

    /**
     * Adapts a POJO to a Rule given a POJO and a Rule.
     * @param pojoRule                the @Rule annotated POJO
     * @param rule                    a Rule object
     * @throws InvalidClassException  if the @Rule annotation is missing from the POJO
     */
    public RuleAdapter(Object pojoRule, Rule rule) throws InvalidClassException {
        com.deliveredtechnologies.rulebook.annotation.Rule ruleAnnotation = getAnnotation(com.deliveredtechnologies.rulebook.annotation.Rule.class, pojoRule.getClass());
        if (ruleAnnotation == null) {
            throw new InvalidClassException(pojoRule.getClass() + " is not a Rule; missing @Rule annotation");
        }
        _actionType = ruleAnnotation.ruleChainAction();
        _rule = rule == null ? new GoldenRule(Object.class, _actionType) : rule;
        if (_actionType.equals(RuleChainActionType.STOP_ON_FAILURE)) {
            _rule.setRuleState(RuleState.BREAK);
        }
        _pojoRule = pojoRule;
    }

    /**
     * Adapts a POJO to a the default Rule type (i.e. {@link GoldenRule}).
     * @param pojoRule                the @Rule annotated POJO
     * @throws InvalidClassException  if the @Rule annotation is missing from the POJO
     */
    @SuppressWarnings("unchecked")
    public RuleAdapter(Object pojoRule) throws InvalidClassException {
        this(pojoRule, null);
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
    @SuppressWarnings("unchecked")
    public void setCondition(Predicate condition) throws IllegalStateException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRuleState(RuleState ruleState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void addAction(Consumer action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void addAction(BiConsumer action) {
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
    @SuppressWarnings("unchecked")
    public Predicate<NameValueReferableMap> getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RuleState getRuleState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Object> getActions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean invoke(NameValueReferableMap facts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void setResult(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Result> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<Class<?>> eligibleParameterTypes(Field field) {
        Type genericType = field.getGenericType();
        if (genericType instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericType;
            Type[] typeArguments = parameterizedType.getActualTypeArguments();
            if (typeArguments != null && typeArguments.length > 0) {
                Type typeArgument = typeArguments[0];
                if (typeArgument instanceof Class) {
                    return Collections.singletonList((Class<?>) typeArgument);
                } else if (typeArgument instanceof WildcardType) {
                    WildcardType wildcardType = (WildcardType) typeArgument;
                    return Stream.of(wildcardType.getUpperBounds()).filter(type -> type instanceof Class).map(type -> (Class<?>) type).collect(Collectors.toList());
                } else if (typeArgument instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) typeArgument;
                    return Stream.of(typeVariable.getBounds()).filter(type -> type instanceof Class).map(type -> (Class<?>) type).collect(Collectors.toList());
                }
            }
        }
        return Collections.emptyList();
    }

    private boolean isCompatibleGenericType(Field field, Object factObject) {
        final Object factValue;
        if (factObject instanceof NameValueReferable) {
            factValue = ((NameValueReferable) factObject).getValue();
        } else {
            factValue = null;
        }
        return factValue != null && eligibleParameterTypes(field).stream().anyMatch(type -> type.isAssignableFrom(factValue.getClass()));
    }

    /**
     * Convert the Facts to properties with the @Given annotation in the class.
     * If any matched properties are non-Facts, then the value of the associated Facts are mapped to those
     * properties. If any matched properties are Facts, then the Fact object are mapped to those properties.
     */
    @SuppressWarnings("unchecked")
    private void mapFactsToProperties(NameValueReferableMap facts) {
        for (Field field : getAnnotatedFields(Given.class, _pojoRule.getClass())) {
            Given given = field.getAnnotation(Given.class);
            try {
                field.setAccessible(true);
                if (NameValueReferable.class.isAssignableFrom(field.getType())) {
                    field.set(_pojoRule, facts.get(given.value()));
                } else {
                    Object value = facts.getValue(given.value());
                    if (value != null) {
                        //set the field to the Fact that has the name of the @Given value
                        field.set(_pojoRule, value);
                    } else if (NameValueReferableMap.class.isAssignableFrom(field.getType())) {
                        //if the field is a FactMap then give it the FactMap
                        field.set(_pojoRule, facts);
                    } else if (Collection.class.isAssignableFrom(field.getType())) {
                        //set a Collection of Fact object values
                        Stream stream = facts.values().stream().filter(fact -> isCompatibleGenericType(field, fact)).map(fact -> {
                            Object factValue = ((NameValueReferable) fact).getValue();
                            Class<?> targetType = eligibleParameterTypes(field).iterator().next();
                            return targetType.cast(factValue);
                        });
                        if (List.class == field.getType()) {
                            //map List of Fact values to field
                            field.set(_pojoRule, stream.collect(Collectors.toList()));
                        } else if (Set.class == field.getType()) {
                            //map Set of Fact values to field
                            field.set(_pojoRule, stream.collect(Collectors.toSet()));
                        }
                    } else if (Map.class == field.getType()) {
                        //map Map of Fact values to field
                        Map map = (Map) facts.keySet().stream().filter(key -> {
                            ParameterizedType paramType = (ParameterizedType) field.getGenericType();
                            Class<?> genericType = (Class<?>) paramType.getActualTypeArguments()[1];
                            return genericType.equals(facts.getValue((String) key).getClass());
                        }).collect(Collectors.toMap(key -> key, key -> facts.getValue((String) key)));
                        field.set(_pojoRule, map);
                    }
                }
            } catch (Exception ex) {
                LOGGER.error("Unable to update field '" + field.getName() + "' in rule object '" + _pojoRule.getClass() + "'", ex);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private Optional<BiConsumer> getThenMethodAsBiConsumer(Method method) {
        return getAnnotatedField(com.deliveredtechnologies.rulebook.annotation.Result.class, _pojoRule.getClass()).map(resultField -> (BiConsumer) (facts, result) -> {
            try {
                Object retVal = method.invoke(_pojoRule);
                if (method.getReturnType() == RuleState.class && retVal == RuleState.BREAK) {
                    _rule.setRuleState(RuleState.BREAK);
                }
                resultField.setAccessible(true);
                Object resultVal = resultField.get(_pojoRule);
                ((com.deliveredtechnologies.rulebook.Result) result).setValue(resultVal);
            } catch (IllegalAccessException | InvocationTargetException ex) {
                if (_actionType == RuleChainActionType.ERROR_ON_FAILURE) {
                    throw new RuleException(ex.getCause() == null ? ex : ex.getCause());
                }
                if (_actionType == RuleChainActionType.STOP_ON_FAILURE) {
                    _rule.setRuleState(RuleState.EXCEPTION);
                }
                LOGGER.error("Unable to invoke " + _pojoRule.getClass().getName() + " when converting then to BiConsumer", ex);
            }
        });
    }

    private Optional<Consumer> getThenMethodAsConsumer(Method method) {
        if (!getAnnotatedField(com.deliveredtechnologies.rulebook.annotation.Result.class, _pojoRule.getClass()).isPresent()) {
            return Optional.of((Consumer) obj -> {
                try {
                    Object retVal = method.invoke(_pojoRule);
                    if (method.getReturnType() == RuleState.class && retVal == RuleState.BREAK) {
                        _rule.setRuleState(RuleState.BREAK);
                    }
                } catch (IllegalAccessException | InvocationTargetException ex) {
                    if (_actionType == RuleChainActionType.ERROR_ON_FAILURE) {
                        throw new RuleException(ex.getCause() == null ? ex : ex.getCause());
                    }
                    if (_actionType == RuleChainActionType.STOP_ON_FAILURE) {
                        _rule.setRuleState(RuleState.EXCEPTION);
                    }
                    LOGGER.error("Unable to invoke " + _pojoRule.getClass().getName() + " when converting then to Consumer", ex);
                }
            });
        }
        return Optional.empty();
    }
}
