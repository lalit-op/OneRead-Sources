package androidx.appcompat.widget.wps.fc.poifs.eventfilesystem;

import androidx.appcompat.widget.wps.fc.poifs.filesystem.DocumentInputStream;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSDocumentPath;

/* JADX INFO: loaded from: classes.dex */
public class POIFSReaderEvent {
    private String documentName;
    private POIFSDocumentPath path;
    private DocumentInputStream stream;

    public POIFSReaderEvent(DocumentInputStream documentInputStream, POIFSDocumentPath pOIFSDocumentPath, String str) {
        this.stream = documentInputStream;
        this.path = pOIFSDocumentPath;
        this.documentName = str;
    }

    public String getName() {
        return this.documentName;
    }

    public POIFSDocumentPath getPath() {
        return this.path;
    }

    public DocumentInputStream getStream() {
        return this.stream;
    }
}
