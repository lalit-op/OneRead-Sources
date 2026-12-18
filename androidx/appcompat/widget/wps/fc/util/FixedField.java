package androidx.appcompat.widget.wps.fc.util;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public interface FixedField {
    void readFromBytes(byte[] bArr);

    void readFromStream(InputStream inputStream);

    String toString();

    void writeToBytes(byte[] bArr);
}
