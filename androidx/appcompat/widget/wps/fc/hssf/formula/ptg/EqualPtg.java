package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

/* JADX INFO: loaded from: classes.dex */
public final class EqualPtg extends ValueOperatorPtg {
    public static final ValueOperatorPtg instance = new EqualPtg();
    public static final byte sid = 11;

    private EqualPtg() {
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg
    public int getNumberOfOperands() {
        return 2;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ValueOperatorPtg
    public byte getSid() {
        return (byte) 11;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg
    public String toFormulaString(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strArr[0]);
        stringBuffer.append("=");
        stringBuffer.append(strArr[1]);
        return stringBuffer.toString();
    }
}
