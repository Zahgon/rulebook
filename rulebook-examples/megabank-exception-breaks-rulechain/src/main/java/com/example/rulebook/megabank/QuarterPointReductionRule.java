package com.example.rulebook.megabank;

import com.deliveredtechnologies.rulebook.annotation.*;
import java.util.List;
import static com.deliveredtechnologies.rulebook.model.RuleChainActionType.ERROR_ON_FAILURE;

@Rule(order = 3, ruleChainAction = ERROR_ON_FAILURE)
public class QuarterPointReductionRule {

    @Given
    List<ApplicantBean> applicants;

    @Result
    private double rate;

    @When
    public boolean when() throws InvalidCreditScoreException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Then
    public void then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
