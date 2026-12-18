package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.util.AreaReference;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;

/* JADX INFO: loaded from: classes.dex */
public final class AreaPtg extends Area2DPtgBase {
    public static final short sid = 37;

    public AreaPtg(int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13) {
        super(i10, i11, i12, i13, z10, z11, z12, z13);
    }

    public AreaPtg(AreaReference areaReference) {
        super(areaReference);
    }

    public AreaPtg(LittleEndianInput littleEndianInput) {
        super(littleEndianInput);
    }

    public AreaPtg(String str) {
        super(new AreaReference(str));
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area2DPtgBase
    public byte getSid() {
        return Field.PAGEREF;
    }
}
