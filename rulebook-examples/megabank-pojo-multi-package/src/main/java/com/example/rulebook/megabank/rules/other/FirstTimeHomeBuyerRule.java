package com.example.rulebook.megabank.rules.other;

import com.deliveredtechnologies.rulebook.annotation.Given;
import com.deliveredtechnologies.rulebook.annotation.Result;
import com.deliveredtechnologies.rulebook.annotation.Rule;
import com.deliveredtechnologies.rulebook.annotation.Then;
import com.deliveredtechnologies.rulebook.annotation.When;
import com.example.rulebook.megabank.ApplicantBean;
import java.util.List;

@Rule(order = 4)
public class FirstTimeHomeBuyerRule {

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
