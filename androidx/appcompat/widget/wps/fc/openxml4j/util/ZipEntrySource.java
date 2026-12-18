package androidx.appcompat.widget.wps.fc.openxml4j.util;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;

/* JADX INFO: loaded from: classes.dex */
public interface ZipEntrySource {
    void close();

    Enumeration<? extends ZipEntry> getEntries();

    InputStream getInputStream(ZipEntry zipEntry);
}
