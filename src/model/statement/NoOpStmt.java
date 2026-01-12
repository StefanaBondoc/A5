package model.statement;

import exceptions.MyException;
import model.ProgramState;

public class NoOpStmt implements IStmt {
    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new NoOpStmt();
    }

    @Override
    public String toString() {
        return "NoOp";
    }
}
