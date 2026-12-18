package androidx.appcompat.widget.wps.fc.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;

/* JADX INFO: loaded from: classes.dex */
public class ByteField implements FixedField {
    private static final byte _default_value = 0;
    private final int _offset;
    private byte _value;

    public ByteField(int i10) {
        this(i10, (byte) 0);
    }

    public ByteField(int i10, byte b10) {
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("offset cannot be negative");
        }
        this._offset = i10;
        set(b10);
    }

    public ByteField(int i10, byte b10, byte[] bArr) {
        this(i10, b10);
        writeToBytes(bArr);
    }

    public ByteField(int i10, byte[] bArr) {
        this(i10);
        readFromBytes(bArr);
    }

    public byte get() {
        return this._value;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public void readFromBytes(byte[] bArr) {
        this._value = bArr[this._offset];
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public void readFromStream(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        if (i10 < 0) {
            throw new BufferUnderflowException();
        }
        this._value = (byte) i10;
    }

    public void set(byte b10) {
        this._value = b10;
    }

    public void set(byte b10, byte[] bArr) {
        set(b10);
        writeToBytes(bArr);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public String toString() {
        return String.valueOf((int) this._value);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.FixedField
    public void writeToBytes(byte[] bArr) {
        bArr[this._offset] = this._value;
    }
}
