package com.deliveredtechnologies.rulebook.model;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

/**
 * Auditors are used for auditing rules. They maintain a record of each Rule and their state.
 */
public abstract class Auditor {

    protected Map<String, Map<Long, RuleStatus>> _auditMap = new HashMap<>();

    private final ReentrantReadWriteLock _lock = new ReentrantReadWriteLock();

    /**
     * Registers a rule to be audited.
     * @param rule  and {@link Auditable} rule
     */
    public void registerRule(Auditable rule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates the status of the rule & stores the status with the Auditor.
     * @param rule    the rule in question
     * @param status  the status of the rule
     */
    public void updateRuleStatus(Auditable rule, RuleStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the status of the rule with the given name.
     * @param name  the name of the rule
     * @return      the status of the rule
     */
    public RuleStatus getRuleStatus(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a map of each rule name with its associated status.
     * @return  a map of rule names and their associated status
     */
    public Map<String, RuleStatus> getRuleStatusMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
