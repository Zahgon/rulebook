package com.example.rulebook.megabank.Application;

import com.deliveredtechnologies.rulebook.annotation.*;
import java.util.List;

@Rule(order = 3)
public class QuarterPointReductionRule {

    @Given
    List<ApplicantBean> applicants;

    @Result
    private double rate;

    @When
    public boolean when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Then
    public void then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
