package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.SheetNameFormatter;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.MissingArgEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.ss.util.CellReference;

/* JADX INFO: loaded from: classes.dex */
public class Address implements Function {
    public static final int REF_ABSOLUTE = 1;
    public static final int REF_RELATIVE = 4;
    public static final int REF_ROW_ABSOLUTE_COLUMN_RELATIVE = 2;
    public static final int REF_ROW_RELATIVE_RELATIVE_ABSOLUTE = 3;

    /* JADX WARN: Code duplicated, block: B:39:0x007a A[Catch: EvaluationException -> 0x0093, TryCatch #0 {EvaluationException -> 0x0093, blocks: (B:8:0x000b, B:10:0x001d, B:25:0x0041, B:27:0x0044, B:30:0x004f, B:31:0x0056, B:33:0x005a, B:36:0x0065, B:37:0x006a, B:39:0x007a, B:40:0x0082, B:18:0x0032, B:19:0x0039), top: B:47:0x000b }] */
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        boolean z10;
        boolean z11;
        String strCoerceValueToString;
        StringBuffer stringBuffer;
        ValueEval singleValue;
        ValueEval singleValue2;
        if (valueEvalArr.length < 2 || valueEvalArr.length > 5) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            int iSingleOperandEvaluate = (int) NumericFunction.singleOperandEvaluate(valueEvalArr[0], i10, i11);
            int iSingleOperandEvaluate2 = (int) NumericFunction.singleOperandEvaluate(valueEvalArr[1], i10, i11);
            int iSingleOperandEvaluate3 = valueEvalArr.length > 2 ? (int) NumericFunction.singleOperandEvaluate(valueEvalArr[2], i10, i11) : 1;
            if (iSingleOperandEvaluate3 != 1) {
                if (iSingleOperandEvaluate3 == 2) {
                    z10 = true;
                } else if (iSingleOperandEvaluate3 == 3) {
                    z10 = false;
                } else {
                    if (iSingleOperandEvaluate3 != 4) {
                        throw new EvaluationException(ErrorEval.VALUE_INVALID);
                    }
                    z10 = false;
                }
                z11 = false;
                if (valueEvalArr.length > 3 && (singleValue2 = OperandResolver.getSingleValue(valueEvalArr[3], i10, i11)) != MissingArgEval.instance) {
                    OperandResolver.coerceValueToBoolean(singleValue2, false).booleanValue();
                }
                strCoerceValueToString = null;
                if (valueEvalArr.length == 5 && (singleValue = OperandResolver.getSingleValue(valueEvalArr[4], i10, i11)) != MissingArgEval.instance) {
                    strCoerceValueToString = OperandResolver.coerceValueToString(singleValue);
                }
                CellReference cellReference = new CellReference(iSingleOperandEvaluate - 1, iSingleOperandEvaluate2 - 1, z10, z11);
                stringBuffer = new StringBuffer(32);
                if (strCoerceValueToString != null) {
                    SheetNameFormatter.appendFormat(stringBuffer, strCoerceValueToString);
                    stringBuffer.append('!');
                }
                stringBuffer.append(cellReference.formatAsString());
                return new StringEval(stringBuffer.toString());
            }
            z10 = true;
            z11 = true;
            if (valueEvalArr.length > 3) {
                OperandResolver.coerceValueToBoolean(singleValue2, false).booleanValue();
            }
            strCoerceValueToString = null;
            if (valueEvalArr.length == 5) {
                strCoerceValueToString = OperandResolver.coerceValueToString(singleValue);
            }
            CellReference cellReference2 = new CellReference(iSingleOperandEvaluate - 1, iSingleOperandEvaluate2 - 1, z10, z11);
            stringBuffer = new StringBuffer(32);
            if (strCoerceValueToString != null) {
                SheetNameFormatter.appendFormat(stringBuffer, strCoerceValueToString);
                stringBuffer.append('!');
            }
            stringBuffer.append(cellReference2.formatAsString());
            return new StringEval(stringBuffer.toString());
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
