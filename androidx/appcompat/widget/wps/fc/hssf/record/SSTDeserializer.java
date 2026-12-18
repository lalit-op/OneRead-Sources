package androidx.appcompat.widget.wps.fc.hssf.record;

import androidx.appcompat.widget.wps.fc.util.IntMapper;

/* JADX INFO: loaded from: classes.dex */
class SSTDeserializer {
    private IntMapper<androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString> strings;

    public SSTDeserializer(IntMapper<androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString> intMapper) {
        this.strings = intMapper;
    }

    public static void addToStringTable(IntMapper<androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString> intMapper, androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString unicodeString) {
        intMapper.add(unicodeString);
    }

    public void manufactureStrings(int i10, RecordInputStream recordInputStream) {
        androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString unicodeString;
        for (int i11 = 0; i11 < i10; i11++) {
            if (recordInputStream.available() != 0 || recordInputStream.hasNextRecord()) {
                unicodeString = new androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString(recordInputStream);
            } else {
                System.err.println("Ran out of data before creating all the strings! String at index " + i11 + "");
                unicodeString = new androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString("");
            }
            addToStringTable(this.strings, unicodeString);
        }
    }
}
