package com.example.rulebook.helloworld;

import com.deliveredtechnologies.rulebook.FactMap;
import com.deliveredtechnologies.rulebook.NameValueReferableMap;
import com.deliveredtechnologies.rulebook.model.RuleBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HelloWorldOutputBean {

    @Autowired
    private RuleBook ruleBook;

    public void printResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
