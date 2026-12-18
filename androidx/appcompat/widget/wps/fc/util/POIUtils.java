package androidx.appcompat.widget.wps.fc.util;

import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryEntry;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DocumentEntry;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DocumentInputStream;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.Entry;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Internal
public class POIUtils {
    @Internal
    public static void copyNodeRecursively(Entry entry, DirectoryEntry directoryEntry) {
        if (entry.isDirectoryEntry()) {
            DirectoryEntry directoryEntryCreateDirectory = directoryEntry.createDirectory(entry.getName());
            Iterator<Entry> entries = ((DirectoryEntry) entry).getEntries();
            while (entries.hasNext()) {
                copyNodeRecursively(entries.next(), directoryEntryCreateDirectory);
            }
            return;
        }
        DocumentEntry documentEntry = (DocumentEntry) entry;
        DocumentInputStream documentInputStream = new DocumentInputStream(documentEntry);
        directoryEntry.createDocument(documentEntry.getName(), documentInputStream);
        documentInputStream.close();
    }

    public static void copyNodes(DirectoryEntry directoryEntry, DirectoryEntry directoryEntry2, List<String> list) {
        Iterator<Entry> entries = directoryEntry.getEntries();
        while (entries.hasNext()) {
            Entry next = entries.next();
            if (!list.contains(next.getName())) {
                copyNodeRecursively(next, directoryEntry2);
            }
        }
    }

    public static void copyNodes(POIFSFileSystem pOIFSFileSystem, POIFSFileSystem pOIFSFileSystem2, List<String> list) {
        copyNodes(pOIFSFileSystem.getRoot(), pOIFSFileSystem2.getRoot(), list);
    }
}
