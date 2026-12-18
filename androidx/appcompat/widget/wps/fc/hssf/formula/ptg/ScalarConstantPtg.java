package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScalarConstantPtg extends Ptg {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public final byte getDefaultOperandClass() {
        return (byte) 32;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public final boolean isBaseToken() {
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(getClass().getName());
        stringBuffer.append(" [");
        stringBuffer.append(toFormulaString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
