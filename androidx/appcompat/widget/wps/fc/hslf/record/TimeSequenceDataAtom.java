package androidx.appcompat.widget.wps.fc.hslf.record;

import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class TimeSequenceDataAtom extends PositionDependentRecordAtom {
    private static long _type = 61761;
    private byte[] _header;
    private int concurrency;
    private boolean fConcurrencyPropertyUsed;
    private boolean fNextActionPropertyUsed;
    private boolean fPreviousActionPropertyUsed;
    private int nextAction;
    private int previousAction;
    private int reserved1;
    private byte[] reserved2;

    public TimeSequenceDataAtom(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        this.concurrency = LittleEndian.getInt(bArr, i10 + 8);
        this.nextAction = LittleEndian.getInt(bArr, i10 + 12);
        this.previousAction = LittleEndian.getInt(bArr, i10 + 16);
        this.reserved1 = LittleEndian.getInt(bArr, i10 + 20);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public void dispose() {
        this._header = null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public long getRecordType() {
        return _type;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.PositionDependentRecordAtom, androidx.appcompat.widget.wps.fc.hslf.record.PositionDependentRecord
    public void updateOtherRecordReferences(Hashtable<Integer, Integer> hashtable) {
    }
}
