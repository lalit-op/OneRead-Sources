package androidx.appcompat.widget.wps.fc.hssf.util;

import androidx.appcompat.widget.wps.fc.hssf.record.RecordInputStream;

/* JADX INFO: loaded from: classes.dex */
public class CellRangeAddressList extends androidx.appcompat.widget.wps.fc.ss.util.CellRangeAddressList {
    public CellRangeAddressList() {
    }

    public CellRangeAddressList(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
    }

    public CellRangeAddressList(RecordInputStream recordInputStream) {
        int uShort = recordInputStream.readUShort();
        for (int i10 = 0; i10 < uShort; i10++) {
            this._list.add(new CellRangeAddress(recordInputStream));
        }
    }
}
