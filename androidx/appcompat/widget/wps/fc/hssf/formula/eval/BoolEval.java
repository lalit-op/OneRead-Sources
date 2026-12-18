package androidx.appcompat.widget.wps.fc.hssf.formula.eval;

/* JADX INFO: loaded from: classes.dex */
public final class BoolEval implements NumericValueEval, StringValueEval {
    public static final BoolEval FALSE = new BoolEval(false);
    public static final BoolEval TRUE = new BoolEval(true);
    private boolean _value;

    private BoolEval(boolean z10) {
        this._value = z10;
    }

    public static final BoolEval valueOf(boolean z10) {
        return z10 ? TRUE : FALSE;
    }

    public boolean getBooleanValue() {
        return this._value;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumericValueEval
    public double getNumberValue() {
        return this._value ? 1.0d : 0.0d;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringValueEval
    public String getStringValue() {
        return this._value ? "TRUE" : "FALSE";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(BoolEval.class.getName());
        sb2.append(" [");
        sb2.append(getStringValue());
        sb2.append("]");
        return sb2.toString();
    }
}
