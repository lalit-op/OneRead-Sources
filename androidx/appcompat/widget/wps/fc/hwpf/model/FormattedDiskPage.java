package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
@Internal
public abstract class FormattedDiskPage {
    protected int _crun;
    protected byte[] _fkp;
    protected int _offset;

    public FormattedDiskPage() {
    }

    public FormattedDiskPage(byte[] bArr, int i10) {
        this._crun = LittleEndian.getUnsignedByte(bArr, i10 + 511);
        this._fkp = bArr;
        this._offset = i10;
    }

    public int getEnd(int i10) {
        return LittleEndian.getInt(this._fkp, ((i10 + 1) * 4) + this._offset);
    }

    public abstract byte[] getGrpprl(int i10);

    public int getStart(int i10) {
        return LittleEndian.getInt(this._fkp, (i10 * 4) + this._offset);
    }

    public int size() {
        return this._crun;
    }
}
