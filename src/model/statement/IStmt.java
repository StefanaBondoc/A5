package model.statement;

import exceptions.MyException;
import model.ProgramState;

public interface IStmt {
    ProgramState execute(ProgramState prg) throws MyException;
    IStmt deepCopy();
}
