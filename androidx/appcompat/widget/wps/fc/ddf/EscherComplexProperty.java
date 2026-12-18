package androidx.appcompat.widget.wps.fc.ddf;

import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class EscherComplexProperty extends EscherProperty {
    protected byte[] _complexData;

    public EscherComplexProperty(short s10, boolean z10, byte[] bArr) {
        super(s10, true, z10);
        this._complexData = bArr;
    }

    public EscherComplexProperty(short s10, byte[] bArr) {
        super(s10);
        this._complexData = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EscherComplexProperty) && Arrays.equals(this._complexData, ((EscherComplexProperty) obj)._complexData);
    }

    public byte[] getComplexData() {
        return this._complexData;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherProperty
    public int getPropertySize() {
        return this._complexData.length + 6;
    }

    public int hashCode() {
        return getId() * 11;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherProperty
    public int serializeComplexPart(byte[] bArr, int i10) {
        byte[] bArr2 = this._complexData;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        return this._complexData.length;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherProperty
    public int serializeSimplePart(byte[] bArr, int i10) {
        LittleEndian.putShort(bArr, i10, getId());
        LittleEndian.putInt(bArr, i10 + 2, this._complexData.length);
        return 6;
    }

    public String toString() {
        return "propNum: " + ((int) getPropertyNumber()) + ", propName: " + EscherProperties.getPropertyName(getPropertyNumber()) + ", complex: " + isComplex() + ", blipId: " + isBlipId() + ", data: " + System.getProperty("line.separator") + HexDump.toHex(this._complexData, 32);
    }
}
