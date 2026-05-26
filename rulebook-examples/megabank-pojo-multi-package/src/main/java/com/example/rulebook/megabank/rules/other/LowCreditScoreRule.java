package com.example.rulebook.megabank.rules.other;

import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.annotation.Given;
import com.deliveredtechnologies.rulebook.annotation.Result;
import com.deliveredtechnologies.rulebook.annotation.Rule;
import com.deliveredtechnologies.rulebook.annotation.Then;
import com.deliveredtechnologies.rulebook.annotation.When;
import com.example.rulebook.megabank.ApplicantBean;
import java.util.List;
import static com.deliveredtechnologies.rulebook.RuleState.BREAK;

@Rule(order = 2)
public class LowCreditScoreRule {

    @Given
    private List<ApplicantBean> applicants;

    @Result
    private double rate;

    @When
    public boolean when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Then
    public RuleState then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
