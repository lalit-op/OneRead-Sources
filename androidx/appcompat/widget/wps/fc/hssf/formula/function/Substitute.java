package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Substitute extends Var3or4ArgFunction {
    private static String replaceAllOccurrences(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = 0;
        while (true) {
            int iIndexOf = str.indexOf(str2, length);
            if (iIndexOf < 0) {
                stringBuffer.append(str.substring(length));
                return stringBuffer.toString();
            }
            stringBuffer.append(str.substring(length, iIndexOf));
            stringBuffer.append(str3);
            length = str2.length() + iIndexOf;
        }
    }

    private static String replaceOneOccurrence(String str, String str2, String str3, int i10) {
        if (str2.length() < 1) {
            return str;
        }
        int length = 0;
        int i11 = 0;
        while (true) {
            int iIndexOf = str.indexOf(str2, length);
            if (iIndexOf < 0) {
                return str;
            }
            i11++;
            if (i11 == i10) {
                StringBuffer stringBuffer = new StringBuffer(str3.length() + str.length());
                stringBuffer.append(str.substring(0, iIndexOf));
                stringBuffer.append(str3);
                stringBuffer.append(str.substring(str2.length() + iIndexOf));
                return stringBuffer.toString();
            }
            length = iIndexOf + str2.length();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            return new StringEval(replaceAllOccurrences(TextFunction.evaluateStringArg(valueEval, i10, i11), TextFunction.evaluateStringArg(valueEval2, i10, i11), TextFunction.evaluateStringArg(valueEval3, i10, i11)));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        try {
            String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
            String strEvaluateStringArg2 = TextFunction.evaluateStringArg(valueEval2, i10, i11);
            String strEvaluateStringArg3 = TextFunction.evaluateStringArg(valueEval3, i10, i11);
            int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval4, i10, i11);
            return iEvaluateIntArg < 1 ? ErrorEval.VALUE_INVALID : new StringEval(replaceOneOccurrence(strEvaluateStringArg, strEvaluateStringArg2, strEvaluateStringArg3, iEvaluateIntArg));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
