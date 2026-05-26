package com.deliveredtechnologies.rulebook.spring;

import com.deliveredtechnologies.rulebook.lang.RuleBookBuilder;
import com.deliveredtechnologies.rulebook.model.RuleBook;
import com.deliveredtechnologies.rulebook.model.rulechain.cor.CoRRuleBook;
import com.deliveredtechnologies.rulebook.model.runner.RuleBookRunner;
import org.springframework.beans.factory.FactoryBean;

/**
 * Spring FactoryBean for RuleBooks.
 */
@Deprecated
public class RuleBookFactoryBean implements FactoryBean<RuleBook> {

    private Class<? extends RuleBook> _ruleBookType;

    private String _package;

    /**
     * @deprecated as of release v0.7; RuleBookRunner should be used instead.
     */
    @Deprecated
    public RuleBookFactoryBean(Class<? extends RuleBook> ruleBookType, String pkg) {
        _ruleBookType = ruleBookType;
        _package = pkg;
    }

    public RuleBookFactoryBean(Class<? extends RuleBook> ruleBookType) {
        this(ruleBookType, null);
    }

    /**
     * @deprecated as of release v0.7; RuleBookRunner should be used instead.
     * @param pkg the package to scan Rule POJO classes from
     */
    @Deprecated
    public RuleBookFactoryBean(String pkg) {
        this(null, pkg);
    }

    @Override
    public RuleBook getObject() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<?> getObjectType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSingleton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
