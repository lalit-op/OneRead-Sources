package androidx.appcompat.widget.wps.fc.ddf;

/* JADX INFO: loaded from: classes.dex */
public abstract class EscherProperty {
    private short _id;

    public EscherProperty(short s10) {
        this._id = s10;
    }

    public EscherProperty(short s10, boolean z10, boolean z11) {
        this._id = (short) (s10 + (z10 ? Short.MIN_VALUE : (short) 0) + (z11 ? 16384 : 0));
    }

    public short getId() {
        return this._id;
    }

    public String getName() {
        return EscherProperties.getPropertyName(getPropertyNumber());
    }

    public short getPropertyNumber() {
        return (short) (this._id & 16383);
    }

    public int getPropertySize() {
        return 6;
    }

    public boolean isBlipId() {
        return (this._id & 16384) != 0;
    }

    public boolean isComplex() {
        return (this._id & Short.MIN_VALUE) != 0;
    }

    public abstract int serializeComplexPart(byte[] bArr, int i10);

    public abstract int serializeSimplePart(byte[] bArr, int i10);
}
