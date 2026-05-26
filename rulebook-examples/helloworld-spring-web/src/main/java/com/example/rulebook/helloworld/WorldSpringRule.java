package com.example.rulebook.helloworld;

import com.deliveredtechnologies.rulebook.annotation.*;
import com.deliveredtechnologies.rulebook.spring.RuleBean;
import org.springframework.beans.factory.annotation.Autowired;

@RuleBean
@Rule(order = 2)
public class WorldSpringRule {

    @Autowired
    HelloWorldComponent helloWorldComponent;

    @Given("world")
    private String world;

    @Result
    private String result;

    @When
    public boolean when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Then
    public void then() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
