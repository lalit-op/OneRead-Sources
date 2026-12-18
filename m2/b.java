package m2;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hssf.record.RowRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IFont;

/* JADX INFO: loaded from: classes.dex */
public final class b extends n2.b {
    public b(n2.e eVar, c cVar, RowRecord rowRecord) {
        int i10;
        super((rowRecord.getLastCol() - rowRecord.getFirstCol()) + 5);
        this.f14666a = cVar;
        rowRecord.setEmpty();
        this.d = rowRecord.getRowNumber();
        this.f14667b = rowRecord.getFirstCol();
        this.f14668c = Math.max(this.f14668c, rowRecord.getLastCol());
        this.f14669e = rowRecord.getXFIndex();
        int i11 = 0;
        while (true) {
            int i12 = this.f14669e;
            i10 = Variant.VT_ILLEGAL >> i11;
            if ((i12 & i10) <= eVar.f14701g.size()) {
                break;
            } else {
                i11++;
            }
        }
        this.f14669e &= i10;
        this.f14671g.c((short) 0, Boolean.valueOf(rowRecord.getZeroHeight()));
        short height = rowRecord.getHeight();
        this.f14670f = (int) ((((Short.MIN_VALUE & height) != 0 ? (short) 255 : (short) (height & IFont.COLOR_NORMAL)) / 20) * x1.a.f18670f);
    }
}
