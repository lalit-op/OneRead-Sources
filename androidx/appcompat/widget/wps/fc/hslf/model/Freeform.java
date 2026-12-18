package androidx.appcompat.widget.wps.fc.hslf.model;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherArrayProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.b;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import androidx.appcompat.widget.wps.java.awt.geom.Point2D;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import androidx.appcompat.widget.wps.java.awt.geom.q;
import d1.a;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Freeform extends AutoShape {
    public static final byte[] SEGMENTINFO_MOVETO = {0, 64};
    public static final byte[] SEGMENTINFO_LINETO = {0, -84};
    public static final byte[] SEGMENTINFO_LINETO2 = {0, -80};
    public static final byte[] SEGMENTINFO_ESCAPE = {1, 0};
    public static final byte[] SEGMENTINFO_ESCAPE1 = {3, 0};
    public static final byte[] SEGMENTINFO_ESCAPE2 = {1, 32};
    public static final byte[] SEGMENTINFO_CUBICTO = {0, -83};
    public static final byte[] SEGMENTINFO_CUBICTO1 = {0, -81};
    public static final byte[] SEGMENTINFO_CUBICTO2 = {0, -77};
    public static final byte[] SEGMENTINFO_CLOSE = {1, 96};
    public static final byte[] SEGMENTINFO_END = {0, -128};

    public Freeform() {
        this(null);
    }

    public Freeform(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    public Freeform(Shape shape) {
        super((EscherContainerRecord) null, shape);
        this._escherContainer = createSpContainer(0, shape instanceof ShapeGroup);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.AutoShape, androidx.appcompat.widget.wps.fc.hslf.model.TextShape, androidx.appcompat.widget.wps.fc.hslf.model.SimpleShape, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public void dispose() {
        super.dispose();
    }

    public a getEndArrowPathAndTail(Rectangle rectangle) {
        return c.d(this._escherContainer, rectangle);
    }

    public Path[] getFreeformPath(Rectangle rectangle, PointF pointF, byte b10, PointF pointF2, byte b11) {
        return c.q(getSpContainer(), rectangle, pointF, b10, pointF2, b11);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.AutoShape, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public b getOutline() {
        GeneralPath path = getPath();
        Rectangle2D anchor2D = getAnchor2D();
        Rectangle2D bounds2D = path.getBounds2D();
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.translate(anchor2D.getX(), anchor2D.getY());
        affineTransform.scale(anchor2D.getWidth() / bounds2D.getWidth(), anchor2D.getHeight() / bounds2D.getHeight());
        return affineTransform.createTransformedShape(path);
    }

    public GeneralPath getPath() {
        int i10;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(this._escherContainer, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) c.i(escherOptRecord, 16709);
        if (escherArrayProperty == null) {
            escherArrayProperty = (EscherArrayProperty) c.i(escherOptRecord, 325);
        }
        EscherArrayProperty escherArrayProperty2 = (EscherArrayProperty) c.i(escherOptRecord, 16710);
        if (escherArrayProperty2 == null) {
            escherArrayProperty2 = (EscherArrayProperty) c.i(escherOptRecord, 326);
        }
        if (escherArrayProperty == null || escherArrayProperty2 == null) {
            return null;
        }
        GeneralPath generalPath = new GeneralPath();
        int numberOfElementsInArray = escherArrayProperty.getNumberOfElementsInArray();
        int numberOfElementsInArray2 = escherArrayProperty2.getNumberOfElementsInArray();
        int i11 = 0;
        int i12 = 0;
        while (i11 < numberOfElementsInArray2 && i12 < numberOfElementsInArray) {
            byte[] element = escherArrayProperty2.getElement(i11);
            if (Arrays.equals(element, c.f2502b)) {
                i10 = i12 + 1;
                byte[] element2 = escherArrayProperty.getElement(i12);
                short s10 = LittleEndian.getShort(element2, 0);
                short s11 = LittleEndian.getShort(element2, 2);
                boolean z10 = x1.a.f18666a;
                generalPath.moveTo((s10 * 72.0f) / 576.0f, (s11 * 72.0f) / 576.0f);
            } else {
                if (Arrays.equals(element, c.f2507h) || Arrays.equals(element, c.f2509j)) {
                    int i13 = i11 + 1;
                    int i14 = i12 + 1;
                    byte[] element3 = escherArrayProperty.getElement(i12);
                    short s12 = LittleEndian.getShort(element3, 0);
                    short s13 = LittleEndian.getShort(element3, 2);
                    int i15 = i14 + 1;
                    byte[] element4 = escherArrayProperty.getElement(i14);
                    short s14 = LittleEndian.getShort(element4, 0);
                    short s15 = LittleEndian.getShort(element4, 2);
                    int i16 = i15 + 1;
                    byte[] element5 = escherArrayProperty.getElement(i15);
                    short s16 = LittleEndian.getShort(element5, 0);
                    short s17 = LittleEndian.getShort(element5, 2);
                    boolean z11 = x1.a.f18666a;
                    generalPath.curveTo((s12 * 72.0f) / 576.0f, (s13 * 72.0f) / 576.0f, (s14 * 72.0f) / 576.0f, (s15 * 72.0f) / 576.0f, (s16 * 72.0f) / 576.0f, (s17 * 72.0f) / 576.0f);
                    i11 = i13;
                    i12 = i16;
                } else if (Arrays.equals(element, c.f2503c)) {
                    i11++;
                    byte[] element6 = escherArrayProperty2.getElement(i11);
                    if (Arrays.equals(element6, c.f2504e)) {
                        i10 = i12 + 1;
                        if (i10 < numberOfElementsInArray) {
                            byte[] element7 = escherArrayProperty.getElement(i12);
                            short s18 = LittleEndian.getShort(element7, 0);
                            short s19 = LittleEndian.getShort(element7, 2);
                            boolean z12 = x1.a.f18666a;
                            generalPath.lineTo((s18 * 72.0f) / 576.0f, (s19 * 72.0f) / 576.0f);
                        }
                    } else if (Arrays.equals(element6, c.f2510k)) {
                        generalPath.closePath();
                    }
                }
                i11++;
            }
            i12 = i10;
            i11++;
        }
        return generalPath;
    }

    public a getStartArrowPathAndTail(Rectangle rectangle) {
        return c.A(this._escherContainer, rectangle);
    }

    public void setPath(GeneralPath generalPath) {
        Rectangle2D bounds2D = generalPath.getBounds2D();
        q pathIterator = generalPath.getPathIterator(new AffineTransform());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        boolean z10 = false;
        while (!pathIterator.isDone()) {
            double[] dArr = new double[6];
            int iA = pathIterator.a(dArr);
            if (iA == 0) {
                arrayList2.add(new Point2D.Double(dArr[0], dArr[1]));
                arrayList.add(c.f2502b);
            } else if (iA == 1) {
                arrayList2.add(new Point2D.Double(dArr[0], dArr[1]));
                arrayList.add(c.f2503c);
                arrayList.add(c.f2504e);
            } else if (iA != 3) {
                if (iA == 4) {
                    arrayList2.add((Point2D.Double) arrayList2.get(i10));
                    byte[] bArr = c.f2503c;
                    arrayList.add(bArr);
                    arrayList.add(c.f2504e);
                    arrayList.add(bArr);
                    arrayList.add(c.f2510k);
                    z10 = true;
                }
                pathIterator.next();
                i10 = 0;
            } else {
                arrayList2.add(new Point2D.Double(dArr[i10], dArr[1]));
                arrayList2.add(new Point2D.Double(dArr[2], dArr[3]));
                arrayList2.add(new Point2D.Double(dArr[4], dArr[5]));
                arrayList.add(c.f2507h);
                arrayList.add(c.f2506g);
            }
            z10 = z10;
            pathIterator.next();
            i10 = 0;
        }
        if (!z10) {
            arrayList.add(c.f2503c);
        }
        arrayList.add(new byte[]{0, -128});
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(this._escherContainer, -4085);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__SHAPEPATH, 4));
        EscherArrayProperty escherArrayProperty = new EscherArrayProperty((short) 16709, false, null);
        escherArrayProperty.setNumberOfElementsInArray(arrayList2.size());
        escherArrayProperty.setNumberOfElementsInMemory(arrayList2.size());
        escherArrayProperty.setSizeOfElements(65520);
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            Point2D.Double r10 = (Point2D.Double) arrayList2.get(i11);
            byte[] bArr2 = new byte[4];
            double x = (r10.getX() - bounds2D.getX()) * 576.0d;
            boolean z11 = x1.a.f18666a;
            double d = 72.0f;
            LittleEndian.putShort(bArr2, 0, (short) (x / d));
            LittleEndian.putShort(bArr2, 2, (short) (((r10.getY() - bounds2D.getY()) * 576.0d) / d));
            escherArrayProperty.setElement(i11, bArr2);
        }
        escherOptRecord.addEscherProperty(escherArrayProperty);
        EscherArrayProperty escherArrayProperty2 = new EscherArrayProperty((short) 16710, false, null);
        escherArrayProperty2.setNumberOfElementsInArray(arrayList.size());
        escherArrayProperty2.setNumberOfElementsInMemory(arrayList.size());
        escherArrayProperty2.setSizeOfElements(2);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            escherArrayProperty2.setElement(i12, (byte[]) arrayList.get(i12));
        }
        escherOptRecord.addEscherProperty(escherArrayProperty2);
        double width = bounds2D.getWidth() * 576.0d;
        boolean z12 = x1.a.f18666a;
        double d10 = 72.0f;
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__RIGHT, (int) (width / d10)));
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GEOMETRY__BOTTOM, (int) ((bounds2D.getHeight() * 576.0d) / d10)));
        escherOptRecord.sortProperties();
        setAnchor(bounds2D);
    }
}
