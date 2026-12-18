package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherChildAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherTertiaryOptRecord;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import p1.b;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class HWPFShape {
    public static final byte POSH_ABS = 0;
    public static final byte POSH_CENTER = 2;
    public static final byte POSH_INSIDE = 4;
    public static final byte POSH_LEFT = 1;
    public static final byte POSH_OUTSIDE = 5;
    public static final byte POSH_RIGHT = 3;
    public static final byte POSRELH_CHAR = 3;
    public static final byte POSRELH_COLUMN = 2;
    public static final byte POSRELH_MARGIN = 0;
    public static final byte POSRELH_PAGE = 1;
    public static final byte POSRELV_LINE = 3;
    public static final byte POSRELV_MARGIN = 0;
    public static final byte POSRELV_PAGE = 1;
    public static final byte POSRELV_TEXT = 2;
    public static final byte POSV_ABS = 0;
    public static final byte POSV_BOTTOM = 3;
    public static final byte POSV_CENTER = 2;
    public static final byte POSV_INSIDE = 4;
    public static final byte POSV_OUTSIDE = 5;
    public static final byte POSV_TOP = 1;
    protected EscherContainerRecord escherContainer;
    protected HWPFShape parent;

    public HWPFShape(EscherContainerRecord escherContainerRecord, HWPFShape hWPFShape) {
        this.escherContainer = escherContainerRecord;
        this.parent = hWPFShape;
    }

    public void dispose() {
        this.parent = null;
        EscherContainerRecord escherContainerRecord = this.escherContainer;
        if (escherContainerRecord != null) {
            escherContainerRecord.dispose();
            this.escherContainer = null;
        }
    }

    public Float[] getAdjustmentValue() {
        return c.a(getSpContainer());
    }

    public Rectangle getAnchor(Rectangle rectangle, float f10, float f11) {
        EscherClientAnchorRecord escherClientAnchorRecord;
        int row1;
        int flag;
        EscherSpRecord escherSpRecord = (EscherSpRecord) this.escherContainer.getChildById(EscherSpRecord.RECORD_ID);
        Rectangle rectangle2 = null;
        if (escherSpRecord != null) {
            if ((escherSpRecord.getFlags() & 2) != 0) {
                EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(this.escherContainer, -4081);
                if (escherChildAnchorRecord == null) {
                    escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(this.escherContainer, -4080);
                    if (escherClientAnchorRecord != null) {
                        rectangle2 = new Rectangle();
                        float col1 = escherClientAnchorRecord.getCol1() * f10;
                        boolean z10 = a.f18666a;
                        rectangle2.x = (int) ((col1 * 96.0f) / 914400.0f);
                        rectangle2.f2535y = (int) (((escherClientAnchorRecord.getFlag() * f11) * 96.0f) / 914400.0f);
                        rectangle2.width = (int) ((((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * f10) * 96.0f) / 914400.0f);
                        row1 = escherClientAnchorRecord.getRow1();
                        flag = escherClientAnchorRecord.getFlag();
                        rectangle2.height = (int) ((((row1 - flag) * f11) * 96.0f) / 914400.0f);
                    }
                } else {
                    rectangle2 = new Rectangle();
                    float dx1 = escherChildAnchorRecord.getDx1() * f10;
                    boolean z11 = a.f18666a;
                    rectangle2.x = (int) ((dx1 * 96.0f) / 914400.0f);
                    rectangle2.f2535y = (int) (((escherChildAnchorRecord.getDy1() * f11) * 96.0f) / 914400.0f);
                    rectangle2.width = (int) ((((escherChildAnchorRecord.getDx2() - escherChildAnchorRecord.getDx1()) * f10) * 96.0f) / 914400.0f);
                    row1 = escherChildAnchorRecord.getDy2();
                    flag = escherChildAnchorRecord.getDy1();
                    rectangle2.height = (int) ((((row1 - flag) * f11) * 96.0f) / 914400.0f);
                }
            } else {
                escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(this.escherContainer, -4080);
                if (escherClientAnchorRecord != null) {
                    rectangle2 = new Rectangle();
                    float col2 = escherClientAnchorRecord.getCol1() * f10;
                    boolean z12 = a.f18666a;
                    rectangle2.x = (int) ((col2 * 96.0f) / 914400.0f);
                    rectangle2.f2535y = (int) (((escherClientAnchorRecord.getFlag() * f11) * 96.0f) / 914400.0f);
                    rectangle2.width = (int) ((((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * f10) * 96.0f) / 914400.0f);
                    row1 = escherClientAnchorRecord.getRow1();
                    flag = escherClientAnchorRecord.getFlag();
                    rectangle2.height = (int) ((((row1 - flag) * f11) * 96.0f) / 914400.0f);
                }
            }
        }
        if (rectangle != null && rectangle2 != null) {
            rectangle2.x -= rectangle.x;
            rectangle2.f2535y -= rectangle.f2535y;
        }
        return rectangle2;
    }

    public int getBackgroundPictureIdx() {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(getSpContainer(), -4085);
        int iL = c.l(this.escherContainer);
        if ((iL == 3 || iL == 2 || iL == 1) && (escherSimpleProperty = (EscherSimpleProperty) c.i(escherOptRecord, 390)) != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        return -1;
    }

    public int getEndArrowLength() {
        return c.c(getSpContainer());
    }

    public d1.a getEndArrowPath(Rectangle rectangle) {
        return c.d(getSpContainer(), rectangle);
    }

    public int getEndArrowType() {
        return c.e(getSpContainer());
    }

    public int getEndArrowWidth() {
        return c.f(getSpContainer());
    }

    public int getFillAngle() {
        return c.j(getSpContainer());
    }

    public int getFillFocus() {
        return c.k(getSpContainer());
    }

    public int getFillType() {
        return c.l(getSpContainer());
    }

    public Color getFillbackColor() {
        return c.m(getSpContainer(), null, 0);
    }

    public boolean getFlipHorizontal() {
        return c.n(getSpContainer());
    }

    public boolean getFlipVertical() {
        return c.o(getSpContainer());
    }

    public Color getForegroundColor() {
        return c.p(getSpContainer(), null, 0);
    }

    public Path[] getFreeformPath(Rectangle rectangle, PointF pointF, byte b10, PointF pointF2, byte b11) {
        return c.q(getSpContainer(), rectangle, pointF, b10, pointF2, b11);
    }

    public r1.c getLine(boolean z10) {
        if (!z10 && !hasLine()) {
            return null;
        }
        int iRound = (int) Math.round(getLineWidth() * ((double) a.f18670f));
        boolean z11 = getLineDashing() > 0;
        Color lineColor = getLineColor();
        if (lineColor == null) {
            return null;
        }
        b bVar = new b();
        bVar.d = lineColor.getRGB();
        r1.c cVar = new r1.c();
        cVar.f15682b = bVar;
        cVar.f15680a = iRound;
        cVar.f15683c = z11;
        return cVar;
    }

    public Color getLineColor() {
        return c.t(getSpContainer(), null, 0);
    }

    public int getLineDashing() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) c.i((EscherOptRecord) c.g(getSpContainer(), -4085), 462);
        if (escherSimpleProperty == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public double getLineWidth() {
        return c.u(getSpContainer());
    }

    public HWPFShape getParent() {
        return this.parent;
    }

    public int getPositionRelTo_H() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) c.i((EscherTertiaryOptRecord) c.g(getSpContainer(), -3806), 912);
        if (escherSimpleProperty != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        return 2;
    }

    public int getPositionRelTo_V() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) c.i((EscherTertiaryOptRecord) c.g(getSpContainer(), -3806), 914);
        if (escherSimpleProperty != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        return 2;
    }

    public int getPosition_H() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) c.i((EscherTertiaryOptRecord) c.g(getSpContainer(), -3806), 911);
        if (escherSimpleProperty != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        return 0;
    }

    public int getPosition_V() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) c.i((EscherTertiaryOptRecord) c.g(getSpContainer(), -3806), 913);
        if (escherSimpleProperty != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        return 0;
    }

    public int getRadialGradientPositionType() {
        return c.v(getSpContainer());
    }

    public int getRotation() {
        return (c.h(getSpContainer(), (short) 4, 0) >> 16) % 360;
    }

    public int[] getShaderColors() {
        return c.w(getSpContainer());
    }

    public float[] getShaderPositions() {
        return c.x(getSpContainer());
    }

    public int getShapeType() {
        EscherContainerRecord escherContainerRecord = this.escherContainer;
        float f10 = c.f2501a;
        EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord != null) {
            return escherSpRecord.getOptions() >> 4;
        }
        return -1;
    }

    public EscherContainerRecord getSpContainer() {
        return this.escherContainer;
    }

    public int getStartArrowLength() {
        return c.z(getSpContainer());
    }

    public d1.a getStartArrowPath(Rectangle rectangle) {
        return c.A(getSpContainer(), rectangle);
    }

    public int getStartArrowType() {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(getSpContainer(), -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) c.i(escherOptRecord, 464)) == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public int getStartArrowWidth() {
        return c.B(getSpContainer());
    }

    public boolean hasLine() {
        return c.H(getSpContainer());
    }

    public boolean isHidden() {
        return c.I(getSpContainer());
    }

    public boolean isShaderPreset() {
        return c.J(getSpContainer());
    }
}
