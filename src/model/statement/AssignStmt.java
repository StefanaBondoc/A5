package model.statement;

import exceptions.MyException;
import exceptions.DictException;
import model.ProgramState;
import model.adt.IDict;
import model.expression.IExp;
import model.value.IValue;

public class AssignStmt implements IStmt {
    private  String id;
    private IExp exp;

    public AssignStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public ProgramState execute(ProgramState prg) throws MyException {
        IDict<String, IValue> symTable = prg.getSymTable();
        if (symTable.isDefined(this.id)) {
            IValue val;
            try{
                val = this.exp.evaluate(symTable, prg.getHeap());
            } catch (MyException e) {
                throw new MyException("Assignment statement: " + e.getMessage());
            }
            try {
                if(val.getType().equals(symTable.get(id).getType())) {
                    symTable.put(id, val);
                } else {
                    throw new MyException("Assignment statement: declared type of variable " + id +
                            " and type of the assigned expression do not match");
                }
            } catch (DictException e) {
                throw new MyException("Assignment statement: " + e.getMessage());
            }
        } else {
            throw new MyException("Assignment statement: the used variable " + id + " was not declared before");
        }
        return null;
    }

    @Override
    public IStmt deepCopy() {
        return new AssignStmt(this.id, this.exp.deepCopy());
    }

    @Override
    public String toString() {
        return this.id + " = " + this.exp.toString();
        }
}
