package org.example2.cyclical_dependencies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class DependencyA {

    private DependencyB circB;

    /**
     * Solution 1
     */
    @Autowired
    public DependencyA(@Lazy DependencyB circB) {
        this.circB = circB;
    }

    /**
     * Solution 2
     */
//    @Autowired
//    public void setCircB(DependencyB circB) {
//        this.circB = circB;
//    }

    /**
     * Solution 3
     */

//    @Autowired
//    private DependencyB circB;
//
//    @PostConstruct
//    public void init() {
//        circB.setCircA(this);
//    }
//
//    public DependencyB getCircB() {
//        return circB;
//    }

}