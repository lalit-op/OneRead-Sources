package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.model.io.HWPFOutputStream;
import androidx.appcompat.widget.wps.fc.util.Internal;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class SavedByTable {
    private SavedByEntry[] entries;

    public SavedByTable(byte[] bArr, int i10, int i11) {
        String[] strArr = SttbfUtils.read(bArr, i10);
        int length = strArr.length / 2;
        this.entries = new SavedByEntry[length];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = i12 * 2;
            this.entries[i12] = new SavedByEntry(strArr[i13], strArr[i13 + 1]);
        }
    }

    public List<SavedByEntry> getEntries() {
        return Collections.unmodifiableList(Arrays.asList(this.entries));
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        SavedByEntry[] savedByEntryArr = this.entries;
        String[] strArr = new String[savedByEntryArr.length * 2];
        int i10 = 0;
        for (SavedByEntry savedByEntry : savedByEntryArr) {
            int i11 = i10 + 1;
            strArr[i10] = savedByEntry.getUserName();
            i10 = i11 + 1;
            strArr[i11] = savedByEntry.getSaveLocation();
        }
        SttbfUtils.write(hWPFOutputStream, strArr);
    }
}
