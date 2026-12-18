package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Vlookup extends Var3or4ArgFunction {
    private static final ValueEval DEFAULT_ARG3 = BoolEval.TRUE;

    private LookupUtils.ValueVector createResultColumnVector(TwoDEval twoDEval, int i10) throws EvaluationException {
        if (i10 < twoDEval.getWidth()) {
            return LookupUtils.createColumnVector(twoDEval, i10);
        }
        throw EvaluationException.invalidRef();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        return evaluate(i10, i11, valueEval, valueEval2, valueEval3, DEFAULT_ARG3);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        try {
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
            TwoDEval twoDEvalResolveTableArrayArg = LookupUtils.resolveTableArrayArg(valueEval2);
            return createResultColumnVector(twoDEvalResolveTableArrayArg, LookupUtils.resolveRowOrColIndexArg(valueEval3, i10, i11)).getItem(LookupUtils.lookupIndexOfValue(i10, i11, singleValue, LookupUtils.createColumnVector(twoDEvalResolveTableArrayArg, 0), LookupUtils.resolveRangeLookupArg(valueEval4, i10, i11)));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
