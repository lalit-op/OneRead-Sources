package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;

/* JADX INFO: loaded from: classes.dex */
public class TextBox extends TextShape {
    public TextBox() {
        this(null);
    }

    public TextBox(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    public TextBox(Shape shape) {
        super(shape);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.SimpleShape, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z10) {
        this._escherContainer = super.createSpContainer(z10);
        setShapeType(202);
        setEscherProperty(EscherProperties.FILL__FILLCOLOR, 134217732);
        setEscherProperty(EscherProperties.FILL__FILLBACKCOLOR, 134217728);
        setEscherProperty(EscherProperties.FILL__NOFILLHITTEST, 1048576);
        setEscherProperty(EscherProperties.LINESTYLE__COLOR, 134217729);
        setEscherProperty(EscherProperties.LINESTYLE__NOLINEDRAWDASH, 524288);
        setEscherProperty((short) 513, 134217730);
        this._txtrun = createTextRun();
        return this._escherContainer;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.TextShape
    public void setDefaultTextProperties(TextRun textRun) {
        setVerticalAlignment(0);
        setEscherProperty(EscherProperties.TEXT__SIZE_TEXT_TO_FIT_SHAPE, 131074);
    }
}
