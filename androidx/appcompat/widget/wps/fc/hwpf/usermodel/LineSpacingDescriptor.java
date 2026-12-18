package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import a.j;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
public final class LineSpacingDescriptor implements Cloneable {
    short _dyaLine;
    short _fMultiLinespace;

    public LineSpacingDescriptor() {
        this._dyaLine = EscherProperties.GEOTEXT__REVERSEROWORDER;
        this._fMultiLinespace = (short) 1;
    }

    public LineSpacingDescriptor(byte[] bArr, int i10) {
        this._dyaLine = LittleEndian.getShort(bArr, i10);
        this._fMultiLinespace = LittleEndian.getShort(bArr, i10 + 2);
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        LineSpacingDescriptor lineSpacingDescriptor = (LineSpacingDescriptor) obj;
        return this._dyaLine == lineSpacingDescriptor._dyaLine && this._fMultiLinespace == lineSpacingDescriptor._fMultiLinespace;
    }

    public short getDyaLine() {
        return this._dyaLine;
    }

    public short getMultiLinespace() {
        return this._fMultiLinespace;
    }

    public boolean isEmpty() {
        return this._dyaLine == 0 && this._fMultiLinespace == 0;
    }

    public void serialize(byte[] bArr, int i10) {
        LittleEndian.putShort(bArr, i10, this._dyaLine);
        LittleEndian.putShort(bArr, i10 + 2, this._fMultiLinespace);
    }

    public void setDyaLine(short s10) {
        this._dyaLine = s10;
    }

    public void setMultiLinespace(short s10) {
        this._fMultiLinespace = s10;
    }

    public int toInt() {
        byte[] bArr = new byte[4];
        serialize(bArr, 0);
        return LittleEndian.getInt(bArr);
    }

    public String toString() {
        if (isEmpty()) {
            return "[LSPD] EMPTY";
        }
        StringBuilder sb2 = new StringBuilder("[LSPD] (dyaLine: ");
        sb2.append((int) this._dyaLine);
        sb2.append("; fMultLinespace: ");
        return j.j(sb2, this._fMultiLinespace, ")");
    }
}
