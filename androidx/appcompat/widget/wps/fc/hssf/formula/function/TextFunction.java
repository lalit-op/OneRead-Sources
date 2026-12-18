package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextFunction implements Function {
    protected static final String EMPTY_STRING = "";
    public static final Function CHAR = new Fixed1ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval, i10, i11);
                if (iEvaluateIntArg < 0 || iEvaluateIntArg >= 256) {
                    throw new EvaluationException(ErrorEval.VALUE_INVALID);
                }
                return new StringEval(String.valueOf((char) iEvaluateIntArg));
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };
    public static final Function CODE = new SingleArgTextFunc() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new NumberEval(str.codePointAt(0));
        }
    };
    public static final Function LEN = new SingleArgTextFunc() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new NumberEval(str.length());
        }
    };
    public static final Function LOWER = new SingleArgTextFunc() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new StringEval(str.toLowerCase());
        }
    };
    public static final Function UPPER = new SingleArgTextFunc() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.5
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new StringEval(str.toUpperCase());
        }
    };
    public static final Function TRIM = new SingleArgTextFunc() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.6
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            return new StringEval(str.trim());
        }
    };
    public static final Function CLEAN = new SingleArgTextFunc() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.7
        private boolean isPrintable(char c4) {
            return c4 >= ' ';
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.SingleArgTextFunc
        public ValueEval evaluate(String str) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (isPrintable(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            return new StringEval(sb2.toString());
        }
    };
    public static final Function MID = new Fixed3ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.8
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
            try {
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval2, i10, i11);
                int iEvaluateIntArg2 = TextFunction.evaluateIntArg(valueEval3, i10, i11);
                int i12 = iEvaluateIntArg - 1;
                if (i12 >= 0 && iEvaluateIntArg2 >= 0) {
                    int length = strEvaluateStringArg.length();
                    return (iEvaluateIntArg2 < 0 || i12 > length) ? new StringEval(TextFunction.EMPTY_STRING) : new StringEval(strEvaluateStringArg.substring(i12, Math.min(iEvaluateIntArg2 + i12, length)));
                }
                return ErrorEval.VALUE_INVALID;
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };
    public static final Function LEFT = new LeftRight(true);
    public static final Function RIGHT = new LeftRight(false);
    public static final Function CONCATENATE = new Function() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.9
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
        public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
            StringBuilder sb2 = new StringBuilder();
            for (ValueEval valueEval : valueEvalArr) {
                try {
                    sb2.append(TextFunction.evaluateStringArg(valueEval, i10, i11));
                } catch (EvaluationException e4) {
                    return e4.getErrorEval();
                }
            }
            return new StringEval(sb2.toString());
        }
    };
    public static final Function EXACT = new Fixed2ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.10
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                return BoolEval.valueOf(TextFunction.evaluateStringArg(valueEval, i10, i11).equals(TextFunction.evaluateStringArg(valueEval2, i10, i11)));
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };
    public static final Function TEXT = new Fixed2ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.TextFunction.11
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                double dEvaluateDoubleArg = TextFunction.evaluateDoubleArg(valueEval, i10, i11);
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval2, i10, i11);
                if (strEvaluateStringArg.matches("[\\d,\\#,\\.,\\$,\\,]+")) {
                    return new StringEval(new DecimalFormat(strEvaluateStringArg).format(dEvaluateDoubleArg));
                }
                if (strEvaluateStringArg.indexOf(PackagingURIHelper.FORWARD_SLASH_STRING) != strEvaluateStringArg.lastIndexOf(PackagingURIHelper.FORWARD_SLASH_STRING) || strEvaluateStringArg.indexOf(PackagingURIHelper.FORWARD_SLASH_STRING) < 0 || strEvaluateStringArg.contains("-")) {
                    try {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strEvaluateStringArg);
                        GregorianCalendar gregorianCalendar = new GregorianCalendar(1899, 11, 30, 0, 0, 0);
                        gregorianCalendar.add(5, (int) Math.floor(dEvaluateDoubleArg));
                        gregorianCalendar.add(14, (int) Math.round((dEvaluateDoubleArg - Math.floor(dEvaluateDoubleArg)) * 24.0d * 60.0d * 60.0d * 1000.0d));
                        return new StringEval(simpleDateFormat.format(gregorianCalendar.getTime()));
                    } catch (Exception unused) {
                        return ErrorEval.VALUE_INVALID;
                    }
                }
                double dFloor = Math.floor(dEvaluateDoubleArg);
                double d = dEvaluateDoubleArg - dFloor;
                if (dFloor * d == 0.0d) {
                    return new StringEval("0");
                }
                String[] strArrSplit = strEvaluateStringArg.split(" ");
                if (strArrSplit.length == 2) {
                    strEvaluateStringArg = strArrSplit[1];
                }
                String[] strArrSplit2 = strEvaluateStringArg.split(PackagingURIHelper.FORWARD_SLASH_STRING);
                if (strArrSplit2.length != 2) {
                    return ErrorEval.VALUE_INVALID;
                }
                double d10 = 10.0d;
                double dPow = Math.pow(10.0d, strArrSplit2[1].length()) - 1.0d;
                int iPow = (int) (Math.pow(10.0d, strArrSplit2[1].length()) - 1.0d);
                double dAbs = 1.0d;
                double d11 = 0.0d;
                while (iPow > 0) {
                    double d12 = dPow;
                    for (int iPow2 = (int) (Math.pow(d10, strArrSplit2[1].length()) - 1.0d); iPow2 > 0; iPow2--) {
                        double d13 = iPow2;
                        double d14 = d11;
                        double d15 = iPow;
                        double d16 = (d13 / d15) - d;
                        if (dAbs >= Math.abs(d16)) {
                            dAbs = Math.abs(d16);
                            d12 = d15;
                            d11 = d13;
                        } else {
                            d11 = d14;
                        }
                    }
                    iPow--;
                    dPow = d12;
                    d10 = 10.0d;
                }
                double d17 = dPow;
                DecimalFormat decimalFormat = new DecimalFormat(strArrSplit2[0]);
                DecimalFormat decimalFormat2 = new DecimalFormat(strArrSplit2[1]);
                if (strArrSplit.length != 2) {
                    return new StringEval(decimalFormat.format((d17 * dFloor) + d11) + PackagingURIHelper.FORWARD_SLASH_STRING + decimalFormat2.format(d17));
                }
                return new StringEval(new DecimalFormat(strArrSplit[0]).format(dFloor) + " " + decimalFormat.format(d11) + PackagingURIHelper.FORWARD_SLASH_STRING + decimalFormat2.format(d17));
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };
    public static final Function FIND = new SearchFind(true);
    public static final Function SEARCH = new SearchFind(false);

    public static final class LeftRight extends Var1or2ArgFunction {
        private static final ValueEval DEFAULT_ARG1 = new NumberEval(1.0d);
        private final boolean _isLeft;

        public LeftRight(boolean z10) {
            this._isLeft = z10;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            return evaluate(i10, i11, valueEval, DEFAULT_ARG1);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval2, i10, i11);
                if (iEvaluateIntArg < 0) {
                    return ErrorEval.VALUE_INVALID;
                }
                return new StringEval(this._isLeft ? strEvaluateStringArg.substring(0, Math.min(strEvaluateStringArg.length(), iEvaluateIntArg)) : strEvaluateStringArg.substring(Math.max(0, strEvaluateStringArg.length() - iEvaluateIntArg)));
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    }

    public static final class SearchFind extends Var2or3ArgFunction {
        private final boolean _isCaseSensitive;

        public SearchFind(boolean z10) {
            this._isCaseSensitive = z10;
        }

        private ValueEval eval(String str, String str2, int i10) {
            if (!this._isCaseSensitive) {
                str = str.toUpperCase();
                str2 = str2.toUpperCase();
            }
            int iIndexOf = str.indexOf(str2, i10);
            return iIndexOf == -1 ? ErrorEval.VALUE_INVALID : new NumberEval(iIndexOf + 1);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                return eval(TextFunction.evaluateStringArg(valueEval2, i10, i11), TextFunction.evaluateStringArg(valueEval, i10, i11), 0);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
            try {
                String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
                String strEvaluateStringArg2 = TextFunction.evaluateStringArg(valueEval2, i10, i11);
                int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval3, i10, i11) - 1;
                return iEvaluateIntArg < 0 ? ErrorEval.VALUE_INVALID : eval(strEvaluateStringArg2, strEvaluateStringArg, iEvaluateIntArg);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    }

    public static abstract class SingleArgTextFunc extends Fixed1ArgFunction {
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                return evaluate(TextFunction.evaluateStringArg(valueEval, i10, i11));
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }

        public abstract ValueEval evaluate(String str);
    }

    public static final double evaluateDoubleArg(ValueEval valueEval, int i10, int i11) {
        return OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    public static final int evaluateIntArg(ValueEval valueEval, int i10, int i11) {
        return OperandResolver.coerceValueToInt(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    public static final String evaluateStringArg(ValueEval valueEval, int i10, int i11) {
        return OperandResolver.coerceValueToString(OperandResolver.getSingleValue(valueEval, i10, i11));
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        try {
            return evaluateFunc(valueEvalArr, i10, i11);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    public abstract ValueEval evaluateFunc(ValueEval[] valueEvalArr, int i10, int i11);
}
