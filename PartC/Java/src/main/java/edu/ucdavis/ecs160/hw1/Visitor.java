package edu.ucdavis.ecs160.hw1;

public abstract class Visitor{
    public abstract int visit(Num num);
    public abstract int visit(Add add);
    public abstract int visit(Sub sub);
    public abstract int visit(Mult mult);
    public abstract int visit(Div div);
}