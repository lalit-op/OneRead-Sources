package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherBSERecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.SlideShow;
import androidx.appcompat.widget.wps.java.awt.Color;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Fill {
    protected Shape shape;

    public Fill(Shape shape) {
        this.shape = shape;
    }

    public void dispose() {
        this.shape = null;
    }

    public int getFillAngle() {
        return c.j(this.shape.getSpContainer());
    }

    public int getFillFocus() {
        return c.k(this.shape.getSpContainer());
    }

    public int getFillType() {
        return c.l(this.shape.getSpContainer());
    }

    public Color getFillbackColor() {
        return c.m(this.shape.getSpContainer(), this.shape.getSheet(), 2);
    }

    public Color getForegroundColor() {
        return c.p(this.shape.getSpContainer(), this.shape.getSheet(), 2);
    }

    public PictureData getPictureData() {
        EscherProperty escherPropertyI = c.i((EscherOptRecord) c.g(this.shape.getSpContainer(), -4085), 390);
        if (escherPropertyI != null && (escherPropertyI instanceof EscherSimpleProperty)) {
            EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) escherPropertyI;
            SlideShow slideShow = this.shape.getSheet().getSlideShow();
            PictureData[] pictureData = slideShow.getPictureData();
            EscherContainerRecord escherContainerRecord = (EscherContainerRecord) c.g(slideShow.getDocumentRecord().getPPDrawingGroup().getDggContainer(), -4095);
            if (escherContainerRecord != null) {
                List<EscherRecord> childRecords = escherContainerRecord.getChildRecords();
                int propertyValue = escherSimpleProperty.getPropertyValue() & Variant.VT_ILLEGAL;
                if (propertyValue != 0) {
                    EscherBSERecord escherBSERecord = (EscherBSERecord) childRecords.get(propertyValue - 1);
                    for (int i10 = 0; i10 < pictureData.length; i10++) {
                        if (pictureData[i10].getOffset() == escherBSERecord.getOffset()) {
                            return pictureData[i10];
                        }
                    }
                }
            }
        }
        return null;
    }

    public int getRadialGradientPositionType() {
        return c.v(this.shape.getSpContainer());
    }

    public int[] getShaderColors() {
        return c.w(this.shape.getSpContainer());
    }

    public float[] getShaderPositions() {
        return c.x(this.shape.getSpContainer());
    }

    public boolean isShaderPreset() {
        return c.J(this.shape.getSpContainer());
    }

    public void setBackgroundColor(Color color) {
        Shape.setEscherProperty((EscherOptRecord) c.g(this.shape.getSpContainer(), -4085), EscherProperties.FILL__FILLBACKCOLOR, color == null ? -1 : new Color(color.getBlue(), color.getGreen(), color.getRed(), 0).getRGB());
    }

    public void setFillType(int i10) {
        Shape.setEscherProperty((EscherOptRecord) c.g(this.shape.getSpContainer(), -4085), EscherProperties.FILL__FILLTYPE, i10);
    }

    public void setForegroundColor(Color color) {
        int i10;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(this.shape.getSpContainer(), -4085);
        if (color == null) {
            i10 = 1376256;
        } else {
            Shape.setEscherProperty(escherOptRecord, EscherProperties.FILL__FILLCOLOR, new Color(color.getBlue(), color.getGreen(), color.getRed(), 0).getRGB());
            i10 = 1376273;
        }
        Shape.setEscherProperty(escherOptRecord, EscherProperties.FILL__NOFILLHITTEST, i10);
    }

    public void setPictureData(int i10) {
        Shape.setEscherProperty((EscherOptRecord) c.g(this.shape.getSpContainer(), -4085), (short) 16774, i10);
    }
}
