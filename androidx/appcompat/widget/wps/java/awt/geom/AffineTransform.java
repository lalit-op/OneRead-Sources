package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class AffineTransform implements Cloneable, Serializable {
    static final int APPLY_IDENTITY = 0;
    static final int APPLY_SCALE = 2;
    static final int APPLY_SHEAR = 4;
    static final int APPLY_TRANSLATE = 1;
    public static final int TYPE_FLIP = 64;
    public static final int TYPE_GENERAL_ROTATION = 16;
    public static final int TYPE_GENERAL_SCALE = 4;
    public static final int TYPE_GENERAL_TRANSFORM = 32;
    public static final int TYPE_IDENTITY = 0;
    public static final int TYPE_MASK_ROTATION = 24;
    public static final int TYPE_MASK_SCALE = 6;
    public static final int TYPE_QUADRANT_ROTATION = 8;
    public static final int TYPE_TRANSLATION = 1;
    public static final int TYPE_UNIFORM_SCALE = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2539b = {4, 5, 4, 5, 2, 3, 6, 7};
    private static final long serialVersionUID = 1330973210523860834L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int f2540a;
    double m00;
    double m01;
    double m02;
    double m10;
    double m11;
    double m12;
    transient int state;

    public AffineTransform() {
        this.m11 = 1.0d;
        this.m00 = 1.0d;
    }

    public AffineTransform(double d, double d10, double d11, double d12, double d13, double d14) {
        this.m00 = d;
        this.m10 = d10;
        this.m01 = d11;
        this.m11 = d12;
        this.m02 = d13;
        this.m12 = d14;
        updateState();
    }

    public AffineTransform(double d, double d10, double d11, double d12, double d13, double d14, int i10) {
        this.m00 = d;
        this.m10 = d10;
        this.m01 = d11;
        this.m11 = d12;
        this.m02 = d13;
        this.m12 = d14;
        this.state = i10;
        this.f2540a = -1;
    }

    public AffineTransform(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.m00 = f10;
        this.m10 = f11;
        this.m01 = f12;
        this.m11 = f13;
        this.m02 = f14;
        this.m12 = f15;
        updateState();
    }

    public AffineTransform(AffineTransform affineTransform) {
        this.m00 = affineTransform.m00;
        this.m10 = affineTransform.m10;
        this.m01 = affineTransform.m01;
        this.m11 = affineTransform.m11;
        this.m02 = affineTransform.m02;
        this.m12 = affineTransform.m12;
        this.state = affineTransform.state;
        this.f2540a = affineTransform.f2540a;
    }

    public AffineTransform(double[] dArr) {
        this.m00 = dArr[0];
        this.m10 = dArr[1];
        this.m01 = dArr[2];
        this.m11 = dArr[3];
        if (dArr.length > 5) {
            this.m02 = dArr[4];
            this.m12 = dArr[5];
        }
        updateState();
    }

    public AffineTransform(float[] fArr) {
        this.m00 = fArr[0];
        this.m10 = fArr[1];
        this.m01 = fArr[2];
        this.m11 = fArr[3];
        if (fArr.length > 5) {
            this.m02 = fArr[4];
            this.m12 = fArr[5];
        }
        updateState();
    }

    public static double a(double d) {
        return Math.rint(d * 1.0E15d) / 1.0E15d;
    }

    public static void e() {
        throw new InternalError("missing case in transform state switch");
    }

    public static AffineTransform getQuadrantRotateInstance(int i10) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToQuadrantRotation(i10);
        return affineTransform;
    }

    public static AffineTransform getQuadrantRotateInstance(int i10, double d, double d10) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToQuadrantRotation(i10, d, d10);
        return affineTransform;
    }

    public static AffineTransform getRotateInstance(double d) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d);
        return affineTransform;
    }

    public static AffineTransform getRotateInstance(double d, double d10) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d, d10);
        return affineTransform;
    }

    public static AffineTransform getRotateInstance(double d, double d10, double d11) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d, d10, d11);
        return affineTransform;
    }

    public static AffineTransform getRotateInstance(double d, double d10, double d11, double d12) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d, d10, d11, d12);
        return affineTransform;
    }

    public static AffineTransform getScaleInstance(double d, double d10) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToScale(d, d10);
        return affineTransform;
    }

    public static AffineTransform getShearInstance(double d, double d10) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToShear(d, d10);
        return affineTransform;
    }

    public static AffineTransform getTranslateInstance(double d, double d10) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToTranslation(d, d10);
        return affineTransform;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        updateState();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public final void b() {
        double d = -this.m00;
        this.m00 = d;
        double d10 = -this.m11;
        this.m11 = d10;
        int i10 = this.state;
        if ((i10 & 4) != 0) {
            this.m01 = -this.m01;
            this.m10 = -this.m10;
        } else {
            this.state = (d == 1.0d && d10 == 1.0d) ? i10 & (-3) : i10 | 2;
        }
        this.f2540a = -1;
    }

    public final void c() {
        double d = this.m00;
        double d10 = -this.m01;
        this.m00 = d10;
        this.m01 = d;
        double d11 = this.m10;
        this.m10 = -this.m11;
        this.m11 = d11;
        int i10 = f2539b[this.state];
        if ((i10 & 6) == 2 && d10 == 1.0d && d11 == 1.0d) {
            i10 -= 2;
        }
        this.state = i10;
        this.f2540a = -1;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public void concatenate(AffineTransform affineTransform) {
        int i10 = this.state;
        int i11 = affineTransform.state;
        int i12 = (i11 << 3) | i10;
        if (i12 != 48) {
            if (i12 != 56) {
                switch (i12) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return;
                    case 8:
                        break;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        translate(affineTransform.m02, affineTransform.m12);
                        return;
                    case 16:
                        break;
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        scale(affineTransform.m00, affineTransform.m11);
                        return;
                    case 24:
                        break;
                    default:
                        switch (i12) {
                            case 32:
                                break;
                            case 33:
                                this.m00 = 0.0d;
                                this.m01 = affineTransform.m01;
                                this.m10 = affineTransform.m10;
                                this.m11 = 0.0d;
                                this.state = 5;
                                this.f2540a = -1;
                                return;
                            case 34:
                            case 35:
                                this.m01 = this.m00 * affineTransform.m01;
                                this.m00 = 0.0d;
                                this.m10 = this.m11 * affineTransform.m10;
                                this.m11 = 0.0d;
                                this.state = i10 ^ 6;
                                this.f2540a = -1;
                                return;
                            case 36:
                            case 37:
                                this.m00 = this.m01 * affineTransform.m10;
                                this.m01 = 0.0d;
                                this.m11 = this.m10 * affineTransform.m01;
                                this.m10 = 0.0d;
                                this.state = i10 ^ 6;
                                this.f2540a = -1;
                                return;
                            case 38:
                            case 39:
                                double d = affineTransform.m01;
                                double d10 = affineTransform.m10;
                                double d11 = this.m00;
                                this.m00 = this.m01 * d10;
                                this.m01 = d11 * d;
                                double d12 = this.m10;
                                this.m10 = this.m11 * d10;
                                this.m11 = d12 * d;
                                this.f2540a = -1;
                                return;
                            case 40:
                                this.m02 = affineTransform.m02;
                                this.m12 = affineTransform.m12;
                                break;
                            default:
                                double d13 = affineTransform.m00;
                                double d14 = affineTransform.m01;
                                double d15 = affineTransform.m02;
                                double d16 = affineTransform.m10;
                                double d17 = affineTransform.m11;
                                double d18 = affineTransform.m12;
                                switch (i10) {
                                    case 1:
                                        this.m00 = d13;
                                        this.m01 = d14;
                                        this.m02 += d15;
                                        this.m10 = d16;
                                        this.m11 = d17;
                                        this.m12 += d18;
                                        this.state = i11 | 1;
                                        this.f2540a = -1;
                                        return;
                                    case 2:
                                    case 3:
                                        double d19 = this.m00;
                                        this.m00 = d13 * d19;
                                        this.m01 = d14 * d19;
                                        this.m02 = (d15 * d19) + this.m02;
                                        double d20 = this.m11;
                                        this.m10 = d16 * d20;
                                        this.m11 = d17 * d20;
                                        this.m12 = (d18 * d20) + this.m12;
                                        updateState();
                                        return;
                                    case 4:
                                    case 5:
                                        double d21 = this.m01;
                                        this.m00 = d16 * d21;
                                        this.m01 = d17 * d21;
                                        this.m02 = (d18 * d21) + this.m02;
                                        double d22 = this.m10;
                                        this.m10 = d13 * d22;
                                        this.m11 = d14 * d22;
                                        this.m12 = (d15 * d22) + this.m12;
                                        updateState();
                                        return;
                                    case 6:
                                        this.state = i10 | i11;
                                    case 7:
                                        double d23 = this.m00;
                                        double d24 = this.m01;
                                        this.m00 = (d16 * d24) + (d13 * d23);
                                        this.m01 = (d17 * d24) + (d14 * d23);
                                        this.m02 = androidx.appcompat.widget.wps.fc.codec.a.c(d18, d24, d23 * d15, this.m02);
                                        double d25 = this.m10;
                                        double d26 = this.m11;
                                        this.m10 = (d16 * d26) + (d13 * d25);
                                        this.m11 = (d17 * d26) + (d14 * d25);
                                        this.m12 = androidx.appcompat.widget.wps.fc.codec.a.c(d18, d26, d15 * d25, this.m12);
                                        this.f2540a = -1;
                                        return;
                                    default:
                                        e();
                                        throw null;
                                }
                                break;
                        }
                        this.m01 = affineTransform.m01;
                        this.m10 = affineTransform.m10;
                        this.m11 = 0.0d;
                        this.m00 = 0.0d;
                        this.state = i11;
                        this.f2540a = affineTransform.f2540a;
                        return;
                }
                this.m02 = affineTransform.m02;
                this.m12 = affineTransform.m12;
                this.state = i11;
                this.f2540a = affineTransform.f2540a;
                return;
            }
            this.m01 = affineTransform.m01;
            this.m10 = affineTransform.m10;
            this.m00 = affineTransform.m00;
            this.m11 = affineTransform.m11;
            this.m02 = affineTransform.m02;
            this.m12 = affineTransform.m12;
            this.state = i11;
            this.f2540a = affineTransform.f2540a;
            return;
        }
        this.m01 = affineTransform.m01;
        this.m10 = affineTransform.m10;
        this.m00 = affineTransform.m00;
        this.m11 = affineTransform.m11;
        this.state = i11;
        this.f2540a = affineTransform.f2540a;
    }

    public AffineTransform createInverse() throws NoninvertibleTransformException {
        switch (this.state) {
            case 0:
                return new AffineTransform();
            case 1:
                return new AffineTransform(1.0d, 0.0d, 0.0d, 1.0d, -this.m02, -this.m12, 1);
            case 2:
                double d = this.m00;
                if (d != 0.0d) {
                    double d10 = this.m11;
                    if (d10 != 0.0d) {
                        return new AffineTransform(1.0d / d, 0.0d, 0.0d, 1.0d / d10, 0.0d, 0.0d, 2);
                    }
                }
                throw new NoninvertibleTransformException("Determinant is 0");
            case 3:
                double d11 = this.m00;
                if (d11 != 0.0d) {
                    double d12 = this.m11;
                    if (d12 != 0.0d) {
                        return new AffineTransform(1.0d / d11, 0.0d, 0.0d, 1.0d / d12, (-this.m02) / d11, (-this.m12) / d12, 3);
                    }
                }
                throw new NoninvertibleTransformException("Determinant is 0");
            case 4:
                double d13 = this.m01;
                if (d13 != 0.0d) {
                    double d14 = this.m10;
                    if (d14 != 0.0d) {
                        return new AffineTransform(0.0d, 1.0d / d13, 1.0d / d14, 0.0d, 0.0d, 0.0d, 4);
                    }
                }
                throw new NoninvertibleTransformException("Determinant is 0");
            case 5:
                double d15 = this.m01;
                if (d15 != 0.0d) {
                    double d16 = this.m10;
                    if (d16 != 0.0d) {
                        return new AffineTransform(0.0d, 1.0d / d15, 1.0d / d16, 0.0d, (-this.m12) / d16, (-this.m02) / d15, 5);
                    }
                }
                throw new NoninvertibleTransformException("Determinant is 0");
            case 6:
                double d17 = (this.m00 * this.m11) - (this.m01 * this.m10);
                if (Math.abs(d17) > Double.MIN_VALUE) {
                    return new AffineTransform(this.m11 / d17, (-this.m10) / d17, (-this.m01) / d17, this.m00 / d17, 0.0d, 0.0d, 6);
                }
                throw new NoninvertibleTransformException("Determinant is " + d17);
            case 7:
                double d18 = (this.m00 * this.m11) - (this.m01 * this.m10);
                if (Math.abs(d18) <= Double.MIN_VALUE) {
                    throw new NoninvertibleTransformException("Determinant is " + d18);
                }
                double d19 = this.m11;
                double d20 = this.m10;
                double d21 = (-d20) / d18;
                double d22 = this.m01;
                double d23 = (-d22) / d18;
                double d24 = this.m00;
                double d25 = this.m12;
                double d26 = d22 * d25;
                double d27 = this.m02;
                return new AffineTransform(d19 / d18, d21, d23, d24 / d18, (d26 - (d19 * d27)) / d18, ((d20 * d27) - (d24 * d25)) / d18, 7);
            default:
                e();
                throw null;
        }
    }

    public androidx.appcompat.widget.wps.java.awt.b createTransformedShape(androidx.appcompat.widget.wps.java.awt.b bVar) {
        if (bVar == null) {
            return null;
        }
        return new Path2D.Double(bVar, this);
    }

    public final void d() {
        double d = this.m00;
        double d10 = this.m01;
        this.m00 = d10;
        this.m01 = -d;
        double d11 = this.m10;
        this.m10 = this.m11;
        double d12 = -d11;
        this.m11 = d12;
        int i10 = f2539b[this.state];
        if ((i10 & 6) == 2 && d10 == 1.0d && d12 == 1.0d) {
            i10 -= 2;
        }
        this.state = i10;
        this.f2540a = -1;
    }

    public Point2D deltaTransform(Point2D point2D, Point2D point2D2) {
        if (point2D2 == null) {
            point2D2 = point2D instanceof Point2D.Double ? new Point2D.Double() : new Point2D.Float();
        }
        double x = point2D.getX();
        double y7 = point2D.getY();
        switch (this.state) {
            case 0:
            case 1:
                point2D2.setLocation(x, y7);
                return point2D2;
            case 2:
            case 3:
                point2D2.setLocation(x * this.m00, y7 * this.m11);
                return point2D2;
            case 4:
            case 5:
                point2D2.setLocation(y7 * this.m01, x * this.m10);
                return point2D2;
            case 6:
            case 7:
                point2D2.setLocation((this.m01 * y7) + (this.m00 * x), (y7 * this.m11) + (x * this.m10));
                return point2D2;
            default:
                e();
                throw null;
        }
    }

    public void deltaTransform(double[] dArr, int i10, double[] dArr2, int i11, int i12) {
        int i13 = i10;
        int i14 = i11;
        if (dArr2 == dArr && i14 > i13) {
            int i15 = i12 * 2;
            if (i14 < i13 + i15) {
                System.arraycopy(dArr, i13, dArr2, i14, i15);
                i13 = i14;
            }
        }
        switch (this.state) {
            case 0:
            case 1:
                if (dArr == dArr2 && i13 == i14) {
                    return;
                }
                System.arraycopy(dArr, i13, dArr2, i14, i12 * 2);
                return;
            case 2:
            case 3:
                double d = this.m00;
                double d10 = this.m11;
                int i16 = i13;
                int i17 = i12;
                while (true) {
                    i17--;
                    if (i17 < 0) {
                        return;
                    }
                    int i18 = i14 + 1;
                    int i19 = i16 + 1;
                    dArr2[i14] = dArr[i16] * d;
                    i14 = i18 + 1;
                    i16 = i19 + 1;
                    dArr2[i18] = dArr[i19] * d10;
                }
                break;
            case 4:
            case 5:
                double d11 = this.m01;
                double d12 = this.m10;
                int i20 = i13;
                int i21 = i12;
                while (true) {
                    i21--;
                    if (i21 < 0) {
                        return;
                    }
                    int i22 = i20 + 1;
                    double d13 = dArr[i20];
                    int i23 = i14 + 1;
                    dArr2[i14] = dArr[i22] * d11;
                    i14 = i23 + 1;
                    dArr2[i23] = d13 * d12;
                    i20 = i22 + 1;
                }
                break;
            case 6:
            case 7:
                double d14 = this.m00;
                double d15 = this.m01;
                double d16 = this.m10;
                double d17 = this.m11;
                int i24 = i13;
                int i25 = i12;
                while (true) {
                    i25--;
                    if (i25 < 0) {
                        return;
                    }
                    int i26 = i24 + 1;
                    double d18 = dArr[i24];
                    i24 = i26 + 1;
                    double d19 = dArr[i26];
                    int i27 = i14 + 1;
                    dArr2[i14] = (d19 * d15) + (d18 * d14);
                    i14 = i27 + 1;
                    dArr2[i27] = (d19 * d17) + (d18 * d16);
                }
                break;
            default:
                e();
                throw null;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AffineTransform)) {
            return false;
        }
        AffineTransform affineTransform = (AffineTransform) obj;
        return this.m00 == affineTransform.m00 && this.m01 == affineTransform.m01 && this.m02 == affineTransform.m02 && this.m10 == affineTransform.m10 && this.m11 == affineTransform.m11 && this.m12 == affineTransform.m12;
    }

    public double getDeterminant() {
        switch (this.state) {
            case 0:
            case 1:
                return 1.0d;
            case 2:
            case 3:
                return this.m00 * this.m11;
            case 4:
            case 5:
                return -(this.m01 * this.m10);
            case 6:
            case 7:
                return (this.m00 * this.m11) - (this.m01 * this.m10);
            default:
                e();
                throw null;
        }
    }

    public void getMatrix(double[] dArr) {
        dArr[0] = this.m00;
        dArr[1] = this.m10;
        dArr[2] = this.m01;
        dArr[3] = this.m11;
        if (dArr.length > 5) {
            dArr[4] = this.m02;
            dArr[5] = this.m12;
        }
    }

    public double getScaleX() {
        return this.m00;
    }

    public double getScaleY() {
        return this.m11;
    }

    public double getShearX() {
        return this.m01;
    }

    public double getShearY() {
        return this.m10;
    }

    public double getTranslateX() {
        return this.m02;
    }

    public double getTranslateY() {
        return this.m12;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00da A[PHI: r1
  0x00da: PHI (r1v7 int) = (r1v4 int), (r1v10 int) binds: [B:82:0x00d8, B:54:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e1 A[PHI: r1
  0x00e1: PHI (r1v9 int) = (r1v4 int), (r1v10 int) binds: [B:85:0x00df, B:59:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4 A[PHI: r1
  0x00e4: PHI (r1v8 int) = (r1v4 int), (r1v10 int), (r1v10 int) binds: [B:85:0x00df, B:57:0x00a2, B:59:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fb  */
    public int getType() {
        int i10;
        int i11;
        double d;
        boolean z10;
        double d10;
        boolean z11;
        double d11;
        boolean z12;
        double d12;
        boolean z13;
        int i12;
        double d13;
        double d14;
        double d15;
        double d16;
        boolean z14;
        boolean z15;
        if (this.f2540a == -1) {
            updateState();
            switch (this.state) {
                case 0:
                    i10 = 0;
                    this.f2540a = i10;
                    break;
                case 1:
                    i10 = 1;
                    this.f2540a = i10;
                    break;
                case 2:
                    i11 = 0;
                    d = this.m00;
                    if (d >= 0.0d) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    d10 = this.m11;
                    if (d10 >= 0.0d) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10 == z11) {
                        if (z10) {
                            if (d == d10) {
                                i10 = i11 | 2;
                            } else {
                                i10 = i11 | 4;
                            }
                        } else if (d != d10) {
                            i10 = i11 | 12;
                        } else if (d != -1.0d) {
                            i10 = i11 | 10;
                        } else {
                            i10 = i11 | 8;
                        }
                    } else if (d == (-d10)) {
                        i10 = i11 | 68;
                    } else if (d != 1.0d || d == -1.0d) {
                        i10 = i11 | 64;
                    } else {
                        i10 = i11 | 66;
                    }
                    this.f2540a = i10;
                    break;
                case 3:
                    i11 = 1;
                    d = this.m00;
                    if (d >= 0.0d) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    d10 = this.m11;
                    if (d10 >= 0.0d) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10 == z11) {
                        if (z10) {
                            if (d == d10) {
                                i10 = i11 | 2;
                            } else {
                                i10 = i11 | 4;
                            }
                        } else if (d != d10) {
                            i10 = i11 | 12;
                        } else if (d != -1.0d) {
                            i10 = i11 | 10;
                        } else {
                            i10 = i11 | 8;
                        }
                    } else if (d == (-d10)) {
                        i10 = i11 | 68;
                    } else if (d != 1.0d) {
                        i10 = i11 | 64;
                    } else {
                        i10 = i11 | 64;
                    }
                    this.f2540a = i10;
                    break;
                case 4:
                    i11 = 0;
                    d11 = this.m01;
                    if (d11 >= 0.0d) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    d12 = this.m10;
                    if (d12 >= 0.0d) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z12 != z13) {
                        if (d11 != (-d12)) {
                            i10 = i11 | 12;
                        } else if (d11 != 1.0d || d11 == -1.0d) {
                            i10 = i11 | 8;
                        } else {
                            i10 = i11 | 10;
                        }
                    } else if (d11 == d12) {
                        i10 = i11 | 74;
                    } else {
                        i10 = i11 | 76;
                    }
                    this.f2540a = i10;
                    break;
                case 5:
                    i11 = 1;
                    d11 = this.m01;
                    if (d11 >= 0.0d) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    d12 = this.m10;
                    if (d12 >= 0.0d) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z12 != z13) {
                        if (d11 != (-d12)) {
                            i10 = i11 | 12;
                        } else {
                            if (d11 != 1.0d) {
                            }
                            i10 = i11 | 8;
                        }
                        break;
                    } else if (d11 == d12) {
                        i10 = i11 | 74;
                    } else {
                        i10 = i11 | 76;
                    }
                    this.f2540a = i10;
                    break;
                case 6:
                    i12 = 0;
                    d13 = this.m00;
                    d14 = this.m01;
                    d15 = this.m10;
                    d16 = this.m11;
                    if ((d15 * d16) + (d13 * d14) != 0.0d) {
                        if (d13 >= 0.0d) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (d16 >= 0.0d) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14 == z15) {
                            if (d13 == d16 || d14 != (-d15)) {
                                i10 = i12 | 20;
                            } else {
                                i10 = (d13 * d16) - (d14 * d15) != 1.0d ? i12 | 18 : i12 | 16;
                            }
                        } else if (d13 == (-d16) || d14 != d15) {
                            i10 = i12 | 84;
                        } else {
                            i10 = (d13 * d16) - (d14 * d15) != 1.0d ? i12 | 82 : i12 | 80;
                        }
                        this.f2540a = i10;
                    } else {
                        this.f2540a = 32;
                    }
                    break;
                case 7:
                    i12 = 1;
                    d13 = this.m00;
                    d14 = this.m01;
                    d15 = this.m10;
                    d16 = this.m11;
                    if ((d15 * d16) + (d13 * d14) != 0.0d) {
                        if (d13 >= 0.0d) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (d16 >= 0.0d) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14 == z15) {
                            if (d13 == d16) {
                                i10 = i12 | 20;
                            } else {
                                i10 = i12 | 20;
                            }
                        } else if (d13 == (-d16)) {
                            i10 = i12 | 84;
                        } else {
                            i10 = i12 | 84;
                        }
                        this.f2540a = i10;
                    } else {
                        this.f2540a = 32;
                    }
                    break;
                default:
                    e();
                    throw null;
            }
        }
        return this.f2540a;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.m12) + ((Double.doubleToLongBits(this.m11) + ((Double.doubleToLongBits(this.m10) + ((Double.doubleToLongBits(this.m02) + ((Double.doubleToLongBits(this.m01) + (Double.doubleToLongBits(this.m00) * 31)) * 31)) * 31)) * 31)) * 31);
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    public Point2D inverseTransform(Point2D point2D, Point2D point2D2) throws NoninvertibleTransformException {
        if (point2D2 == null) {
            point2D2 = point2D instanceof Point2D.Double ? new Point2D.Double() : new Point2D.Float();
        }
        double x = point2D.getX();
        double y7 = point2D.getY();
        switch (this.state) {
            case 0:
                point2D2.setLocation(x, y7);
                return point2D2;
            case 1:
                point2D2.setLocation(x - this.m02, y7 - this.m12);
                return point2D2;
            case 3:
                x -= this.m02;
                y7 -= this.m12;
            case 2:
                double d = this.m00;
                if (d != 0.0d) {
                    double d10 = this.m11;
                    if (d10 != 0.0d) {
                        point2D2.setLocation(x / d, y7 / d10);
                        return point2D2;
                    }
                }
                throw new NoninvertibleTransformException("Determinant is 0");
            case 5:
                x -= this.m02;
                y7 -= this.m12;
            case 4:
                double d11 = this.m01;
                if (d11 != 0.0d) {
                    double d12 = this.m10;
                    if (d12 != 0.0d) {
                        point2D2.setLocation(y7 / d12, x / d11);
                        return point2D2;
                    }
                }
                throw new NoninvertibleTransformException("Determinant is 0");
            case 7:
                x -= this.m02;
                y7 -= this.m12;
            case 6:
                double d13 = (this.m00 * this.m11) - (this.m01 * this.m10);
                if (Math.abs(d13) > Double.MIN_VALUE) {
                    point2D2.setLocation(((this.m11 * x) - (this.m01 * y7)) / d13, ((y7 * this.m00) - (x * this.m10)) / d13);
                    return point2D2;
                }
                throw new NoninvertibleTransformException("Determinant is " + d13);
            default:
                e();
                throw null;
        }
    }

    public void inverseTransform(double[] dArr, int i10, double[] dArr2, int i11, int i12) throws NoninvertibleTransformException {
        int i13 = i10;
        if (dArr2 == dArr && i11 > i13) {
            int i14 = i12 * 2;
            if (i11 < i13 + i14) {
                System.arraycopy(dArr, i13, dArr2, i11, i14);
                i13 = i11;
            }
        }
        switch (this.state) {
            case 0:
                int i15 = i13;
                if (dArr == dArr2 && i15 == i11) {
                    return;
                }
                System.arraycopy(dArr, i15, dArr2, i11, i12 * 2);
                return;
            case 1:
                double d = this.m02;
                double d10 = this.m12;
                int i16 = i13;
                int i17 = i11;
                int i18 = i12;
                while (true) {
                    i18--;
                    if (i18 < 0) {
                        return;
                    }
                    int i19 = i17 + 1;
                    int i20 = i16 + 1;
                    dArr2[i17] = dArr[i16] - d;
                    i17 = i19 + 1;
                    i16 = i20 + 1;
                    dArr2[i19] = dArr[i20] - d10;
                }
                break;
            case 2:
                int i21 = i13;
                double d11 = this.m00;
                double d12 = this.m11;
                if (d11 == 0.0d || d12 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                int i22 = i21;
                int i23 = i11;
                int i24 = i12;
                while (true) {
                    i24--;
                    if (i24 < 0) {
                        return;
                    }
                    int i25 = i23 + 1;
                    int i26 = i22 + 1;
                    dArr2[i23] = dArr[i22] / d11;
                    i23 = i25 + 1;
                    i22 = i26 + 1;
                    dArr2[i25] = dArr[i26] / d12;
                }
                break;
            case 3:
                int i27 = i13;
                double d13 = this.m00;
                double d14 = this.m02;
                double d15 = this.m11;
                double d16 = this.m12;
                if (d13 == 0.0d || d15 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                int i28 = i27;
                int i29 = i11;
                int i30 = i12;
                while (true) {
                    i30--;
                    if (i30 < 0) {
                        return;
                    }
                    int i31 = i29 + 1;
                    int i32 = i28 + 1;
                    dArr2[i29] = (dArr[i28] - d14) / d13;
                    i29 = i31 + 1;
                    i28 = i32 + 1;
                    dArr2[i31] = (dArr[i32] - d16) / d15;
                }
                break;
            case 4:
                int i33 = i13;
                double d17 = this.m01;
                double d18 = this.m10;
                if (d17 == 0.0d || d18 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                int i34 = i33;
                int i35 = i11;
                int i36 = i12;
                while (true) {
                    i36--;
                    if (i36 < 0) {
                        return;
                    }
                    int i37 = i34 + 1;
                    double d19 = dArr[i34];
                    int i38 = i35 + 1;
                    dArr2[i35] = dArr[i37] / d18;
                    i35 = i38 + 1;
                    dArr2[i38] = d19 / d17;
                    i34 = i37 + 1;
                }
                break;
            case 5:
                int i39 = i13;
                double d20 = this.m01;
                double d21 = this.m02;
                double d22 = this.m10;
                double d23 = this.m12;
                if (d20 == 0.0d || d22 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                int i40 = i39;
                int i41 = i11;
                int i42 = i12;
                while (true) {
                    i42--;
                    if (i42 < 0) {
                        return;
                    }
                    int i43 = i40 + 1;
                    double d24 = dArr[i40] - d21;
                    int i44 = i41 + 1;
                    dArr2[i41] = (dArr[i43] - d23) / d22;
                    i41 = i44 + 1;
                    dArr2[i44] = d24 / d20;
                    i40 = i43 + 1;
                }
                break;
            case 6:
                int i45 = i13;
                double d25 = this.m00;
                double d26 = this.m01;
                double d27 = this.m10;
                double d28 = this.m11;
                double d29 = (d25 * d28) - (d26 * d27);
                if (Math.abs(d29) <= Double.MIN_VALUE) {
                    throw new NoninvertibleTransformException("Determinant is " + d29);
                }
                int i46 = i45;
                int i47 = i11;
                int i48 = i12;
                while (true) {
                    i48--;
                    if (i48 < 0) {
                        return;
                    }
                    int i49 = i46 + 1;
                    double d30 = dArr[i46];
                    i46 = i49 + 1;
                    double d31 = dArr[i49];
                    int i50 = i47 + 1;
                    dArr2[i47] = ((d30 * d28) - (d31 * d26)) / d29;
                    i47 = i50 + 1;
                    dArr2[i50] = ((d31 * d25) - (d30 * d27)) / d29;
                }
                break;
            case 7:
                double d32 = this.m00;
                double d33 = this.m01;
                double d34 = this.m02;
                double d35 = this.m10;
                double d36 = this.m11;
                int i51 = i13;
                double d37 = this.m12;
                double d38 = (d32 * d36) - (d33 * d35);
                if (Math.abs(d38) <= Double.MIN_VALUE) {
                    throw new NoninvertibleTransformException("Determinant is " + d38);
                }
                int i52 = i51;
                int i53 = i11;
                int i54 = i12;
                while (true) {
                    i54--;
                    if (i54 < 0) {
                        return;
                    }
                    int i55 = i52 + 1;
                    double d39 = dArr[i52] - d34;
                    i52 = i55 + 1;
                    double d40 = dArr[i55] - d37;
                    int i56 = i53 + 1;
                    dArr2[i53] = ((d39 * d36) - (d40 * d33)) / d38;
                    i53 = i56 + 1;
                    dArr2[i56] = ((d40 * d32) - (d39 * d35)) / d38;
                    d37 = d37;
                }
                break;
            default:
                e();
                throw null;
        }
    }

    public void invert() throws NoninvertibleTransformException {
        double d;
        switch (this.state) {
            case 0:
                return;
            case 1:
                this.m02 = -this.m02;
                d = -this.m12;
                break;
            case 2:
                double d10 = this.m00;
                double d11 = this.m11;
                if (d10 == 0.0d || d11 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                this.m00 = 1.0d / d10;
                this.m11 = 1.0d / d11;
                return;
            case 3:
                double d12 = this.m00;
                double d13 = this.m02;
                double d14 = this.m11;
                double d15 = this.m12;
                if (d12 == 0.0d || d14 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                this.m00 = 1.0d / d12;
                this.m11 = 1.0d / d14;
                this.m02 = (-d13) / d12;
                d = (-d15) / d14;
                break;
            case 4:
                double d16 = this.m01;
                double d17 = this.m10;
                if (d16 == 0.0d || d17 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                this.m10 = 1.0d / d16;
                this.m01 = 1.0d / d17;
                return;
            case 5:
                double d18 = this.m01;
                double d19 = this.m02;
                double d20 = this.m10;
                double d21 = this.m12;
                if (d18 == 0.0d || d20 == 0.0d) {
                    throw new NoninvertibleTransformException("Determinant is 0");
                }
                this.m10 = 1.0d / d18;
                this.m01 = 1.0d / d20;
                this.m02 = (-d21) / d20;
                this.m12 = (-d19) / d18;
                return;
            case 6:
                double d22 = this.m00;
                double d23 = this.m01;
                double d24 = this.m10;
                double d25 = this.m11;
                double d26 = (d22 * d25) - (d23 * d24);
                if (Math.abs(d26) <= Double.MIN_VALUE) {
                    throw new NoninvertibleTransformException("Determinant is " + d26);
                }
                this.m00 = d25 / d26;
                this.m10 = (-d24) / d26;
                this.m01 = (-d23) / d26;
                this.m11 = d22 / d26;
                return;
            case 7:
                double d27 = this.m00;
                double d28 = this.m01;
                double d29 = this.m02;
                double d30 = this.m10;
                double d31 = this.m11;
                double d32 = this.m12;
                double d33 = (d27 * d31) - (d28 * d30);
                if (Math.abs(d33) <= Double.MIN_VALUE) {
                    throw new NoninvertibleTransformException("Determinant is " + d33);
                }
                this.m00 = d31 / d33;
                this.m10 = (-d30) / d33;
                this.m01 = (-d28) / d33;
                this.m11 = d27 / d33;
                this.m02 = ((d28 * d32) - (d31 * d29)) / d33;
                this.m12 = ((d30 * d29) - (d27 * d32)) / d33;
                return;
            default:
                e();
                throw null;
        }
        this.m12 = d;
    }

    public boolean isIdentity() {
        return this.state == 0 || getType() == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    public void preConcatenate(AffineTransform affineTransform) {
        double d;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        double d19;
        double d20;
        int i10 = this.state;
        int i11 = affineTransform.state;
        int i12 = (i11 << 3) | i10;
        switch (i12) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return;
            case 8:
            case 10:
            case 12:
            case 14:
                this.m02 = affineTransform.m02;
                this.m12 = affineTransform.m12;
                this.state = i10 | 1;
                this.f2540a |= 1;
                return;
            case 9:
            case 11:
            case 13:
            case 15:
                this.m02 += affineTransform.m02;
                this.m12 += affineTransform.m12;
                return;
            case 16:
            case 17:
                this.state = i10 | 2;
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                switch (i12) {
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                        this.state = i10 ^ 4;
                        double d21 = affineTransform.m01;
                        double d22 = affineTransform.m10;
                        double d23 = this.m00;
                        this.m00 = this.m10 * d21;
                        this.m10 = d23 * d22;
                        double d24 = this.m01;
                        this.m01 = this.m11 * d21;
                        this.m11 = d24 * d22;
                        double d25 = this.m02;
                        this.m02 = this.m12 * d21;
                        this.m12 = d25 * d22;
                        this.f2540a = -1;
                        return;
                    case 36:
                    case 37:
                        i10 |= 2;
                        this.state = i10 ^ 4;
                        double d26 = affineTransform.m01;
                        double d27 = affineTransform.m10;
                        double d28 = this.m00;
                        this.m00 = this.m10 * d26;
                        this.m10 = d28 * d27;
                        double d29 = this.m01;
                        this.m01 = this.m11 * d26;
                        this.m11 = d29 * d27;
                        double d210 = this.m02;
                        this.m02 = this.m12 * d26;
                        this.m12 = d210 * d27;
                        this.f2540a = -1;
                        return;
                    case 38:
                    case 39:
                        double d211 = affineTransform.m01;
                        double d212 = affineTransform.m10;
                        double d213 = this.m00;
                        this.m00 = this.m10 * d211;
                        this.m10 = d213 * d212;
                        double d214 = this.m01;
                        this.m01 = this.m11 * d211;
                        this.m11 = d214 * d212;
                        double d215 = this.m02;
                        this.m02 = this.m12 * d211;
                        this.m12 = d215 * d212;
                        this.f2540a = -1;
                        return;
                    default:
                        double d30 = affineTransform.m00;
                        double d31 = affineTransform.m01;
                        double dC = affineTransform.m02;
                        double d32 = affineTransform.m10;
                        double d33 = affineTransform.m11;
                        double dC2 = affineTransform.m12;
                        switch (i10) {
                            case 0:
                                d = d33;
                                d10 = d31;
                                d11 = d32;
                                this.m02 = dC;
                                this.m12 = dC2;
                                this.m00 = d30;
                                this.m10 = d11;
                                this.m01 = d10;
                                this.m11 = d;
                                this.state = i10 | i11;
                                this.f2540a = -1;
                                return;
                            case 1:
                                d10 = d31;
                                d11 = d32;
                                double d34 = this.m02;
                                double d35 = this.m12;
                                d = d33;
                                dC = androidx.appcompat.widget.wps.fc.codec.a.c(d35, d10, d34 * d30, dC);
                                dC2 = androidx.appcompat.widget.wps.fc.codec.a.c(d35, d, d34 * d11, dC2);
                                this.m02 = dC;
                                this.m12 = dC2;
                                this.m00 = d30;
                                this.m10 = d11;
                                this.m01 = d10;
                                this.m11 = d;
                                this.state = i10 | i11;
                                this.f2540a = -1;
                                return;
                            case 2:
                                d12 = d33;
                                d13 = d31;
                                d14 = d32;
                                this.m02 = dC;
                                this.m12 = dC2;
                                double d36 = this.m00;
                                this.m00 = d30 * d36;
                                this.m10 = d36 * d14;
                                double d37 = this.m11;
                                this.m01 = d13 * d37;
                                d15 = d37 * d12;
                                this.m11 = d15;
                                updateState();
                                return;
                            case 3:
                                d13 = d31;
                                d14 = d32;
                                double d38 = this.m02;
                                double d39 = this.m12;
                                d12 = d33;
                                dC = androidx.appcompat.widget.wps.fc.codec.a.c(d39, d13, d38 * d30, dC);
                                dC2 = androidx.appcompat.widget.wps.fc.codec.a.c(d39, d12, d38 * d14, dC2);
                                this.m02 = dC;
                                this.m12 = dC2;
                                double d310 = this.m00;
                                this.m00 = d30 * d310;
                                this.m10 = d310 * d14;
                                double d311 = this.m11;
                                this.m01 = d13 * d311;
                                d15 = d311 * d12;
                                this.m11 = d15;
                                updateState();
                                return;
                            case 4:
                                d16 = d33;
                                d17 = d31;
                                d18 = d32;
                                this.m02 = dC;
                                this.m12 = dC2;
                                double d40 = this.m10;
                                this.m00 = d17 * d40;
                                this.m10 = d40 * d16;
                                double d41 = this.m01;
                                this.m01 = d30 * d41;
                                d15 = d41 * d18;
                                this.m11 = d15;
                                updateState();
                                return;
                            case 5:
                                d17 = d31;
                                d18 = d32;
                                double d42 = this.m02;
                                double d43 = this.m12;
                                d16 = d33;
                                dC = androidx.appcompat.widget.wps.fc.codec.a.c(d43, d17, d42 * d30, dC);
                                dC2 = androidx.appcompat.widget.wps.fc.codec.a.c(d43, d16, d42 * d18, dC2);
                                this.m02 = dC;
                                this.m12 = dC2;
                                double d44 = this.m10;
                                this.m00 = d17 * d44;
                                this.m10 = d44 * d16;
                                double d45 = this.m01;
                                this.m01 = d30 * d45;
                                d15 = d45 * d18;
                                this.m11 = d15;
                                updateState();
                                return;
                            case 6:
                                d19 = d33;
                                d20 = d32;
                                this.m02 = dC;
                                this.m12 = dC2;
                                double d46 = this.m00;
                                double d47 = this.m10;
                                this.m00 = (d47 * d31) + (d46 * d30);
                                double d48 = d19;
                                this.m10 = (d47 * d48) + (d46 * d20);
                                double d49 = this.m01;
                                double d50 = this.m11;
                                this.m01 = (d31 * d50) + (d30 * d49);
                                this.m11 = (d50 * d48) + (d49 * d20);
                                updateState();
                                return;
                            case 7:
                                double d51 = this.m02;
                                double d52 = this.m12;
                                d19 = d33;
                                d20 = d32;
                                dC = androidx.appcompat.widget.wps.fc.codec.a.c(d52, d31, d51 * d30, dC);
                                dC2 = androidx.appcompat.widget.wps.fc.codec.a.c(d52, d19, d51 * d20, dC2);
                                this.m02 = dC;
                                this.m12 = dC2;
                                double d410 = this.m00;
                                double d411 = this.m10;
                                this.m00 = (d411 * d31) + (d410 * d30);
                                double d412 = d19;
                                this.m10 = (d411 * d412) + (d410 * d20);
                                double d413 = this.m01;
                                double d53 = this.m11;
                                this.m01 = (d31 * d53) + (d30 * d413);
                                this.m11 = (d53 * d412) + (d413 * d20);
                                updateState();
                                return;
                            default:
                                e();
                                throw null;
                        }
                }
        }
        double d54 = affineTransform.m00;
        double d55 = affineTransform.m11;
        if ((i10 & 4) != 0) {
            this.m01 *= d54;
            this.m10 *= d55;
            if ((i10 & 2) != 0) {
                this.m00 *= d54;
                this.m11 *= d55;
            }
        } else {
            this.m00 *= d54;
            this.m11 *= d55;
        }
        if ((i10 & 1) != 0) {
            this.m02 *= d54;
            this.m12 *= d55;
        }
        this.f2540a = -1;
    }

    public void quadrantRotate(int i10) {
        int i11 = i10 & 3;
        if (i11 == 1) {
            d();
        } else if (i11 == 2) {
            b();
        } else {
            if (i11 != 3) {
                return;
            }
            c();
        }
    }

    public void quadrantRotate(int i10, double d, double d10) {
        int i11 = i10 & 3;
        if (i11 != 0) {
            if (i11 == 1) {
                double d11 = this.m02;
                double d12 = this.m00;
                double d13 = this.m01;
                this.m02 = ((d13 + d12) * d10) + ((d12 - d13) * d) + d11;
                double d14 = this.m12;
                double d15 = this.m10;
                double d16 = this.m11;
                this.m12 = ((d16 + d15) * d10) + ((d15 - d16) * d) + d14;
                d();
            } else if (i11 == 2) {
                double d17 = this.m02;
                double d18 = this.m00;
                double d19 = this.m01;
                this.m02 = ((d19 + d19) * d10) + ((d18 + d18) * d) + d17;
                double d20 = this.m12;
                double d21 = this.m10;
                double d22 = this.m11;
                this.m12 = ((d22 + d22) * d10) + ((d21 + d21) * d) + d20;
                b();
            } else if (i11 == 3) {
                double d23 = this.m02;
                double d24 = this.m00;
                double d25 = this.m01;
                this.m02 = ((d25 - d24) * d10) + ((d24 + d25) * d) + d23;
                double d26 = this.m12;
                double d27 = this.m10;
                double d28 = this.m11;
                this.m12 = ((d28 - d27) * d10) + ((d27 + d28) * d) + d26;
                c();
            }
            this.state = (this.m02 == 0.0d && this.m12 == 0.0d) ? this.state & (-2) : this.state | 1;
        }
    }

    public void rotate(double d) {
        double dSin = Math.sin(d);
        if (dSin == 1.0d) {
            d();
            return;
        }
        if (dSin == -1.0d) {
            c();
            return;
        }
        double dCos = Math.cos(d);
        if (dCos == -1.0d) {
            b();
            return;
        }
        if (dCos != 1.0d) {
            double d10 = this.m00;
            double d11 = this.m01;
            this.m00 = (dSin * d11) + (dCos * d10);
            double d12 = -dSin;
            this.m01 = (d11 * dCos) + (d10 * d12);
            double d13 = this.m10;
            double d14 = this.m11;
            this.m10 = (dSin * d14) + (dCos * d13);
            this.m11 = (dCos * d14) + (d12 * d13);
            updateState();
        }
    }

    public void rotate(double d, double d10) {
        if (d10 == 0.0d) {
            if (d < 0.0d) {
                b();
                return;
            }
            return;
        }
        if (d == 0.0d) {
            if (d10 > 0.0d) {
                d();
                return;
            } else {
                c();
                return;
            }
        }
        double dSqrt = Math.sqrt((d10 * d10) + (d * d));
        double d11 = d10 / dSqrt;
        double d12 = d / dSqrt;
        double d13 = this.m00;
        double d14 = this.m01;
        this.m00 = (d11 * d14) + (d12 * d13);
        double d15 = -d11;
        this.m01 = (d14 * d12) + (d13 * d15);
        double d16 = this.m10;
        double d17 = this.m11;
        this.m10 = (d11 * d17) + (d12 * d16);
        this.m11 = (d12 * d17) + (d15 * d16);
        updateState();
    }

    public void rotate(double d, double d10, double d11) {
        translate(d10, d11);
        rotate(d);
        translate(-d10, -d11);
    }

    public void rotate(double d, double d10, double d11, double d12) {
        translate(d11, d12);
        rotate(d, d10);
        translate(-d11, -d12);
    }

    public void scale(double d, double d10) {
        int i10 = this.state;
        switch (i10) {
            case 0:
            case 1:
                this.m00 = d;
                this.m11 = d10;
                if (d == 1.0d && d10 == 1.0d) {
                    return;
                }
                this.state = i10 | 2;
                this.f2540a = -1;
                return;
            case 2:
            case 3:
                double d11 = this.m00 * d;
                this.m00 = d11;
                double d12 = this.m11 * d10;
                this.m11 = d12;
                if (d11 != 1.0d || d12 != 1.0d) {
                    this.f2540a = -1;
                    return;
                }
                int i11 = i10 & 1;
                this.state = i11;
                this.f2540a = i11 == 0 ? 0 : 1;
                return;
            case 4:
            case 5:
                break;
            case 6:
            case 7:
                this.m00 *= d;
                this.m11 *= d10;
                break;
            default:
                e();
                throw null;
        }
        double d13 = this.m01 * d10;
        this.m01 = d13;
        double d14 = this.m10 * d;
        this.m10 = d14;
        if (d13 == 0.0d && d14 == 0.0d) {
            int i12 = i10 & 1;
            if (this.m00 == 1.0d && this.m11 == 1.0d) {
                this.f2540a = i12 == 0 ? 0 : 1;
            } else {
                i12 |= 2;
                this.f2540a = -1;
            }
            this.state = i12;
        }
    }

    public void setToIdentity() {
        this.m11 = 1.0d;
        this.m00 = 1.0d;
        this.m12 = 0.0d;
        this.m02 = 0.0d;
        this.m01 = 0.0d;
        this.m10 = 0.0d;
        this.state = 0;
        this.f2540a = 0;
    }

    public void setToQuadrantRotation(int i10) {
        int i11 = i10 & 3;
        if (i11 == 0) {
            this.m00 = 1.0d;
            this.m10 = 0.0d;
            this.m01 = 0.0d;
            this.m11 = 1.0d;
            this.m02 = 0.0d;
            this.m12 = 0.0d;
            this.state = 0;
            this.f2540a = 0;
            return;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                this.m00 = -1.0d;
                this.m10 = 0.0d;
                this.m01 = 0.0d;
                this.m11 = -1.0d;
                this.m02 = 0.0d;
                this.m12 = 0.0d;
                this.state = 2;
            } else {
                if (i11 != 3) {
                    return;
                }
                this.m00 = 0.0d;
                this.m10 = -1.0d;
                this.m01 = 1.0d;
            }
            this.f2540a = 8;
        }
        this.m00 = 0.0d;
        this.m10 = 1.0d;
        this.m01 = -1.0d;
        this.m11 = 0.0d;
        this.m02 = 0.0d;
        this.m12 = 0.0d;
        this.state = 4;
        this.f2540a = 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r3 == 0.0d) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (r3 == 0.0d) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        r14.state = 4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setToQuadrantRotation(int r15, double r16, double r18) {
        /*
            r14 = this;
            r0 = r14
            r1 = 3
            r2 = r15 & 3
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            if (r2 == 0) goto L74
            r7 = 1
            r8 = 4
            r9 = 5
            r10 = 8
            r11 = 9
            r12 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r2 == r7) goto L52
            r7 = 2
            if (r2 == r7) goto L34
            if (r2 == r1) goto L1b
            goto L85
        L1b:
            r0.m00 = r5
            r0.m10 = r12
            r0.m01 = r3
            r0.m11 = r5
            double r1 = r16 - r18
            r0.m02 = r1
            double r3 = r18 + r16
            r0.m12 = r3
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 != 0) goto L6f
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L6f
            goto L6a
        L34:
            r0.m00 = r12
            r0.m10 = r5
            r0.m01 = r5
            r0.m11 = r12
            double r2 = r16 + r16
            r0.m02 = r2
            double r8 = r18 + r18
            r0.m12 = r8
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 != 0) goto L4f
            int r2 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r2 != 0) goto L4f
            r0.state = r7
            goto L6c
        L4f:
            r0.state = r1
            goto L71
        L52:
            r0.m00 = r5
            r0.m10 = r3
            r0.m01 = r12
            r0.m11 = r5
            double r1 = r16 + r18
            r0.m02 = r1
            double r3 = r18 - r16
            r0.m12 = r3
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 != 0) goto L6f
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L6f
        L6a:
            r0.state = r8
        L6c:
            r0.f2540a = r10
            goto L85
        L6f:
            r0.state = r9
        L71:
            r0.f2540a = r11
            goto L85
        L74:
            r0.m00 = r3
            r0.m10 = r5
            r0.m01 = r5
            r0.m11 = r3
            r0.m02 = r5
            r0.m12 = r5
            r1 = 0
            r0.state = r1
            r0.f2540a = r1
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.java.awt.geom.AffineTransform.setToQuadrantRotation(int, double, double):void");
    }

    public void setToRotation(double d) {
        double dCos;
        double dSin = Math.sin(d);
        if (dSin == 1.0d || dSin == -1.0d) {
            this.state = 4;
            this.f2540a = 8;
            dCos = 0.0d;
        } else {
            dCos = Math.cos(d);
            if (dCos == -1.0d) {
                this.state = 2;
                this.f2540a = 8;
            } else if (dCos == 1.0d) {
                this.state = 0;
                this.f2540a = 0;
            } else {
                this.state = 6;
                this.f2540a = 16;
            }
            dSin = 0.0d;
        }
        this.m00 = dCos;
        this.m10 = dSin;
        this.m01 = -dSin;
        this.m11 = dCos;
        this.m02 = 0.0d;
        this.m12 = 0.0d;
    }

    public void setToRotation(double d, double d10) {
        double d11;
        double d12 = -1.0d;
        if (d10 == 0.0d) {
            if (d < 0.0d) {
                this.state = 2;
                this.f2540a = 8;
            } else {
                this.state = 0;
                this.f2540a = 0;
                d12 = 1.0d;
            }
            d11 = 0.0d;
        } else if (d == 0.0d) {
            d12 = d10 > 0.0d ? 1.0d : -1.0d;
            this.state = 4;
            this.f2540a = 8;
            d11 = d12;
            d12 = 0.0d;
        } else {
            double dSqrt = Math.sqrt((d10 * d10) + (d * d));
            double d13 = d / dSqrt;
            this.state = 6;
            this.f2540a = 16;
            d11 = d10 / dSqrt;
            d12 = d13;
        }
        this.m00 = d12;
        this.m10 = d11;
        this.m01 = -d11;
        this.m11 = d12;
        this.m02 = 0.0d;
        this.m12 = 0.0d;
    }

    public void setToRotation(double d, double d10, double d11) {
        setToRotation(d);
        double d12 = this.m10;
        double d13 = 1.0d - this.m00;
        double d14 = (d11 * d12) + (d10 * d13);
        this.m02 = d14;
        double d15 = (d11 * d13) - (d10 * d12);
        this.m12 = d15;
        if (d14 == 0.0d && d15 == 0.0d) {
            return;
        }
        this.state |= 1;
        this.f2540a |= 1;
    }

    public void setToRotation(double d, double d10, double d11, double d12) {
        setToRotation(d, d10);
        double d13 = this.m10;
        double d14 = 1.0d - this.m00;
        double d15 = (d12 * d13) + (d11 * d14);
        this.m02 = d15;
        double d16 = (d12 * d14) - (d11 * d13);
        this.m12 = d16;
        if (d15 == 0.0d && d16 == 0.0d) {
            return;
        }
        this.state |= 1;
        this.f2540a |= 1;
    }

    public void setToScale(double d, double d10) {
        int i10;
        this.m00 = d;
        this.m10 = 0.0d;
        this.m01 = 0.0d;
        this.m11 = d10;
        this.m02 = 0.0d;
        this.m12 = 0.0d;
        if (d == 1.0d && d10 == 1.0d) {
            i10 = 0;
            this.state = 0;
        } else {
            this.state = 2;
            i10 = -1;
        }
        this.f2540a = i10;
    }

    public void setToShear(double d, double d10) {
        int i10;
        this.m00 = 1.0d;
        this.m01 = d;
        this.m10 = d10;
        this.m11 = 1.0d;
        this.m02 = 0.0d;
        this.m12 = 0.0d;
        if (d == 0.0d && d10 == 0.0d) {
            i10 = 0;
            this.state = 0;
        } else {
            this.state = 6;
            i10 = -1;
        }
        this.f2540a = i10;
    }

    public void setToTranslation(double d, double d10) {
        this.m00 = 1.0d;
        this.m10 = 0.0d;
        this.m01 = 0.0d;
        this.m11 = 1.0d;
        this.m02 = d;
        this.m12 = d10;
        int i10 = (d == 0.0d && d10 == 0.0d) ? 0 : 1;
        this.state = i10;
        this.f2540a = i10;
    }

    public void setTransform(double d, double d10, double d11, double d12, double d13, double d14) {
        this.m00 = d;
        this.m10 = d10;
        this.m01 = d11;
        this.m11 = d12;
        this.m02 = d13;
        this.m12 = d14;
        updateState();
    }

    public void setTransform(AffineTransform affineTransform) {
        this.m00 = affineTransform.m00;
        this.m10 = affineTransform.m10;
        this.m01 = affineTransform.m01;
        this.m11 = affineTransform.m11;
        this.m02 = affineTransform.m02;
        this.m12 = affineTransform.m12;
        this.state = affineTransform.state;
        this.f2540a = affineTransform.f2540a;
    }

    public void shear(double d, double d10) {
        int i10 = this.state;
        switch (i10) {
            case 0:
            case 1:
                this.m01 = d;
                this.m10 = d10;
                if (d == 0.0d && d10 == 0.0d) {
                    return;
                }
                this.state = i10 | 2 | 4;
                this.f2540a = -1;
                return;
            case 2:
            case 3:
                double d11 = this.m00 * d;
                this.m01 = d11;
                double d12 = this.m11 * d10;
                this.m10 = d12;
                if (d11 != 0.0d || d12 != 0.0d) {
                    this.state = i10 | 4;
                }
                this.f2540a = -1;
                return;
            case 4:
            case 5:
                double d13 = this.m01 * d10;
                this.m00 = d13;
                double d14 = this.m10 * d;
                this.m11 = d14;
                if (d13 != 0.0d || d14 != 0.0d) {
                    this.state = i10 | 2;
                }
                this.f2540a = -1;
                return;
            case 6:
            case 7:
                double d15 = this.m00;
                double d16 = this.m01;
                this.m00 = (d16 * d10) + d15;
                this.m01 = (d15 * d) + d16;
                double d17 = this.m10;
                double d18 = this.m11;
                this.m10 = (d10 * d18) + d17;
                this.m11 = (d17 * d) + d18;
                updateState();
                return;
            default:
                e();
                throw null;
        }
    }

    public String toString() {
        return "AffineTransform[[" + a(this.m00) + ", " + a(this.m01) + ", " + a(this.m02) + "], [" + a(this.m10) + ", " + a(this.m11) + ", " + a(this.m12) + "]]";
    }

    public Point2D transform(Point2D point2D, Point2D point2D2) {
        if (point2D2 == null) {
            point2D2 = point2D instanceof Point2D.Double ? new Point2D.Double() : new Point2D.Float();
        }
        double x = point2D.getX();
        double y7 = point2D.getY();
        switch (this.state) {
            case 0:
                point2D2.setLocation(x, y7);
                return point2D2;
            case 1:
                point2D2.setLocation(x + this.m02, y7 + this.m12);
                return point2D2;
            case 2:
                point2D2.setLocation(x * this.m00, y7 * this.m11);
                return point2D2;
            case 3:
                point2D2.setLocation((x * this.m00) + this.m02, (y7 * this.m11) + this.m12);
                return point2D2;
            case 4:
                point2D2.setLocation(y7 * this.m01, x * this.m10);
                return point2D2;
            case 5:
                point2D2.setLocation((y7 * this.m01) + this.m02, (x * this.m10) + this.m12);
                return point2D2;
            case 6:
                point2D2.setLocation((this.m01 * y7) + (this.m00 * x), (y7 * this.m11) + (x * this.m10));
                return point2D2;
            case 7:
                point2D2.setLocation((this.m01 * y7) + (this.m00 * x) + this.m02, (y7 * this.m11) + (x * this.m10) + this.m12);
                return point2D2;
            default:
                e();
                throw null;
        }
    }

    public void transform(double[] dArr, int i10, double[] dArr2, int i11, int i12) {
        int i13 = i10;
        int i14 = i11;
        if (dArr2 == dArr && i14 > i13) {
            int i15 = i12 * 2;
            if (i14 < i13 + i15) {
                System.arraycopy(dArr, i13, dArr2, i14, i15);
                i13 = i14;
            }
        }
        switch (this.state) {
            case 0:
                int i16 = i13;
                if (dArr == dArr2 && i16 == i14) {
                    return;
                }
                System.arraycopy(dArr, i16, dArr2, i14, i12 * 2);
                return;
            case 1:
                int i17 = i13;
                double d = this.m02;
                double d10 = this.m12;
                int i18 = i12;
                while (true) {
                    i18--;
                    if (i18 < 0) {
                        return;
                    }
                    int i19 = i14 + 1;
                    int i20 = i17 + 1;
                    dArr2[i14] = dArr[i17] + d;
                    i14 = i19 + 1;
                    i17 = i20 + 1;
                    dArr2[i19] = dArr[i20] + d10;
                }
                break;
            case 2:
                int i21 = i13;
                double d11 = this.m00;
                double d12 = this.m11;
                int i22 = i12;
                while (true) {
                    i22--;
                    if (i22 < 0) {
                        return;
                    }
                    int i23 = i14 + 1;
                    int i24 = i21 + 1;
                    dArr2[i14] = dArr[i21] * d11;
                    i14 = i23 + 1;
                    i21 = i24 + 1;
                    dArr2[i23] = dArr[i24] * d12;
                }
                break;
            case 3:
                int i25 = i13;
                double d13 = this.m00;
                double d14 = this.m02;
                double d15 = this.m11;
                double d16 = this.m12;
                int i26 = i12;
                while (true) {
                    i26--;
                    if (i26 < 0) {
                        return;
                    }
                    int i27 = i14 + 1;
                    int i28 = i25 + 1;
                    dArr2[i14] = (dArr[i25] * d13) + d14;
                    i14 = i27 + 1;
                    i25 = i28 + 1;
                    dArr2[i27] = (dArr[i28] * d15) + d16;
                }
                break;
            case 4:
                int i29 = i13;
                double d17 = this.m01;
                double d18 = this.m10;
                int i30 = i12;
                while (true) {
                    i30--;
                    if (i30 < 0) {
                        return;
                    }
                    int i31 = i29 + 1;
                    double d19 = dArr[i29];
                    int i32 = i14 + 1;
                    i29 = i31 + 1;
                    dArr2[i14] = dArr[i31] * d17;
                    i14 = i32 + 1;
                    dArr2[i32] = d19 * d18;
                }
                break;
            case 5:
                int i33 = i13;
                double d20 = this.m01;
                double d21 = this.m02;
                double d22 = this.m10;
                double d23 = this.m12;
                int i34 = i12;
                while (true) {
                    i34--;
                    if (i34 < 0) {
                        return;
                    }
                    int i35 = i33 + 1;
                    double d24 = dArr[i33];
                    int i36 = i14 + 1;
                    dArr2[i14] = (dArr[i35] * d20) + d21;
                    i14 = i36 + 1;
                    dArr2[i36] = (d24 * d22) + d23;
                    i33 = i35 + 1;
                }
                break;
            case 6:
                int i37 = i13;
                double d25 = this.m00;
                double d26 = this.m01;
                double d27 = this.m10;
                double d28 = this.m11;
                int i38 = i12;
                while (true) {
                    i38--;
                    if (i38 < 0) {
                        return;
                    }
                    int i39 = i37 + 1;
                    double d29 = dArr[i37];
                    int i40 = i39 + 1;
                    double d30 = dArr[i39];
                    int i41 = i14 + 1;
                    dArr2[i14] = (d26 * d30) + (d25 * d29);
                    i14 = i41 + 1;
                    dArr2[i41] = (d30 * d28) + (d29 * d27);
                    i37 = i40;
                }
                break;
            case 7:
                double d31 = this.m00;
                double d32 = this.m01;
                double d33 = this.m02;
                double d34 = this.m10;
                double d35 = this.m11;
                int i42 = i13;
                double d36 = this.m12;
                int i43 = i42;
                int i44 = i12;
                while (true) {
                    int i45 = i44 - 1;
                    if (i45 < 0) {
                        return;
                    }
                    int i46 = i43 + 1;
                    double d37 = dArr[i43];
                    int i47 = i46 + 1;
                    double d38 = dArr[i46];
                    int i48 = i14 + 1;
                    double d39 = d35;
                    double d40 = d34;
                    double d41 = d33;
                    double d42 = d36;
                    dArr2[i14] = androidx.appcompat.widget.wps.fc.codec.a.c(d32, d38, d31 * d37, d41);
                    i14 = i48 + 1;
                    dArr2[i48] = androidx.appcompat.widget.wps.fc.codec.a.c(d38, d39, d37 * d40, d42);
                    d36 = d42;
                    i44 = i45;
                    i43 = i47;
                    d35 = d39;
                    d34 = d40;
                    d33 = d41;
                    d32 = d32;
                }
                break;
            default:
                e();
                throw null;
        }
    }

    public void transform(double[] dArr, int i10, float[] fArr, int i11, int i12) {
        switch (this.state) {
            case 0:
                int i13 = i10;
                int i14 = i11;
                int i15 = i12;
                while (true) {
                    i15--;
                    if (i15 < 0) {
                        return;
                    }
                    int i16 = i14 + 1;
                    int i17 = i13 + 1;
                    fArr[i14] = (float) dArr[i13];
                    i14 = i16 + 1;
                    i13 = i17 + 1;
                    fArr[i16] = (float) dArr[i17];
                }
                break;
            case 1:
                double d = this.m02;
                double d10 = this.m12;
                int i18 = i10;
                int i19 = i11;
                int i20 = i12;
                while (true) {
                    i20--;
                    if (i20 < 0) {
                        return;
                    }
                    int i21 = i19 + 1;
                    int i22 = i18 + 1;
                    fArr[i19] = (float) (dArr[i18] + d);
                    i19 = i21 + 1;
                    i18 = i22 + 1;
                    fArr[i21] = (float) (dArr[i22] + d10);
                }
                break;
            case 2:
                double d11 = this.m00;
                double d12 = this.m11;
                int i23 = i10;
                int i24 = i11;
                int i25 = i12;
                while (true) {
                    i25--;
                    if (i25 < 0) {
                        return;
                    }
                    int i26 = i24 + 1;
                    int i27 = i23 + 1;
                    fArr[i24] = (float) (dArr[i23] * d11);
                    i24 = i26 + 1;
                    i23 = i27 + 1;
                    fArr[i26] = (float) (dArr[i27] * d12);
                }
                break;
            case 3:
                double d13 = this.m00;
                double d14 = this.m02;
                double d15 = this.m11;
                double d16 = this.m12;
                int i28 = i10;
                int i29 = i11;
                int i30 = i12;
                while (true) {
                    i30--;
                    if (i30 < 0) {
                        return;
                    }
                    int i31 = i29 + 1;
                    int i32 = i28 + 1;
                    fArr[i29] = (float) ((dArr[i28] * d13) + d14);
                    i29 = i31 + 1;
                    i28 = i32 + 1;
                    fArr[i31] = (float) ((dArr[i32] * d15) + d16);
                }
                break;
            case 4:
                double d17 = this.m01;
                double d18 = this.m10;
                int i33 = i10;
                int i34 = i11;
                int i35 = i12;
                while (true) {
                    i35--;
                    if (i35 < 0) {
                        return;
                    }
                    int i36 = i33 + 1;
                    double d19 = dArr[i33];
                    int i37 = i34 + 1;
                    fArr[i34] = (float) (dArr[i36] * d17);
                    i34 = i37 + 1;
                    fArr[i37] = (float) (d19 * d18);
                    i33 = i36 + 1;
                }
                break;
            case 5:
                double d20 = this.m01;
                double d21 = this.m02;
                double d22 = this.m10;
                double d23 = this.m12;
                int i38 = i10;
                int i39 = i11;
                int i40 = i12;
                while (true) {
                    i40--;
                    if (i40 < 0) {
                        return;
                    }
                    int i41 = i38 + 1;
                    double d24 = dArr[i38];
                    int i42 = i39 + 1;
                    fArr[i39] = (float) ((dArr[i41] * d20) + d21);
                    i39 = i42 + 1;
                    fArr[i42] = (float) ((d24 * d22) + d23);
                    i38 = i41 + 1;
                    d20 = d20;
                }
                break;
            case 6:
                double d25 = this.m00;
                double d26 = this.m01;
                double d27 = this.m10;
                double d28 = this.m11;
                int i43 = i10;
                int i44 = i11;
                int i45 = i12;
                while (true) {
                    i45--;
                    if (i45 < 0) {
                        return;
                    }
                    int i46 = i43 + 1;
                    double d29 = dArr[i43];
                    i43 = i46 + 1;
                    double d30 = dArr[i46];
                    int i47 = i44 + 1;
                    fArr[i44] = (float) ((d26 * d30) + (d25 * d29));
                    i44 = i47 + 1;
                    fArr[i47] = (float) ((d30 * d28) + (d29 * d27));
                    d25 = d25;
                }
                break;
            case 7:
                double d31 = this.m00;
                double d32 = this.m01;
                double d33 = this.m02;
                double d34 = this.m10;
                double d35 = this.m11;
                double d36 = this.m12;
                int i48 = i10;
                int i49 = i11;
                int i50 = i12;
                while (true) {
                    int i51 = i50 - 1;
                    if (i51 < 0) {
                        return;
                    }
                    int i52 = i48 + 1;
                    double d37 = dArr[i48];
                    int i53 = i52 + 1;
                    double d38 = dArr[i52];
                    int i54 = i49 + 1;
                    double d39 = d36;
                    double d40 = d35;
                    double d41 = d34;
                    fArr[i49] = (float) androidx.appcompat.widget.wps.fc.codec.a.c(d32, d38, d31 * d37, d33);
                    fArr[i54] = (float) androidx.appcompat.widget.wps.fc.codec.a.c(d38, d40, d37 * d41, d39);
                    i49 = i54 + 1;
                    i50 = i51;
                    i48 = i53;
                    d36 = d39;
                    d35 = d40;
                    d34 = d41;
                }
                break;
            default:
                e();
                throw null;
        }
    }

    public void transform(float[] fArr, int i10, double[] dArr, int i11, int i12) {
        switch (this.state) {
            case 0:
                int i13 = i10;
                int i14 = i11;
                int i15 = i12;
                while (true) {
                    i15--;
                    if (i15 < 0) {
                        return;
                    }
                    int i16 = i14 + 1;
                    int i17 = i13 + 1;
                    dArr[i14] = fArr[i13];
                    i14 = i16 + 1;
                    i13 = i17 + 1;
                    dArr[i16] = fArr[i17];
                }
                break;
            case 1:
                double d = this.m02;
                double d10 = this.m12;
                int i18 = i10;
                int i19 = i11;
                int i20 = i12;
                while (true) {
                    i20--;
                    if (i20 < 0) {
                        return;
                    }
                    int i21 = i19 + 1;
                    int i22 = i18 + 1;
                    dArr[i19] = ((double) fArr[i18]) + d;
                    i19 = i21 + 1;
                    i18 = i22 + 1;
                    dArr[i21] = ((double) fArr[i22]) + d10;
                }
                break;
            case 2:
                double d11 = this.m00;
                double d12 = this.m11;
                int i23 = i10;
                int i24 = i11;
                int i25 = i12;
                while (true) {
                    i25--;
                    if (i25 < 0) {
                        return;
                    }
                    int i26 = i24 + 1;
                    int i27 = i23 + 1;
                    dArr[i24] = ((double) fArr[i23]) * d11;
                    i24 = i26 + 1;
                    i23 = i27 + 1;
                    dArr[i26] = ((double) fArr[i27]) * d12;
                }
                break;
            case 3:
                double d13 = this.m00;
                double d14 = this.m02;
                double d15 = this.m11;
                double d16 = this.m12;
                int i28 = i10;
                int i29 = i11;
                int i30 = i12;
                while (true) {
                    i30--;
                    if (i30 < 0) {
                        return;
                    }
                    int i31 = i29 + 1;
                    int i32 = i28 + 1;
                    dArr[i29] = (((double) fArr[i28]) * d13) + d14;
                    i29 = i31 + 1;
                    i28 = i32 + 1;
                    dArr[i31] = (((double) fArr[i32]) * d15) + d16;
                }
                break;
            case 4:
                double d17 = this.m01;
                double d18 = this.m10;
                int i33 = i10;
                int i34 = i11;
                int i35 = i12;
                while (true) {
                    i35--;
                    if (i35 < 0) {
                        return;
                    }
                    int i36 = i33 + 1;
                    double d19 = fArr[i33];
                    int i37 = i34 + 1;
                    dArr[i34] = ((double) fArr[i36]) * d17;
                    i34 = i37 + 1;
                    dArr[i37] = d19 * d18;
                    i33 = i36 + 1;
                }
                break;
            case 5:
                double d20 = this.m01;
                double d21 = this.m02;
                double d22 = this.m10;
                double d23 = this.m12;
                int i38 = i10;
                int i39 = i11;
                int i40 = i12;
                while (true) {
                    int i41 = i40 - 1;
                    if (i41 < 0) {
                        return;
                    }
                    int i42 = i38 + 1;
                    double d24 = fArr[i38];
                    int i43 = i39 + 1;
                    dArr[i39] = (((double) fArr[i42]) * d20) + d21;
                    i39 = i43 + 1;
                    dArr[i43] = (d24 * d22) + d23;
                    i40 = i41;
                    i38 = i42 + 1;
                }
                break;
            case 6:
                double d25 = this.m00;
                double d26 = this.m01;
                double d27 = this.m10;
                double d28 = this.m11;
                int i44 = i10;
                int i45 = i11;
                int i46 = i12;
                while (true) {
                    int i47 = i46 - 1;
                    if (i47 < 0) {
                        return;
                    }
                    int i48 = i44 + 1;
                    double d29 = fArr[i44];
                    i44 = i48 + 1;
                    double d30 = fArr[i48];
                    int i49 = i45 + 1;
                    dArr[i45] = (d26 * d30) + (d25 * d29);
                    i45 = i49 + 1;
                    dArr[i49] = (d30 * d28) + (d29 * d27);
                    i46 = i47;
                }
                break;
            case 7:
                double d31 = this.m00;
                double d32 = this.m01;
                double d33 = this.m02;
                double d34 = this.m10;
                double d35 = this.m11;
                double d36 = this.m12;
                int i50 = i10;
                int i51 = i11;
                int i52 = i12;
                while (true) {
                    int i53 = i52 - 1;
                    if (i53 < 0) {
                        return;
                    }
                    int i54 = i50 + 1;
                    double d37 = d34;
                    double d38 = fArr[i50];
                    int i55 = i54 + 1;
                    double d39 = fArr[i54];
                    int i56 = i51 + 1;
                    double d40 = d36;
                    double d41 = d35;
                    dArr[i51] = androidx.appcompat.widget.wps.fc.codec.a.c(d32, d39, d31 * d38, d33);
                    dArr[i56] = androidx.appcompat.widget.wps.fc.codec.a.c(d39, d41, d38 * d37, d40);
                    i51 = i56 + 1;
                    i52 = i53;
                    i50 = i55;
                    d36 = d40;
                    d35 = d41;
                    d34 = d37;
                }
                break;
            default:
                e();
                throw null;
        }
    }

    public void transform(float[] fArr, int i10, float[] fArr2, int i11, int i12) {
        float[] fArr3 = fArr;
        int i13 = i10;
        int i14 = i11;
        if (fArr2 == fArr3 && i14 > i13) {
            int i15 = i12 * 2;
            if (i14 < i13 + i15) {
                System.arraycopy(fArr3, i13, fArr2, i14, i15);
                i13 = i14;
            }
        }
        switch (this.state) {
            case 0:
                if (fArr3 == fArr2 && i13 == i14) {
                    return;
                }
                System.arraycopy(fArr3, i13, fArr2, i14, i12 * 2);
                return;
            case 1:
                int i16 = i13;
                double d = this.m02;
                double d10 = this.m12;
                int i17 = i12;
                while (true) {
                    i17--;
                    if (i17 < 0) {
                        return;
                    }
                    int i18 = i14 + 1;
                    int i19 = i16 + 1;
                    fArr2[i14] = (float) (((double) fArr3[i16]) + d);
                    i14 = i18 + 1;
                    i16 = i19 + 1;
                    fArr2[i18] = (float) (((double) fArr3[i19]) + d10);
                }
                break;
            case 2:
                int i20 = i13;
                double d11 = this.m00;
                double d12 = this.m11;
                int i21 = i12;
                while (true) {
                    i21--;
                    if (i21 < 0) {
                        return;
                    }
                    int i22 = i14 + 1;
                    int i23 = i20 + 1;
                    fArr2[i14] = (float) (((double) fArr3[i20]) * d11);
                    i14 = i22 + 1;
                    i20 = i23 + 1;
                    fArr2[i22] = (float) (((double) fArr3[i23]) * d12);
                }
                break;
            case 3:
                int i24 = i13;
                double d13 = this.m00;
                double d14 = this.m02;
                double d15 = this.m11;
                double d16 = this.m12;
                int i25 = i12;
                while (true) {
                    i25--;
                    if (i25 < 0) {
                        return;
                    }
                    int i26 = i14 + 1;
                    int i27 = i24 + 1;
                    double d17 = d16;
                    fArr2[i14] = (float) ((((double) fArr3[i24]) * d13) + d14);
                    i14 = i26 + 1;
                    i24 = i27 + 1;
                    fArr2[i26] = (float) ((((double) fArr3[i27]) * d15) + d17);
                    d16 = d17;
                }
                break;
            case 4:
                int i28 = i13;
                double d18 = this.m01;
                double d19 = this.m10;
                int i29 = i12;
                while (true) {
                    i29--;
                    if (i29 < 0) {
                        return;
                    }
                    int i30 = i28 + 1;
                    double d20 = fArr3[i28];
                    int i31 = i14 + 1;
                    fArr2[i14] = (float) (((double) fArr3[i30]) * d18);
                    i14 = i31 + 1;
                    fArr2[i31] = (float) (d20 * d19);
                    i28 = i30 + 1;
                }
                break;
            case 5:
                int i32 = i13;
                double d21 = this.m01;
                double d22 = this.m02;
                double d23 = this.m10;
                double d24 = this.m12;
                int i33 = i12;
                while (true) {
                    i33--;
                    if (i33 < 0) {
                        return;
                    }
                    int i34 = i32 + 1;
                    double d25 = fArr3[i32];
                    int i35 = i14 + 1;
                    double d26 = d24;
                    fArr2[i14] = (float) ((((double) fArr3[i34]) * d21) + d22);
                    i14 = i35 + 1;
                    fArr2[i35] = (float) ((d25 * d23) + d26);
                    i32 = i34 + 1;
                    d24 = d26;
                }
                break;
            case 6:
                int i36 = i13;
                double d27 = this.m00;
                double d28 = this.m01;
                double d29 = this.m10;
                double d30 = this.m11;
                int i37 = i12;
                while (true) {
                    i37--;
                    if (i37 < 0) {
                        return;
                    }
                    int i38 = i36 + 1;
                    double d31 = fArr[i36];
                    int i39 = i38 + 1;
                    double d32 = d30;
                    double d33 = fArr[i38];
                    int i40 = i14 + 1;
                    fArr2[i14] = (float) ((d28 * d33) + (d27 * d31));
                    i14 = i40 + 1;
                    fArr2[i40] = (float) ((d33 * d32) + (d31 * d29));
                    i36 = i39;
                    d30 = d32;
                    d27 = d27;
                }
                break;
            case 7:
                double d34 = this.m00;
                double d35 = this.m01;
                double d36 = this.m02;
                double d37 = this.m10;
                double d38 = this.m11;
                int i41 = i13;
                double d39 = this.m12;
                int i42 = i41;
                int i43 = i12;
                while (true) {
                    int i44 = i43 - 1;
                    if (i44 < 0) {
                        return;
                    }
                    int i45 = i42 + 1;
                    double d40 = d39;
                    double d41 = fArr3[i42];
                    int i46 = i45 + 1;
                    double d42 = fArr3[i45];
                    int i47 = i14 + 1;
                    double d43 = d38;
                    double d44 = d37;
                    double d45 = d36;
                    fArr2[i14] = (float) androidx.appcompat.widget.wps.fc.codec.a.c(d35, d42, d34 * d41, d45);
                    i14 = i47 + 1;
                    fArr2[i47] = (float) androidx.appcompat.widget.wps.fc.codec.a.c(d42, d43, d41 * d44, d40);
                    fArr3 = fArr;
                    d39 = d40;
                    i43 = i44;
                    i42 = i46;
                    d38 = d43;
                    d37 = d44;
                    d36 = d45;
                    d35 = d35;
                }
                break;
            default:
                e();
                throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void transform(Point2D[] point2DArr, int i10, Point2D[] point2DArr2, int i11, int i12) {
        double d;
        double d10;
        double d11;
        double d12;
        double d13;
        int i13 = this.state;
        int i14 = i10;
        int i15 = i11;
        int i16 = i12;
        while (true) {
            i16--;
            if (i16 >= 0) {
                int i17 = i14 + 1;
                Point2D point2D = point2DArr[i14];
                double x = point2D.getX();
                double y7 = point2D.getY();
                int i18 = i15 + 1;
                Point2D point2D2 = point2DArr2[i15];
                if (point2D2 == null) {
                    point2D2 = point2D instanceof Point2D.Double ? new Point2D.Double() : new Point2D.Float();
                    point2DArr2[i18 - 1] = point2D2;
                }
                switch (i13) {
                    case 0:
                        point2D2.setLocation(x, y7);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 1:
                        x += this.m02;
                        y7 += this.m12;
                        point2D2.setLocation(x, y7);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 2:
                        x *= this.m00;
                        y7 *= this.m11;
                        point2D2.setLocation(x, y7);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 3:
                        x = (x * this.m00) + this.m02;
                        y7 *= this.m11;
                        y7 += this.m12;
                        point2D2.setLocation(x, y7);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 4:
                        d = y7 * this.m01;
                        d10 = x * this.m10;
                        point2D2.setLocation(d, d10);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 5:
                        d = (y7 * this.m01) + this.m02;
                        d10 = (x * this.m10) + this.m12;
                        point2D2.setLocation(d, d10);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 6:
                        d11 = (this.m01 * y7) + (this.m00 * x);
                        d12 = x * this.m10;
                        d13 = y7 * this.m11;
                        point2D2.setLocation(d11, d13 + d12);
                        i14 = i17;
                        i15 = i18;
                        break;
                    case 7:
                        d11 = (this.m01 * y7) + (this.m00 * x) + this.m02;
                        d13 = (y7 * this.m11) + (x * this.m10);
                        d12 = this.m12;
                        point2D2.setLocation(d11, d13 + d12);
                        i14 = i17;
                        i15 = i18;
                        break;
                    default:
                        e();
                        throw null;
                }
            } else {
                return;
            }
        }
    }

    public void translate(double d, double d10) {
        switch (this.state) {
            case 0:
                this.m02 = d;
                this.m12 = d10;
                if (d == 0.0d && d10 == 0.0d) {
                    return;
                }
                this.state = 1;
                this.f2540a = 1;
                return;
            case 1:
                double d11 = d + this.m02;
                this.m02 = d11;
                double d12 = d10 + this.m12;
                this.m12 = d12;
                if (d11 == 0.0d && d12 == 0.0d) {
                    this.state = 0;
                    this.f2540a = 0;
                    return;
                }
                return;
            case 2:
                double d13 = d * this.m00;
                this.m02 = d13;
                double d14 = d10 * this.m11;
                this.m12 = d14;
                if (d13 == 0.0d && d14 == 0.0d) {
                    return;
                }
                this.state = 3;
                this.f2540a |= 1;
                return;
            case 3:
                double d15 = (d * this.m00) + this.m02;
                this.m02 = d15;
                double d16 = (d10 * this.m11) + this.m12;
                this.m12 = d16;
                if (d15 == 0.0d && d16 == 0.0d) {
                    this.state = 2;
                    int i10 = this.f2540a;
                    if (i10 != -1) {
                        this.f2540a = i10 - 1;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                double d17 = d10 * this.m01;
                this.m02 = d17;
                double d18 = d * this.m10;
                this.m12 = d18;
                if (d17 == 0.0d && d18 == 0.0d) {
                    return;
                }
                this.state = 5;
                this.f2540a |= 1;
                return;
            case 5:
                double d19 = (d10 * this.m01) + this.m02;
                this.m02 = d19;
                double d20 = (d * this.m10) + this.m12;
                this.m12 = d20;
                if (d19 == 0.0d && d20 == 0.0d) {
                    this.state = 4;
                    int i11 = this.f2540a;
                    if (i11 != -1) {
                        this.f2540a = i11 - 1;
                        return;
                    }
                    return;
                }
                return;
            case 6:
                double d21 = (this.m01 * d10) + (this.m00 * d);
                this.m02 = d21;
                double d22 = (d10 * this.m11) + (d * this.m10);
                this.m12 = d22;
                if (d21 == 0.0d && d22 == 0.0d) {
                    return;
                }
                this.state = 7;
                this.f2540a |= 1;
                return;
            case 7:
                double d23 = (this.m01 * d10) + (this.m00 * d) + this.m02;
                this.m02 = d23;
                double d24 = (d10 * this.m11) + (d * this.m10) + this.m12;
                this.m12 = d24;
                if (d23 == 0.0d && d24 == 0.0d) {
                    this.state = 6;
                    int i12 = this.f2540a;
                    if (i12 != -1) {
                        this.f2540a = i12 - 1;
                        return;
                    }
                    return;
                }
                return;
            default:
                e();
                throw null;
        }
    }

    public void updateState() {
        int i10;
        if (this.m01 == 0.0d && this.m10 == 0.0d) {
            if (this.m00 == 1.0d && this.m11 == 1.0d) {
                int i11 = (this.m02 == 0.0d && this.m12 == 0.0d) ? 0 : 1;
                this.state = i11;
                this.f2540a = i11;
                return;
            }
            i10 = (this.m02 == 0.0d && this.m12 == 0.0d) ? 2 : 3;
        } else if (this.m00 == 0.0d && this.m11 == 0.0d) {
            i10 = (this.m02 == 0.0d && this.m12 == 0.0d) ? 4 : 5;
        } else {
            i10 = (this.m02 == 0.0d && this.m12 == 0.0d) ? 6 : 7;
        }
        this.state = i10;
        this.f2540a = -1;
    }
}
