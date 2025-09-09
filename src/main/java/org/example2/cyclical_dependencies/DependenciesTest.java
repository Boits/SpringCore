package org.example2.cyclical_dependencies;

public class DependenciesTest {

    public static void main(String[] args){
        System.out.println(First.Beta); //5 мб 0
    }
}
class First
{
    public final static int Alpha = 5;
    public final static int Beta = Second.Gamma;
}

class Second
{
    public final static int Gamma = First.Alpha;
}