package com.deliveredtechnologies.rulebook.model.rulechain.cor;

import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.Result;
import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.model.Rule;
import java.util.Optional;

/**
 * A Handler for Rule objects.
 */
public class RuleHandler implements Handler<Rule> {

    private Rule _rule;

    private Handler<Rule> _successor;

    public RuleHandler(Rule rule) {
        _rule = rule;
    }

    /**
     * Invokes the current Rule's action and then moves down the chain to the successor
     * if the RuleState of the current Rule is next or the action(s) was not executed.
     * @param obj facts to be applied to the request (rule invocation)
     */
    @Override
    @SuppressWarnings("unchecked")
    public void handleRequest(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Rule getDelegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Handler<Rule>> getSuccessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Handler<Rule> setSuccessor(Handler<Rule> successor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
