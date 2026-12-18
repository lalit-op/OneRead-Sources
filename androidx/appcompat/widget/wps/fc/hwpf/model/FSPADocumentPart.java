package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.util.Internal;

/* JADX INFO: loaded from: classes.dex */
@Internal
public enum FSPADocumentPart {
    HEADER(41),
    MAIN(40);

    private final int fibFieldsField;

    FSPADocumentPart(int i10) {
        this.fibFieldsField = i10;
    }

    public int getFibFieldsField() {
        return this.fibFieldsField;
    }
}
