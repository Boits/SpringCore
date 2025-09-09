package org.example2.cyclical_dependencies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DependencyB {

    private DependencyA circA;

    @Autowired
    public DependencyB(DependencyA circA) {
        this.circA = circA;
    }

    public void setCircA(DependencyA circA) {
        this.circA = circA;
    }
}
