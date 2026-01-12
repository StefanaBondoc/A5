package model.statement;

import exceptions.DictException;
import exceptions.MyException;
import model.ProgramState;
import model.expression.IExp;
import model.type.RefType;
import model.value.IValue;
import model.value.RefValue;

public class WriteHeapStmt implements IStmt{
    private String varName;
    private IExp expression;

    public WriteHeapStmt(String varName, IExp expression){
        this.varName = varName;
        this.expression = expression;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        if (!prg.getSymTable().isDefined(varName)) {
            throw new MyException("Variable " + varName + " not declared");
        }

        IValue varValue;
        try {
            varValue = prg.getSymTable().get(varName);
        } catch (DictException e) {
            throw new MyException(e.getMessage());
        }
        if (!(varValue instanceof RefValue)) {
            throw new MyException("Variable " + varName + " is not of RefType");
        }

        RefValue refValue = (RefValue) varValue;
        Integer address = refValue.getAddress();

        if (!prg.getHeap().isDefined(address)) {
            throw new MyException("Address " + address + " is not allocated in heap");
        }

        IValue value;
        try {
            value = expression.evaluate(prg.getSymTable(), prg.getHeap());
        } catch (MyException e) {
            throw new MyException(e.getMessage());
        }
        if (!value.getType().equals(((RefType) refValue.getType()).getInner())) {
            throw new MyException("Type of expression and type of variable do not match");
        }

        //Heap entry is updated to the result of the expression evaluation
        prg.getHeap().put(address, value);
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new WriteHeapStmt(varName, expression.deepCopy());
    }

    @Override
    public String toString() {
        return "WriteHeapStmt(" + varName + ", " + expression + ")";
    }
}
