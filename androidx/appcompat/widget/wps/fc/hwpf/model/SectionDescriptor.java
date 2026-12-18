package androidx.appcompat.widget.wps.fc.hwpf.model;

import a.j;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class SectionDescriptor {
    private int fcMpr;
    private int fcSepx;
    private short fn;
    private short fnMpr;

    public SectionDescriptor() {
    }

    public SectionDescriptor(byte[] bArr, int i10) {
        this.fn = LittleEndian.getShort(bArr, i10);
        int i11 = i10 + 2;
        this.fcSepx = LittleEndian.getInt(bArr, i11);
        int i12 = i11 + 4;
        this.fnMpr = LittleEndian.getShort(bArr, i12);
        this.fcMpr = LittleEndian.getInt(bArr, i12 + 2);
    }

    public boolean equals(Object obj) {
        SectionDescriptor sectionDescriptor = (SectionDescriptor) obj;
        return sectionDescriptor.fn == this.fn && sectionDescriptor.fnMpr == this.fnMpr;
    }

    public int getFc() {
        return this.fcSepx;
    }

    public void setFc(int i10) {
        this.fcSepx = i10;
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[12];
        LittleEndian.putShort(bArr, 0, this.fn);
        LittleEndian.putInt(bArr, 2, this.fcSepx);
        LittleEndian.putShort(bArr, 6, this.fnMpr);
        LittleEndian.putInt(bArr, 8, this.fcMpr);
        return bArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[SED] (fn: ");
        sb2.append((int) this.fn);
        sb2.append("; fcSepx: ");
        sb2.append(this.fcSepx);
        sb2.append("; fnMpr: ");
        sb2.append((int) this.fnMpr);
        sb2.append("; fcMpr: ");
        return j.j(sb2, this.fcMpr, ")");
    }
}
