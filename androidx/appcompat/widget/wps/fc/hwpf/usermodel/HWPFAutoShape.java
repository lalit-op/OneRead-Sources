package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;

/* JADX INFO: loaded from: classes.dex */
public class HWPFAutoShape extends HWPFShape {
    public HWPFAutoShape(EscherContainerRecord escherContainerRecord, HWPFShape hWPFShape) {
        super(escherContainerRecord, hWPFShape);
    }

    public String getShapeName() {
        return c.y(this.escherContainer);
    }
}
