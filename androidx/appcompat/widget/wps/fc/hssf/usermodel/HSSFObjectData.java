package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.record.EmbeddedObjectRefSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.SubRecord;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryEntry;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.Entry;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFObjectData {
    private final ObjRecord _record;
    private final DirectoryEntry _root;

    public HSSFObjectData(ObjRecord objRecord, DirectoryEntry directoryEntry) {
        this._record = objRecord;
        this._root = directoryEntry;
    }

    public EmbeddedObjectRefSubRecord findObjectRecord() {
        for (SubRecord subRecord : this._record.getSubRecords()) {
            if (subRecord instanceof EmbeddedObjectRefSubRecord) {
                return (EmbeddedObjectRefSubRecord) subRecord;
            }
        }
        throw new IllegalStateException("Object data does not contain a reference to an embedded object OLE2 directory");
    }

    public DirectoryEntry getDirectory() throws IOException {
        String str = "MBD" + HexDump.toHex(findObjectRecord().getStreamId().intValue());
        Entry entry = this._root.getEntry(str);
        if (entry instanceof DirectoryEntry) {
            return (DirectoryEntry) entry;
        }
        throw new IOException(a.i("Stream ", str, " was not an OLE2 directory"));
    }

    public String getOLE2ClassName() {
        return findObjectRecord().getOLEClassName();
    }

    public byte[] getObjectData() {
        return findObjectRecord().getObjectData();
    }

    public boolean hasDirectoryEntry() {
        Integer streamId = findObjectRecord().getStreamId();
        return (streamId == null || streamId.intValue() == 0) ? false : true;
    }
}
