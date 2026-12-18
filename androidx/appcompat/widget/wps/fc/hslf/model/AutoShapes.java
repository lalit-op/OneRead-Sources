package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.java.awt.b;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.Arc2D;
import androidx.appcompat.widget.wps.java.awt.geom.Ellipse2D;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import androidx.appcompat.widget.wps.java.awt.geom.Line2D;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D;

/* JADX INFO: loaded from: classes.dex */
public final class AutoShapes {
    protected static ShapeOutline[] shapes;

    static {
        ShapeOutline[] shapeOutlineArr = new ShapeOutline[FunctionEval.FunctionID.EXTERNAL_FUNC];
        shapes = shapeOutlineArr;
        shapeOutlineArr[1] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.1
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                return new Rectangle2D.Float(0.0f, 0.0f, 21600.0f, 21600.0f);
            }
        };
        shapes[2] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.2
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                float fH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                return new RoundRectangle2D.Float(0.0f, 0.0f, 21600.0f, 21600.0f, fH, fH);
            }
        };
        shapes[3] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.3
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                return new Ellipse2D.Float(0.0f, 0.0f, 21600.0f, 21600.0f);
            }
        };
        shapes[4] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.4
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(10800.0f, 0.0f);
                generalPath.lineTo(21600.0f, 10800.0f);
                generalPath.lineTo(10800.0f, 21600.0f);
                generalPath.lineTo(0.0f, 10800.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[203] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.5
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 10800);
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(iH, 0.0f);
                generalPath.lineTo(0.0f, 21600.0f);
                generalPath.lineTo(21600.0f, 21600.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[204] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.6
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(0.0f, 0.0f);
                generalPath.lineTo(21600.0f, 21600.0f);
                generalPath.lineTo(0.0f, 21600.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[7] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.7
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(iH, 0.0f);
                generalPath.lineTo(21600.0f, 0.0f);
                generalPath.lineTo(21600 - iH, 21600.0f);
                generalPath.lineTo(0.0f, 21600.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[8] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.8
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(0.0f, 0.0f);
                generalPath.lineTo(iH, 21600.0f);
                generalPath.lineTo(21600 - iH, 21600.0f);
                generalPath.lineTo(21600.0f, 0.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[9] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.9
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(f10, 0.0f);
                float f11 = 21600 - iH;
                generalPath.lineTo(f11, 0.0f);
                generalPath.lineTo(21600.0f, 10800.0f);
                generalPath.lineTo(f11, 21600.0f);
                generalPath.lineTo(f10, 21600.0f);
                generalPath.lineTo(0.0f, 10800.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[10] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.10
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 6326);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(f10, 0.0f);
                float f11 = 21600 - iH;
                generalPath.lineTo(f11, 0.0f);
                generalPath.lineTo(21600.0f, f10);
                generalPath.lineTo(21600.0f, f11);
                generalPath.lineTo(f11, 21600.0f);
                generalPath.lineTo(f10, 21600.0f);
                generalPath.lineTo(0.0f, f11);
                generalPath.lineTo(0.0f, f10);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[11] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.11
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(f10, 0.0f);
                float f11 = 21600 - iH;
                generalPath.lineTo(f11, 0.0f);
                generalPath.lineTo(f11, f10);
                generalPath.lineTo(21600.0f, f10);
                generalPath.lineTo(21600.0f, f11);
                generalPath.lineTo(f11, f11);
                generalPath.lineTo(f11, 21600.0f);
                generalPath.lineTo(f10, 21600.0f);
                generalPath.lineTo(f10, f11);
                generalPath.lineTo(0.0f, f11);
                generalPath.lineTo(0.0f, f10);
                generalPath.lineTo(f10, f10);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[56] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.12
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(10800.0f, 0.0f);
                generalPath.lineTo(21600.0f, 8259.0f);
                generalPath.lineTo(17400.0f, 21600.0f);
                generalPath.lineTo(4200.0f, 21600.0f);
                generalPath.lineTo(0.0f, 8259.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[67] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.13
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 16200);
                int iH2 = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUST2VALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(0.0f, f10);
                float f11 = iH2;
                generalPath.lineTo(f11, f10);
                generalPath.lineTo(f11, 0.0f);
                float f12 = 21600 - iH2;
                generalPath.lineTo(f12, 0.0f);
                generalPath.lineTo(f12, f10);
                generalPath.lineTo(21600.0f, f10);
                generalPath.lineTo(10800.0f, 21600.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[68] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.14
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                int iH2 = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUST2VALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(0.0f, f10);
                float f11 = iH2;
                generalPath.lineTo(f11, f10);
                generalPath.lineTo(f11, 21600.0f);
                float f12 = 21600 - iH2;
                generalPath.lineTo(f12, 21600.0f);
                generalPath.lineTo(f12, f10);
                generalPath.lineTo(21600.0f, f10);
                generalPath.lineTo(10800.0f, 0.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[205] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.15
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 16200);
                int iH2 = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUST2VALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(f10, 0.0f);
                float f11 = iH2;
                generalPath.lineTo(f10, f11);
                generalPath.lineTo(0.0f, f11);
                float f12 = 21600 - iH2;
                generalPath.lineTo(0.0f, f12);
                generalPath.lineTo(f10, f12);
                generalPath.lineTo(f10, 21600.0f);
                generalPath.lineTo(21600.0f, 10800.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[66] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.16
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                int iH2 = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUST2VALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.moveTo(f10, 0.0f);
                float f11 = iH2;
                generalPath.lineTo(f10, f11);
                generalPath.lineTo(21600.0f, f11);
                float f12 = 21600 - iH2;
                generalPath.lineTo(21600.0f, f12);
                generalPath.lineTo(f10, f12);
                generalPath.lineTo(f10, 21600.0f);
                generalPath.lineTo(0.0f, 10800.0f);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[22] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.17
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 5400);
                GeneralPath generalPath = new GeneralPath();
                float f10 = iH;
                generalPath.append((b) new Arc2D.Float(0.0f, 0.0f, 21600.0f, f10, 0.0f, 180.0f, 0), false);
                int i10 = iH / 2;
                float f11 = i10;
                generalPath.moveTo(0.0f, f11);
                float f12 = 21600 - i10;
                generalPath.lineTo(0.0f, f12);
                generalPath.closePath();
                generalPath.append((b) new Arc2D.Float(0.0f, 21600 - iH, 21600.0f, f10, 180.0f, 180.0f, 0), false);
                generalPath.moveTo(21600.0f, f12);
                generalPath.lineTo(21600.0f, f11);
                generalPath.append((b) new Arc2D.Float(0.0f, 0.0f, 21600.0f, f10, 180.0f, 180.0f, 0), false);
                generalPath.moveTo(0.0f, f11);
                generalPath.closePath();
                return generalPath;
            }
        };
        shapes[87] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.18
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 1800);
                int iH2 = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUST2VALUE, 10800);
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(21600.0f, 0.0f);
                int i10 = iH * 2;
                float f10 = i10;
                generalPath.append((b) new Arc2D.Float(10800.0f, 0.0f, 21600.0f, f10, 90.0f, 90.0f, 0), false);
                generalPath.moveTo(10800.0f, iH);
                generalPath.lineTo(10800.0f, iH2 - iH);
                generalPath.append((b) new Arc2D.Float(-10800.0f, iH2 - i10, 21600.0f, f10, 270.0f, 90.0f, 0), false);
                float f11 = iH2;
                generalPath.moveTo(0.0f, f11);
                generalPath.append((b) new Arc2D.Float(-10800.0f, f11, 21600.0f, f10, 0.0f, 90.0f, 0), false);
                generalPath.moveTo(10800.0f, iH2 + iH);
                generalPath.lineTo(10800.0f, 21600 - iH);
                generalPath.append((b) new Arc2D.Float(10800.0f, 21600 - i10, 21600.0f, f10, 180.0f, 90.0f, 0), false);
                return generalPath;
            }
        };
        shapes[88] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.19
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                int iH = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUSTVALUE, 1800);
                int iH2 = c.h(shape.getSpContainer(), EscherProperties.GEOMETRY__ADJUST2VALUE, 10800);
                GeneralPath generalPath = new GeneralPath();
                generalPath.moveTo(0.0f, 0.0f);
                int i10 = iH * 2;
                float f10 = i10;
                generalPath.append((b) new Arc2D.Float(-10800.0f, 0.0f, 21600.0f, f10, 0.0f, 90.0f, 0), false);
                generalPath.moveTo(10800.0f, iH);
                generalPath.lineTo(10800.0f, iH2 - iH);
                generalPath.append((b) new Arc2D.Float(10800.0f, iH2 - i10, 21600.0f, f10, 180.0f, 90.0f, 0), false);
                float f11 = iH2;
                generalPath.moveTo(21600.0f, f11);
                generalPath.append((b) new Arc2D.Float(10800.0f, f11, 21600.0f, f10, 90.0f, 90.0f, 0), false);
                generalPath.moveTo(10800.0f, iH2 + iH);
                generalPath.lineTo(10800.0f, 21600 - iH);
                generalPath.append((b) new Arc2D.Float(-10800.0f, 21600 - i10, 21600.0f, f10, 270.0f, 90.0f, 0), false);
                return generalPath;
            }
        };
        shapes[32] = new ShapeOutline() { // from class: androidx.appcompat.widget.wps.fc.hslf.model.AutoShapes.20
            @Override // androidx.appcompat.widget.wps.fc.hslf.model.ShapeOutline
            public b getOutline(Shape shape) {
                return new Line2D.Float(0.0f, 0.0f, 21600.0f, 21600.0f);
            }
        };
    }

    public static ShapeOutline getShapeOutline(int i10) {
        return shapes[i10];
    }

    public static b transform(b bVar, Rectangle2D rectangle2D) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.translate(rectangle2D.getX(), rectangle2D.getY());
        affineTransform.scale(rectangle2D.getWidth() * 4.6296296204673126E-5d, rectangle2D.getHeight() * 4.6296296204673126E-5d);
        return affineTransform.createTransformedShape(bVar);
    }
}
