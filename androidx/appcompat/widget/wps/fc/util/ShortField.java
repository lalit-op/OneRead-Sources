package androidx.appcompat.widget.wps.fc.util;

import alldocumentreader.office.viewer.filereader.utils.d;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class ShortField implements FixedField {
    private final int _offset;
    private short _value;

    public ShortField(int i10) {
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(d.b("Illegal offset: ", i10));
        }
        this._offset = i10;
    }

    public ShortField(int i10, short s10) {
        this(i10);
        set(s10);
    }

    public ShortField(int i10, short s10, byte[] bArr) {
        this(i10);
        set(s10, bArr);
    }

    public ShortField(int i10, byte[] bArr) {
        this(i10);
        readFromBytes(bArr);
    }

    public short get() {
        return this._value;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public void readFromBytes(byte[] bArr) {
        this._value = LittleEndian.getShort(bArr, this._offset);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public void readFromStream(InputStream inputStream) {
        this._value = LittleEndian.readShort(inputStream);
    }

    public void set(short s10) {
        this._value = s10;
    }

    public void set(short s10, byte[] bArr) {
        this._value = s10;
        writeToBytes(bArr);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public String toString() {
        return String.valueOf((int) this._value);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public void writeToBytes(byte[] bArr) {
        LittleEndian.putShort(bArr, this._offset, this._value);
    }
}
