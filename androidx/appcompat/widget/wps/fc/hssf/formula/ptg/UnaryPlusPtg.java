package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

/* JADX INFO: loaded from: classes.dex */
public final class UnaryPlusPtg extends ValueOperatorPtg {
    private static final String ADD = "+";
    public static final ValueOperatorPtg instance = new UnaryPlusPtg();
    public static final byte sid = 18;

    private UnaryPlusPtg() {
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg
    public int getNumberOfOperands() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ValueOperatorPtg
    public byte getSid() {
        return (byte) 18;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg
    public String toFormulaString(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer(ADD);
        stringBuffer.append(strArr[0]);
        return stringBuffer.toString();
    }
}
