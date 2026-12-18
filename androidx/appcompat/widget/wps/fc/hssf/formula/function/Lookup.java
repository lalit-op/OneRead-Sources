package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Lookup extends Var2or3ArgFunction {
    private static LookupUtils.ValueVector createVector(TwoDEval twoDEval) {
        LookupUtils.ValueVector valueVectorCreateVector = LookupUtils.createVector(twoDEval);
        if (valueVectorCreateVector != null) {
            return valueVectorCreateVector;
        }
        throw new RuntimeException("non-vector lookup or result areas not supported yet");
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        throw new RuntimeException("Two arg version of LOOKUP not supported yet");
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
            TwoDEval twoDEvalResolveTableArrayArg = LookupUtils.resolveTableArrayArg(valueEval2);
            TwoDEval twoDEvalResolveTableArrayArg2 = LookupUtils.resolveTableArrayArg(valueEval3);
            LookupUtils.ValueVector valueVectorCreateVector = createVector(twoDEvalResolveTableArrayArg);
            LookupUtils.ValueVector valueVectorCreateVector2 = createVector(twoDEvalResolveTableArrayArg2);
            if (valueVectorCreateVector.getSize() > valueVectorCreateVector2.getSize()) {
                throw new RuntimeException("Lookup vector and result vector of differing sizes not supported yet");
            }
            int iLookupIndexOfValue = LookupUtils.lookupIndexOfValue(singleValue, valueVectorCreateVector, true);
            if (iLookupIndexOfValue >= 0) {
                return valueVectorCreateVector2.getItem(iLookupIndexOfValue);
            }
            return null;
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
