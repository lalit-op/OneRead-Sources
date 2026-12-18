package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.OperationEvaluationContext;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BlankEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.MissingArgEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Indirect implements FreeRefFunction {
    public static final FreeRefFunction instance = new Indirect();

    private Indirect() {
    }

    private static boolean canTrim(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        if (length < 0) {
            return false;
        }
        return Character.isWhitespace(charSequence.charAt(0)) || Character.isWhitespace(charSequence.charAt(length));
    }

    private static boolean evaluateBooleanArg(ValueEval valueEval, OperationEvaluationContext operationEvaluationContext) {
        ValueEval singleValue = OperandResolver.getSingleValue(valueEval, operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex());
        if (singleValue == BlankEval.instance || singleValue == MissingArgEval.instance) {
            return false;
        }
        return OperandResolver.coerceValueToBoolean(singleValue, false).booleanValue();
    }

    private static ValueEval evaluateIndirect(OperationEvaluationContext operationEvaluationContext, String str, boolean z10) {
        String str2;
        String str3;
        String strTrim;
        String strTrim2;
        int iLastIndexOf = str.lastIndexOf(33);
        if (iLastIndexOf < 0) {
            str2 = null;
            str3 = null;
        } else {
            String[] workbookAndSheetName = parseWorkbookAndSheetName(str.subSequence(0, iLastIndexOf));
            if (workbookAndSheetName == null) {
                return ErrorEval.REF_INVALID;
            }
            str2 = workbookAndSheetName[0];
            String str4 = workbookAndSheetName[1];
            str = str.substring(iLastIndexOf + 1);
            str3 = str4;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf < 0) {
            strTrim2 = str.trim();
            strTrim = null;
        } else {
            String strTrim3 = str.substring(0, iIndexOf).trim();
            strTrim = str.substring(iIndexOf + 1).trim();
            strTrim2 = strTrim3;
        }
        return operationEvaluationContext.getDynamicReference(str2, str3, strTrim2, strTrim, z10);
    }

    private static String[] parseWorkbookAndSheetName(CharSequence charSequence) {
        String strUnescapeString;
        int i10;
        int length = charSequence.length() - 1;
        if (length < 0 || canTrim(charSequence)) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        if (Character.isWhitespace(cCharAt)) {
            return null;
        }
        if (cCharAt != '\'') {
            if (cCharAt != '[') {
                return new String[]{null, charSequence.toString()};
            }
            int iLastIndexOf = charSequence.toString().lastIndexOf(93);
            if (iLastIndexOf < 0) {
                return null;
            }
            CharSequence charSequenceSubSequence = charSequence.subSequence(1, iLastIndexOf);
            if (canTrim(charSequenceSubSequence)) {
                return null;
            }
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(iLastIndexOf + 1, charSequence.length());
            if (canTrim(charSequenceSubSequence2)) {
                return null;
            }
            return new String[]{charSequenceSubSequence.toString(), charSequenceSubSequence2.toString()};
        }
        if (charSequence.charAt(length) != '\'') {
            return null;
        }
        char cCharAt2 = charSequence.charAt(1);
        if (Character.isWhitespace(cCharAt2)) {
            return null;
        }
        if (cCharAt2 == '[') {
            int iLastIndexOf2 = charSequence.toString().lastIndexOf(93);
            if (iLastIndexOf2 < 0 || (strUnescapeString = unescapeString(charSequence.subSequence(2, iLastIndexOf2))) == null || canTrim(strUnescapeString)) {
                return null;
            }
            i10 = iLastIndexOf2 + 1;
        } else {
            strUnescapeString = null;
            i10 = 1;
        }
        String strUnescapeString2 = unescapeString(charSequence.subSequence(i10, length));
        if (strUnescapeString2 == null) {
            return null;
        }
        return new String[]{strUnescapeString, strUnescapeString2};
    }

    private static String unescapeString(CharSequence charSequence) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i10 = 0;
        while (i10 < length) {
            char cCharAt2 = charSequence.charAt(i10);
            if (cCharAt2 == '\'') {
                i10++;
                if (i10 >= length || (cCharAt = charSequence.charAt(i10)) != '\'') {
                    return null;
                }
                cCharAt2 = cCharAt;
            }
            sb2.append(cCharAt2);
            i10++;
        }
        return sb2.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        boolean zEvaluateBooleanArg = true;
        if (valueEvalArr.length < 1) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            String strCoerceValueToString = OperandResolver.coerceValueToString(OperandResolver.getSingleValue(valueEvalArr[0], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()));
            int length = valueEvalArr.length;
            if (length != 1) {
                if (length != 2) {
                    return ErrorEval.VALUE_INVALID;
                }
                zEvaluateBooleanArg = evaluateBooleanArg(valueEvalArr[1], operationEvaluationContext);
            }
            return evaluateIndirect(operationEvaluationContext, strCoerceValueToString, zEvaluateBooleanArg);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
