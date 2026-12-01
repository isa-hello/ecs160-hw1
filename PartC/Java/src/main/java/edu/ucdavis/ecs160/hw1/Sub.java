package edu.ucdavis.ecs160.hw1;

public class Sub extends BinaryExpr {
    public Sub(Expr left, Expr right) {
        super(left, right);
    }
    
    @Override 
    public int accept(Visitor visitor){
        return visitor.visit(this);
    }
}
