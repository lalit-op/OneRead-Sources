package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class RefNPtg extends Ref2DPtgBase {
    public static final byte sid = 44;

    public RefNPtg(LittleEndianInput littleEndianInput) {
        super(littleEndianInput);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ref2DPtgBase
    public byte getSid() {
        return (byte) 44;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ref2DPtgBase, androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public /* bridge */ /* synthetic */ void write(LittleEndianOutput littleEndianOutput) {
        super.write(littleEndianOutput);
    }
}
