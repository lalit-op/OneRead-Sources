package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
public class Tbkd {
    private short dcpDepend;
    private boolean fMarkDelete;
    private boolean fTextOverflow;
    private boolean fUnk;
    private short itxbxs;

    public Tbkd(byte[] bArr, int i10) {
        this.itxbxs = LittleEndian.getShort(bArr, i10);
        this.dcpDepend = LittleEndian.getShort(bArr, i10 + 2);
        short s10 = LittleEndian.getShort(bArr, i10 + 4);
        this.fMarkDelete = (s10 & 32) != 0;
        this.fUnk = (s10 & 16) != 0;
        this.fTextOverflow = (s10 & 8) != 0;
    }

    public static int getSize() {
        return 6;
    }

    public int getTxbxIndex() {
        return this.itxbxs;
    }
}
