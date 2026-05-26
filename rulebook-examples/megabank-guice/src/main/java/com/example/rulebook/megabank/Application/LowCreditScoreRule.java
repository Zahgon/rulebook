package com.example.rulebook.megabank.Application;

import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.annotation.*;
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
