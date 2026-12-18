package androidx.appcompat.widget.wps.fc.poifs.storage;

import androidx.appcompat.widget.wps.fc.util.IOUtils;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import com.google.ads.ADRequestList;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class RawDataBlock implements ListManagedBlock {
    private static POILogger log = POILogFactory.getLogger(RawDataBlock.class);
    private byte[] _data;
    private boolean _eof;
    private boolean _hasData;

    public RawDataBlock(InputStream inputStream) {
        this(inputStream, 512);
    }

    public RawDataBlock(InputStream inputStream, int i10) {
        byte[] bArr = new byte[i10];
        this._data = bArr;
        int fully = IOUtils.readFully(inputStream, bArr);
        this._hasData = fully > 0;
        if (fully == -1) {
            this._eof = true;
            return;
        }
        if (fully == i10) {
            this._eof = false;
            return;
        }
        this._eof = true;
        String strConcat = " byte".concat(fully == 1 ? "" : ADRequestList.SELF);
        log.log(POILogger.ERROR, "Unable to read entire block; " + fully + strConcat + " read before EOF; expected " + i10 + " bytes. Your document was either written by software that ignores the spec, or has been truncated!");
    }

    public boolean eof() {
        return this._eof;
    }

    public int getBigBlockSize() {
        return this._data.length;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.storage.ListManagedBlock
    public byte[] getData() throws IOException {
        if (hasData()) {
            return this._data;
        }
        throw new IOException("Cannot return empty data");
    }

    public boolean hasData() {
        return this._hasData;
    }

    public String toString() {
        return "RawDataBlock of size " + this._data.length;
    }
}
