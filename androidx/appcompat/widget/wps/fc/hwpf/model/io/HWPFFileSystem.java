package androidx.appcompat.widget.wps.fc.hwpf.model.io;

import androidx.appcompat.widget.wps.fc.util.Internal;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class HWPFFileSystem {
    Map<String, HWPFOutputStream> _streams;

    public HWPFFileSystem() {
        HashMap map = new HashMap();
        this._streams = map;
        map.put("WordDocument", new HWPFOutputStream());
        this._streams.put("1Table", new HWPFOutputStream());
        this._streams.put("Data", new HWPFOutputStream());
    }

    public HWPFOutputStream getStream(String str) {
        return this._streams.get(str);
    }
}
