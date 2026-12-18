package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.AreaEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BlankEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class LogicalFunction extends Fixed1ArgFunction {
    public static final Function ISLOGICAL = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return valueEval instanceof BoolEval;
        }
    };
    public static final Function ISNONTEXT = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return !(valueEval instanceof StringEval);
        }
    };
    public static final Function ISNUMBER = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return valueEval instanceof NumberEval;
        }
    };
    public static final Function ISTEXT = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return valueEval instanceof StringEval;
        }
    };
    public static final Function ISBLANK = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.5
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return valueEval instanceof BlankEval;
        }
    };
    public static final Function ISERROR = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.6
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return valueEval instanceof ErrorEval;
        }
    };
    public static final Function ISNA = new LogicalFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.7
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction
        public boolean evaluate(ValueEval valueEval) {
            return valueEval == ErrorEval.NA;
        }
    };
    public static final Function ISREF = new Fixed1ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.LogicalFunction.8
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            return ((valueEval instanceof RefEval) || (valueEval instanceof AreaEval)) ? BoolEval.TRUE : BoolEval.FALSE;
        }
    };

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        ValueEval errorEval;
        try {
            errorEval = OperandResolver.getSingleValue(valueEval, i10, i11);
        } catch (EvaluationException e4) {
            errorEval = e4.getErrorEval();
        }
        return BoolEval.valueOf(evaluate(errorEval));
    }

    public abstract boolean evaluate(ValueEval valueEval);
}
