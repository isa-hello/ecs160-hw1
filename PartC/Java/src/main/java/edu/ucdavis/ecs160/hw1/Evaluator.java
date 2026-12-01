package edu.ucdavis.ecs160.hw1;

public class Evaluator extends Visitor {
    @Override 
    public int visit(Num num){
        return num.getValue();
    }
    
    @Override 
    public int visit(Add add){
        return add.getLeft().accept(this) + add.getRight().accept(this);
    }

    @Override 
    public int visit(Sub sub){
        return sub.getLeft().accept(this) - sub.getRight().accept(this);
    }

    @Override
    public int visit(Mult mult){
        return mult.getLeft().accept(this) * mult.getRight().accept(this);
    }

    @Override 
    public int visit(Div div){
        return div.getLeft().accept(this) / div.getRight().accept(this);
    }
}
