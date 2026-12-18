package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.util.Internal;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class UPX {
    private byte[] _upx;

    public UPX(byte[] bArr) {
        this._upx = bArr;
    }

    public boolean equals(Object obj) {
        return Arrays.equals(this._upx, ((UPX) obj)._upx);
    }

    public byte[] getUPX() {
        return this._upx;
    }

    public int size() {
        return this._upx.length;
    }
}
