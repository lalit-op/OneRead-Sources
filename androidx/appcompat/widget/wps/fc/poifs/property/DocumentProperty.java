package androidx.appcompat.widget.wps.fc.poifs.property;

import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSDocument;

/* JADX INFO: loaded from: classes.dex */
public class DocumentProperty extends Property {
    private POIFSDocument _document;

    public DocumentProperty(int i10, byte[] bArr, int i11) {
        super(i10, bArr, i11);
        this._document = null;
    }

    public DocumentProperty(String str, int i10) {
        this._document = null;
        setName(str);
        setSize(i10);
        setNodeColor((byte) 1);
        setPropertyType((byte) 2);
    }

    public POIFSDocument getDocument() {
        return this._document;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public boolean isDirectory() {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public void preWrite() {
    }

    public void setDocument(POIFSDocument pOIFSDocument) {
        this._document = pOIFSDocument;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public boolean shouldUseSmallBlocks() {
        return super.shouldUseSmallBlocks();
    }
}
