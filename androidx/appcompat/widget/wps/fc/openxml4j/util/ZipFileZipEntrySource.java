package androidx.appcompat.widget.wps.fc.openxml4j.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class ZipFileZipEntrySource implements ZipEntrySource {
    private ZipFile zipArchive;

    public ZipFileZipEntrySource(ZipFile zipFile) {
        this.zipArchive = zipFile;
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.util.ZipEntrySource
    public void close() throws IOException {
        this.zipArchive.close();
        this.zipArchive = null;
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.util.ZipEntrySource
    public Enumeration<? extends ZipEntry> getEntries() {
        return this.zipArchive.entries();
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.util.ZipEntrySource
    public InputStream getInputStream(ZipEntry zipEntry) {
        return this.zipArchive.getInputStream(zipEntry);
    }
}
