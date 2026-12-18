package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Value extends Fixed1ArgFunction {
    private static final int MIN_DISTANCE_BETWEEN_THOUSANDS_SEPARATOR = 4;
    private static final Double ZERO = new Double(0.0d);

    private static Double convertTextToNumber(String str) {
        int length = str.length();
        boolean z10 = false;
        int i10 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                break;
            }
            if (cCharAt != ' ') {
                if (cCharAt != '$') {
                    if (cCharAt != '+') {
                        if (cCharAt != '-' || z12 || z13) {
                            return null;
                        }
                        z12 = true;
                    } else {
                        if (z12 || z13) {
                            return null;
                        }
                        z13 = true;
                    }
                } else {
                    if (z11) {
                        return null;
                    }
                    z11 = true;
                }
            }
            i10++;
        }
        if (i10 >= length) {
            if (z11 || z12 || z13) {
                return null;
            }
            return ZERO;
        }
        StringBuffer stringBuffer = new StringBuffer(length);
        int i11 = -32768;
        while (i10 < length) {
            char cCharAt2 = str.charAt(i10);
            if (Character.isDigit(cCharAt2)) {
                stringBuffer.append(cCharAt2);
            } else if (cCharAt2 != ' ') {
                if (cCharAt2 != ',') {
                    if (cCharAt2 != '.') {
                        if ((cCharAt2 != 'E' && cCharAt2 != 'e') || i10 - i11 < 4) {
                            return null;
                        }
                        stringBuffer.append(str.substring(i10));
                        i10 = length;
                    } else {
                        if (z10 || i10 - i11 < 4) {
                            return null;
                        }
                        stringBuffer.append('.');
                        z10 = true;
                    }
                } else {
                    if (z10 || i10 - i11 < 4) {
                        return null;
                    }
                    i11 = i10;
                }
            } else if (str.substring(i10).trim().length() > 0) {
                return null;
            }
            i10++;
        }
        if (!z10 && i10 - i11 < 4) {
            return null;
        }
        try {
            double d = Double.parseDouble(stringBuffer.toString());
            if (z12) {
                d = -d;
            }
            return new Double(d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        try {
            Double dConvertTextToNumber = convertTextToNumber(OperandResolver.coerceValueToString(OperandResolver.getSingleValue(valueEval, i10, i11)));
            return dConvertTextToNumber == null ? ErrorEval.VALUE_INVALID : new NumberEval(dConvertTextToNumber.doubleValue());
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
