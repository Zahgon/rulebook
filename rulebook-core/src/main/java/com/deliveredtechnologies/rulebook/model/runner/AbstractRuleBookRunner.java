package com.deliveredtechnologies.rulebook.model.runner;

import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.model.RuleBook;
import com.deliveredtechnologies.rulebook.model.Auditor;
import com.deliveredtechnologies.rulebook.model.Rule;
import com.deliveredtechnologies.rulebook.model.AuditableRule;
import com.deliveredtechnologies.rulebook.model.Auditable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import static com.deliveredtechnologies.rulebook.util.AnnotationUtils.getAnnotatedField;
import static com.deliveredtechnologies.rulebook.util.AnnotationUtils.getAnnotation;

/**
 * Declares an abstract class for creating RuleBookRunner derived classes using the template method pattern.
 */
public abstract class AbstractRuleBookRunner extends Auditor implements RuleBook {

    private static Logger LOGGER = LoggerFactory.getLogger(RuleBookRunner.class);

    private Class<? extends RuleBook> _prototypeClass;

    @SuppressWarnings("unchecked")
    private Result _result = new Result(null);

    /**
     * Creates a new RuleBookRunner using the RuleBook class.
     * @param prototypeClass a RuleBook class that determines how the RuleBook is run
     */
    public AbstractRuleBookRunner(Class<? extends RuleBook> prototypeClass) {
        _prototypeClass = prototypeClass;
    }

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
    @SuppressWarnings("unchecked")
    public void setDefaultResult(Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void setDefaultResult(Supplier result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public Optional<Result> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a rule instance
     *
     * <p>For container aware contexts (like Spring, Guice, Weld, etc.) override this method and instantiate the rule
     * via the container.
     * @param rule The rule class
     * @return The rule instance
     */
    protected Object getRuleInstance(Class<?> rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the POJO Rules used in the RuleBook.
     * @return  A List of the POJO Rules used in a RuleBook.
     */
    protected abstract List<Class<?>> getPojoRules();
}
