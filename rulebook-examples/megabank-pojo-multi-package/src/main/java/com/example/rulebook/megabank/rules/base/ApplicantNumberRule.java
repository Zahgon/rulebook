package com.example.rulebook.megabank.rules.base;

import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.annotation.Given;
import com.deliveredtechnologies.rulebook.annotation.Rule;
import com.deliveredtechnologies.rulebook.annotation.Then;
import com.deliveredtechnologies.rulebook.annotation.When;
import com.example.rulebook.megabank.ApplicantBean;
import java.util.List;

//order specifies the order the rule should execute in; if not specified, any order may be used
@Rule(order = 1)
public class ApplicantNumberRule {

    @Given
    private List<ApplicantBean> //Annotated Lists get injected with all Facts of the declared generic type
    applicants;

    @When
    public boolean when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Then
    public RuleState then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
