package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.model.types.FSPAAbstractType;
import androidx.appcompat.widget.wps.fc.util.Internal;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class FSPA extends FSPAAbstractType {

    @Deprecated
    public static final int FSPA_SIZE = FSPAAbstractType.getSize();

    public FSPA() {
    }

    public FSPA(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[FSPA_SIZE];
        serialize(bArr, 0);
        return bArr;
    }
}
