package androidx.appcompat.widget.wps.fc.hssf.formula.atp;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.OperationEvaluationContext;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.ss.util.DateUtil;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class YearFrac implements FreeRefFunction {
    public static final FreeRefFunction instance = new YearFrac();

    private YearFrac() {
    }

    private static double evaluateDateArg(ValueEval valueEval, int i10, int i11) {
        ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, (short) i11);
        if (!(singleValue instanceof StringEval)) {
            return OperandResolver.coerceValueToDouble(singleValue);
        }
        String stringValue = ((StringEval) singleValue).getStringValue();
        Double d = OperandResolver.parseDouble(stringValue);
        return d != null ? d.doubleValue() : DateUtil.getExcelDate(parseDate(stringValue), false);
    }

    private static int evaluateIntArg(ValueEval valueEval, int i10, int i11) {
        return OperandResolver.coerceValueToInt(OperandResolver.getSingleValue(valueEval, i10, (short) i11));
    }

    private static Calendar makeDate(int i10, int i11, int i12) throws EvaluationException {
        if (i11 < 1 || i11 > 12) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(i10, i11 - 1, 1, 0, 0, 0);
        gregorianCalendar.set(14, 0);
        if (i12 < 1 || i12 > gregorianCalendar.getActualMaximum(5)) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        gregorianCalendar.set(5, i12);
        return gregorianCalendar;
    }

    private static Calendar parseDate(String str) throws EvaluationException {
        String[] strArrSplit = Pattern.compile(PackagingURIHelper.FORWARD_SLASH_STRING).split(str);
        if (strArrSplit.length != 3) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        String strSubstring = strArrSplit[2];
        int iIndexOf = strSubstring.indexOf(32);
        if (iIndexOf > 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            int i10 = Integer.parseInt(strArrSplit[0]);
            int i11 = Integer.parseInt(strArrSplit[1]);
            int i12 = Integer.parseInt(strSubstring);
            if (i10 < 0 || i11 < 0 || i12 < 0 || (i10 > 12 && i11 > 12 && i12 > 12)) {
                throw new EvaluationException(ErrorEval.VALUE_INVALID);
            }
            if (i10 < 1900 || i10 >= 9999) {
                throw new RuntimeException(a.i("Unable to determine date format for text '", str, "'"));
            }
            return makeDate(i10, i11, i12);
        } catch (NumberFormatException unused) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        int iEvaluateIntArg;
        int rowIndex = operationEvaluationContext.getRowIndex();
        int columnIndex = operationEvaluationContext.getColumnIndex();
        try {
            int length = valueEvalArr.length;
            if (length == 2) {
                iEvaluateIntArg = 0;
            } else {
                if (length != 3) {
                    return ErrorEval.VALUE_INVALID;
                }
                iEvaluateIntArg = evaluateIntArg(valueEvalArr[2], rowIndex, columnIndex);
            }
            return new NumberEval(YearFracCalculator.calculate(evaluateDateArg(valueEvalArr[0], rowIndex, columnIndex), evaluateDateArg(valueEvalArr[1], rowIndex, columnIndex), iEvaluateIntArg));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
