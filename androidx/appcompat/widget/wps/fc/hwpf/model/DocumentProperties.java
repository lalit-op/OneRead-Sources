package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.model.types.DOPAbstractType;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class DocumentProperties extends DOPAbstractType {
    private byte[] _preserved;

    public DocumentProperties(byte[] bArr, int i10) {
        this(bArr, i10, DOPAbstractType.getSize());
    }

    public DocumentProperties(byte[] bArr, int i10, int i11) {
        super.fillFields(bArr, i10);
        int size = DOPAbstractType.getSize();
        if (i11 != size) {
            this._preserved = LittleEndian.getByteArray(bArr, i10 + size, i11 - size);
        } else {
            this._preserved = new byte[0];
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.types.DOPAbstractType
    public void serialize(byte[] bArr, int i10) {
        super.serialize(bArr, i10);
    }
}
