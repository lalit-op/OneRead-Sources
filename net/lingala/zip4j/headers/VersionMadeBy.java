package net.lingala.zip4j.headers;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;

/* JADX INFO: loaded from: classes2.dex */
public enum VersionMadeBy {
    SPECIFICATION_VERSION(Field.MACROBUTTON),
    WINDOWS((byte) 0),
    UNIX((byte) 3);

    private final byte code;

    VersionMadeBy(byte b10) {
        this.code = b10;
    }

    public byte getCode() {
        return this.code;
    }
}
