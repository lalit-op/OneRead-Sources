package w1;

import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public class p extends o {
    public r B;

    @Override // w1.h, w1.e, w1.b, w1.g
    public void dispose() {
        super.dispose();
        r rVar = this.B;
        if (rVar != null) {
            rVar.dispose();
            this.B = null;
        }
    }

    @Override // w1.b, w1.g
    public final Rectangle getBounds() {
        r rVar = this.B;
        return rVar != null ? rVar.d : this.d;
    }

    @Override // w1.h, w1.e, w1.b, w1.g
    public short getType() {
        return (short) 2;
    }
}
