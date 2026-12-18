package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;

/* JADX INFO: loaded from: classes.dex */
public final class Placeholder extends TextBox {
    public Placeholder() {
    }

    public Placeholder(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    public Placeholder(Shape shape) {
        super(shape);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.TextBox, androidx.appcompat.widget.wps.fc.hslf.model.SimpleShape, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z10) {
        EscherContainerRecord escherContainerRecordCreateSpContainer = super.createSpContainer(z10);
        this._escherContainer = escherContainerRecordCreateSpContainer;
        return escherContainerRecordCreateSpContainer;
    }
}
