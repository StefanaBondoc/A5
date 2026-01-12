package model.statement;

import exceptions.MyException;
import model.ProgramState;
import model.expression.IExp;
import model.value.IValue;

public class PrintStmt implements IStmt {
    private IExp exp;

    public  PrintStmt(IExp exp) {
        this.exp = exp;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IValue val;
        try {
            val = this.exp.evaluate(prg.getSymTable(), prg.getHeap());
        } catch (MyException e) {
            throw new MyException("PrintStmt: " + e.getMessage());
        }
        prg.getOutput().add(val);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new PrintStmt(this.exp.deepCopy());
    }

    @Override
    public String toString() {
        return "print(" + this.exp.toString() + ")";
    }
}
