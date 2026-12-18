package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BlankEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.MissingArgEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Index implements Function2Arg, Function3Arg, Function4Arg {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private static TwoDEval convertFirstArg(ValueEval valueEval) {
        if (valueEval instanceof RefEval) {
            return ((RefEval) valueEval).offset(0, 0, 0, 0);
        }
        if (valueEval instanceof TwoDEval) {
            return (TwoDEval) valueEval;
        }
        throw new RuntimeException(a.f(valueEval, new StringBuilder("Incomplete code - cannot handle first arg of type ("), ")"));
    }

    private static ValueEval getValueFromArea(TwoDEval twoDEval, int i10, int i11) throws EvaluationException {
        TwoDEval row;
        if (i10 == 0) {
            row = twoDEval;
        } else {
            if (i10 > twoDEval.getHeight()) {
                throw new EvaluationException(ErrorEval.REF_INVALID);
            }
            row = twoDEval.getRow(i10 - 1);
        }
        if (i11 == 0) {
            return row;
        }
        if (i11 <= twoDEval.getWidth()) {
            return row.getColumn(i11 - 1);
        }
        throw new EvaluationException(ErrorEval.REF_INVALID);
    }

    private static int resolveIndexArg(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
        if (singleValue == MissingArgEval.instance || singleValue == BlankEval.instance) {
            return 0;
        }
        int iCoerceValueToInt = OperandResolver.coerceValueToInt(singleValue);
        if (iCoerceValueToInt >= 0) {
            return iCoerceValueToInt;
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        TwoDEval twoDEvalConvertFirstArg = convertFirstArg(valueEval);
        try {
            int iResolveIndexArg = resolveIndexArg(valueEval2, i10, i11);
            int i12 = 0;
            if (!twoDEvalConvertFirstArg.isColumn()) {
                if (!twoDEvalConvertFirstArg.isRow()) {
                    return ErrorEval.REF_INVALID;
                }
                i12 = iResolveIndexArg;
                iResolveIndexArg = 0;
            }
            return getValueFromArea(twoDEvalConvertFirstArg, iResolveIndexArg, i12);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            return getValueFromArea(convertFirstArg(valueEval), resolveIndexArg(valueEval2, i10, i11), resolveIndexArg(valueEval3, i10, i11));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        throw new RuntimeException("Incomplete code - don't know how to support the 'area_num' parameter yet)");
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length;
        if (length == 2) {
            return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1]);
        }
        if (length != 3) {
            return length != 4 ? ErrorEval.VALUE_INVALID : evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2], valueEvalArr[3]);
        }
        return evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1], valueEvalArr[2]);
    }
}
