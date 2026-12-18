package androidx.appcompat.widget.wps.fc.poifs.property;

import androidx.appcompat.widget.wps.fc.poifs.storage.SmallDocumentBlock;

/* JADX INFO: loaded from: classes.dex */
public final class RootProperty extends DirectoryProperty {
    private static final String NAME = "Root Entry";

    public RootProperty() {
        super(NAME);
        setNodeColor((byte) 1);
        setPropertyType((byte) 5);
        setStartBlock(-2);
    }

    public RootProperty(int i10, byte[] bArr, int i11) {
        super(i10, bArr, i11);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public String getName() {
        return NAME;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public void setSize(int i10) {
        super.setSize(SmallDocumentBlock.calcSize(i10));
    }
}
