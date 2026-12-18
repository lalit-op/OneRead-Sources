package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

/* JADX INFO: loaded from: classes.dex */
public abstract class ControlPtg extends Ptg {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public final byte getDefaultOperandClass() {
        throw new IllegalStateException("Control tokens are not classified");
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public boolean isBaseToken() {
        return true;
    }
}
