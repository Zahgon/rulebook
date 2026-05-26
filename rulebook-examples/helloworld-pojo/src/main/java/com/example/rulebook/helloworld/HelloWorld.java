package com.example.rulebook.helloworld;

import com.deliveredtechnologies.rulebook.RuleState;
import com.deliveredtechnologies.rulebook.annotation.*;

@Rule
public class HelloWorld {

    @Given("hello")
    private String hello;

    @Given("world")
    private String world;

    @Result
    private String helloworld;

    @When
    public boolean when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Then
    public RuleState then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
