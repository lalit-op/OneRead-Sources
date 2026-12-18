package androidx.appcompat.widget.wps.java.awt.geom;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes.dex */
public abstract class Path2D implements androidx.appcompat.widget.wps.java.awt.b, Cloneable {
    static final int EXPAND_MAX = 500;
    static final int INIT_SIZE = 20;
    public static final int WIND_EVEN_ODD = 0;
    public static final int WIND_NON_ZERO = 1;
    transient int numCoords;
    transient int numTypes;
    transient byte[] pointTypes;
    transient int windingRule;

    public static class Double extends Path2D implements Serializable {
        private static final long serialVersionUID = 1826762518450014216L;
        transient double[] doubleCoords;

        public static class a extends a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final double[] f2553e;

            public a(Double r3) {
                super(r3);
                this.f2553e = r3.doubleCoords;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int a(double[] dArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    System.arraycopy(this.f2553e, this.f2560b, dArr, 0, i10);
                }
                return b10;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int b(float[] fArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        fArr[i11] = (float) this.f2553e[this.f2560b + i11];
                    }
                }
                return b10;
            }
        }

        public static class b extends a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final double[] f2554e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final AffineTransform f2555f;

            public b(Double r3, AffineTransform affineTransform) {
                super(r3);
                this.f2554e = r3.doubleCoords;
                this.f2555f = affineTransform;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int a(double[] dArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    this.f2555f.transform(this.f2554e, this.f2560b, dArr, 0, i10 / 2);
                }
                return b10;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int b(float[] fArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    this.f2555f.transform(this.f2554e, this.f2560b, fArr, 0, i10 / 2);
                }
                return b10;
            }
        }

        public Double() {
            this(1, 20);
        }

        public Double(int i10) {
            this(i10, 20);
        }

        public Double(int i10, int i11) {
            super(i10, i11);
            this.doubleCoords = new double[i11 * 2];
        }

        public Double(androidx.appcompat.widget.wps.java.awt.b bVar) {
            this(bVar, (AffineTransform) null);
        }

        public Double(androidx.appcompat.widget.wps.java.awt.b bVar, AffineTransform affineTransform) {
            if (!(bVar instanceof Path2D)) {
                q pathIterator = bVar.getPathIterator(affineTransform);
                setWindingRule(pathIterator.c());
                this.pointTypes = new byte[20];
                this.doubleCoords = new double[40];
                append(pathIterator, false);
                return;
            }
            Path2D path2D = (Path2D) bVar;
            setWindingRule(path2D.windingRule);
            this.numTypes = path2D.numTypes;
            byte[] bArr = path2D.pointTypes;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, length));
            this.pointTypes = bArr2;
            this.numCoords = path2D.numCoords;
            this.doubleCoords = path2D.cloneCoordsDouble(affineTransform);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            super.readObject(objectInputStream, true);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            super.writeObject(objectOutputStream, true);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public void append(double d, double d10) {
            double[] dArr = this.doubleCoords;
            int i10 = this.numCoords;
            int i11 = i10 + 1;
            dArr[i10] = d;
            this.numCoords = i11 + 1;
            dArr[i11] = d10;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public void append(float f10, float f11) {
            double[] dArr = this.doubleCoords;
            int i10 = this.numCoords;
            int i11 = i10 + 1;
            dArr[i10] = f10;
            this.numCoords = i11 + 1;
            dArr[i11] = f11;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0080  */
        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final void append(q qVar, boolean z10) {
            int i10;
            int i11;
            double[] dArr = new double[6];
            boolean z11 = z10;
            while (!qVar.isDone()) {
                int iA = qVar.a(dArr);
                if (iA != 0) {
                    if (iA == 1) {
                        lineTo(dArr[0], dArr[1]);
                    } else if (iA == 2) {
                        quadTo(dArr[0], dArr[1], dArr[2], dArr[3]);
                    } else if (iA == 3) {
                        curveTo(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5]);
                    } else if (iA == 4) {
                        closePath();
                    }
                } else if (!z11 || (i10 = this.numTypes) < 1 || (i11 = this.numCoords) < 1) {
                    moveTo(dArr[0], dArr[1]);
                } else if (this.pointTypes[i10 - 1] != 4) {
                    double[] dArr2 = this.doubleCoords;
                    if (dArr2[i11 - 2] != dArr[0] || dArr2[i11 - 1] != dArr[1]) {
                        lineTo(dArr[0], dArr[1]);
                    }
                } else {
                    lineTo(dArr[0], dArr[1]);
                }
                qVar.next();
                z11 = false;
            }
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final Object clone() {
            return new Double(this);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public double[] cloneCoordsDouble(AffineTransform affineTransform) {
            if (affineTransform != null) {
                double[] dArr = this.doubleCoords;
                double[] dArr2 = new double[dArr.length];
                affineTransform.transform(dArr, 0, dArr2, 0, this.numCoords / 2);
                return dArr2;
            }
            double[] dArr3 = this.doubleCoords;
            int length = dArr3.length;
            double[] dArr4 = new double[length];
            System.arraycopy(dArr3, 0, dArr4, 0, Math.min(dArr3.length, length));
            return dArr4;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public float[] cloneCoordsFloat(AffineTransform affineTransform) {
            double[] dArr = this.doubleCoords;
            float[] fArr = new float[dArr.length];
            if (affineTransform == null) {
                for (int i10 = 0; i10 < this.numCoords; i10++) {
                    fArr[i10] = (float) this.doubleCoords[i10];
                }
            } else {
                affineTransform.transform(dArr, 0, fArr, 0, this.numCoords / 2);
            }
            return fArr;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void curveTo(double d, double d10, double d11, double d12, double d13, double d14) {
            needRoom(true, 6);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 3;
            double[] dArr = this.doubleCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            dArr[i11] = d;
            int i13 = i12 + 1;
            dArr[i12] = d10;
            int i14 = i13 + 1;
            dArr[i13] = d11;
            int i15 = i14 + 1;
            dArr[i14] = d12;
            int i16 = i15 + 1;
            dArr[i15] = d13;
            this.numCoords = i16 + 1;
            dArr[i16] = d14;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public final synchronized Rectangle2D getBounds2D() {
            double d;
            double d10;
            double d11;
            double d12;
            int i10 = this.numCoords;
            if (i10 > 0) {
                double[] dArr = this.doubleCoords;
                int i11 = i10 - 1;
                d = dArr[i11];
                int i12 = i11 - 1;
                double d13 = dArr[i12];
                double d14 = d13;
                double d15 = d;
                while (i12 > 0) {
                    double[] dArr2 = this.doubleCoords;
                    int i13 = i12 - 1;
                    double d16 = dArr2[i13];
                    i12 = i13 - 1;
                    double d17 = dArr2[i12];
                    if (d17 < d14) {
                        d14 = d17;
                    }
                    if (d16 < d15) {
                        d15 = d16;
                    }
                    if (d17 > d13) {
                        d13 = d17;
                    }
                    if (d16 > d) {
                        d = d16;
                    }
                }
                d10 = d14;
                d11 = d15;
                d12 = d13;
            } else {
                d = 0.0d;
                d10 = 0.0d;
                d11 = 0.0d;
                d12 = 0.0d;
            }
            return new Rectangle2D.Double(d10, d11, d12 - d10, d - d11);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public q getPathIterator(AffineTransform affineTransform) {
            return affineTransform == null ? new a(this) : new b(this, affineTransform);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public Point2D getPoint(int i10) {
            double[] dArr = this.doubleCoords;
            return new Point2D.Double(dArr[i10], dArr[i10 + 1]);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void lineTo(double d, double d10) {
            needRoom(true, 2);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 1;
            double[] dArr = this.doubleCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            dArr[i11] = d;
            this.numCoords = i12 + 1;
            dArr[i12] = d10;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void moveTo(double d, double d10) {
            int i10 = this.numTypes;
            if (i10 <= 0 || this.pointTypes[i10 - 1] != 0) {
                needRoom(false, 2);
                byte[] bArr = this.pointTypes;
                int i11 = this.numTypes;
                this.numTypes = i11 + 1;
                bArr[i11] = 0;
                double[] dArr = this.doubleCoords;
                int i12 = this.numCoords;
                int i13 = i12 + 1;
                dArr[i12] = d;
                this.numCoords = i13 + 1;
                dArr[i13] = d10;
            } else {
                double[] dArr2 = this.doubleCoords;
                int i14 = this.numCoords;
                dArr2[i14 - 2] = d;
                dArr2[i14 - 1] = d10;
            }
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public void needRoom(boolean z10, int i10) {
            int i11 = this.numTypes;
            byte[] bArr = this.pointTypes;
            int length = bArr.length;
            if (i11 >= length) {
                int i12 = Path2D.EXPAND_MAX;
                if (length <= Path2D.EXPAND_MAX) {
                    i12 = length;
                }
                int i13 = length + i12;
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i13));
                this.pointTypes = bArr2;
            }
            double[] dArr = this.doubleCoords;
            int length2 = dArr.length;
            if (this.numCoords + i10 > length2) {
                int i14 = length2 <= 1000 ? length2 : 1000;
                if (i14 >= i10) {
                    i10 = i14;
                }
                int i15 = length2 + i10;
                double[] dArr2 = new double[i15];
                System.arraycopy(dArr, 0, dArr2, 0, Math.min(dArr.length, i15));
                this.doubleCoords = dArr2;
            }
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public int pointCrossings(double d, double d10) {
            double[] dArr = this.doubleCoords;
            double d11 = dArr[0];
            double d12 = dArr[1];
            return 0;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void quadTo(double d, double d10, double d11, double d12) {
            needRoom(true, 4);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 2;
            double[] dArr = this.doubleCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            dArr[i11] = d;
            int i13 = i12 + 1;
            dArr[i12] = d10;
            int i14 = i13 + 1;
            dArr[i13] = d11;
            this.numCoords = i14 + 1;
            dArr[i14] = d12;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public int rectCrossings(double d, double d10, double d11, double d12) {
            double[] dArr = this.doubleCoords;
            double d13 = dArr[0];
            double d14 = dArr[1];
            return 0;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final void transform(AffineTransform affineTransform) {
            double[] dArr = this.doubleCoords;
            affineTransform.transform(dArr, 0, dArr, 0, this.numCoords / 2);
        }
    }

    public static class Float extends Path2D implements Serializable {
        private static final long serialVersionUID = 6990832515060788886L;
        transient float[] floatCoords;

        public static class a extends a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final float[] f2556e;

            public a(Float r3) {
                super(r3);
                this.f2556e = r3.floatCoords;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int a(double[] dArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        dArr[i11] = this.f2556e[this.f2560b + i11];
                    }
                }
                return b10;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int b(float[] fArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    System.arraycopy(this.f2556e, this.f2560b, fArr, 0, i10);
                }
                return b10;
            }
        }

        public static class b extends a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final float[] f2557e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final AffineTransform f2558f;

            public b(Float r3, AffineTransform affineTransform) {
                super(r3);
                this.f2557e = r3.floatCoords;
                this.f2558f = affineTransform;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int a(double[] dArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    this.f2558f.transform(this.f2557e, this.f2560b, dArr, 0, i10 / 2);
                }
                return b10;
            }

            @Override // androidx.appcompat.widget.wps.java.awt.geom.q
            public final int b(float[] fArr) {
                byte b10 = this.f2561c.pointTypes[this.f2559a];
                int i10 = a.d[b10];
                if (i10 > 0) {
                    this.f2558f.transform(this.f2557e, this.f2560b, fArr, 0, i10 / 2);
                }
                return b10;
            }
        }

        public Float() {
            this(1, 20);
        }

        public Float(int i10) {
            this(i10, 20);
        }

        public Float(int i10, int i11) {
            super(i10, i11);
            this.floatCoords = new float[i11 * 2];
        }

        public Float(androidx.appcompat.widget.wps.java.awt.b bVar) {
            this(bVar, (AffineTransform) null);
        }

        public Float(androidx.appcompat.widget.wps.java.awt.b bVar, AffineTransform affineTransform) {
            if (!(bVar instanceof Path2D)) {
                q pathIterator = bVar.getPathIterator(affineTransform);
                setWindingRule(pathIterator.c());
                this.pointTypes = new byte[20];
                this.floatCoords = new float[40];
                append(pathIterator, false);
                return;
            }
            Path2D path2D = (Path2D) bVar;
            setWindingRule(path2D.windingRule);
            this.numTypes = path2D.numTypes;
            byte[] bArr = path2D.pointTypes;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, length));
            this.pointTypes = bArr2;
            this.numCoords = path2D.numCoords;
            this.floatCoords = path2D.cloneCoordsFloat(affineTransform);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            super.readObject(objectInputStream, false);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            super.writeObject(objectOutputStream, false);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public void append(double d, double d10) {
            float[] fArr = this.floatCoords;
            int i10 = this.numCoords;
            int i11 = i10 + 1;
            fArr[i10] = (float) d;
            this.numCoords = i11 + 1;
            fArr[i11] = (float) d10;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public void append(float f10, float f11) {
            float[] fArr = this.floatCoords;
            int i10 = this.numCoords;
            int i11 = i10 + 1;
            fArr[i10] = f10;
            this.numCoords = i11 + 1;
            fArr[i11] = f11;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0069  */
        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final void append(q qVar, boolean z10) {
            int i10;
            int i11;
            float[] fArr = new float[6];
            while (!qVar.isDone()) {
                int iB = qVar.b(fArr);
                if (iB != 0) {
                    if (iB == 1) {
                        lineTo(fArr[0], fArr[1]);
                    } else if (iB == 2) {
                        quadTo(fArr[0], fArr[1], fArr[2], fArr[3]);
                    } else if (iB == 3) {
                        curveTo(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]);
                    } else if (iB == 4) {
                        closePath();
                    }
                } else if (!z10 || (i10 = this.numTypes) < 1 || (i11 = this.numCoords) < 1) {
                    moveTo(fArr[0], fArr[1]);
                } else if (this.pointTypes[i10 - 1] != 4) {
                    float[] fArr2 = this.floatCoords;
                    if (fArr2[i11 - 2] != fArr[0] || fArr2[i11 - 1] != fArr[1]) {
                        lineTo(fArr[0], fArr[1]);
                    }
                } else {
                    lineTo(fArr[0], fArr[1]);
                }
                qVar.next();
                z10 = false;
            }
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final Object clone() {
            return new Float(this);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public double[] cloneCoordsDouble(AffineTransform affineTransform) {
            float[] fArr = this.floatCoords;
            double[] dArr = new double[fArr.length];
            if (affineTransform == null) {
                for (int i10 = 0; i10 < this.numCoords; i10++) {
                    dArr[i10] = this.floatCoords[i10];
                }
            } else {
                affineTransform.transform(fArr, 0, dArr, 0, this.numCoords / 2);
            }
            return dArr;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public float[] cloneCoordsFloat(AffineTransform affineTransform) {
            if (affineTransform != null) {
                float[] fArr = this.floatCoords;
                float[] fArr2 = new float[fArr.length];
                affineTransform.transform(fArr, 0, fArr2, 0, this.numCoords / 2);
                return fArr2;
            }
            float[] fArr3 = this.floatCoords;
            int length = fArr3.length;
            float[] fArr4 = new float[length];
            System.arraycopy(fArr3, 0, fArr4, 0, Math.min(fArr3.length, length));
            return fArr4;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void curveTo(double d, double d10, double d11, double d12, double d13, double d14) {
            needRoom(true, 6);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 3;
            float[] fArr = this.floatCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            fArr[i11] = (float) d;
            int i13 = i12 + 1;
            fArr[i12] = (float) d10;
            int i14 = i13 + 1;
            fArr[i13] = (float) d11;
            int i15 = i14 + 1;
            fArr[i14] = (float) d12;
            int i16 = i15 + 1;
            fArr[i15] = (float) d13;
            this.numCoords = i16 + 1;
            fArr[i16] = (float) d14;
        }

        public final synchronized void curveTo(float f10, float f11, float f12, float f13, float f14, float f15) {
            needRoom(true, 6);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 3;
            float[] fArr = this.floatCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            fArr[i11] = f10;
            int i13 = i12 + 1;
            fArr[i12] = f11;
            int i14 = i13 + 1;
            fArr[i13] = f12;
            int i15 = i14 + 1;
            fArr[i14] = f13;
            int i16 = i15 + 1;
            fArr[i15] = f14;
            this.numCoords = i16 + 1;
            fArr[i16] = f15;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public final synchronized Rectangle2D getBounds2D() {
            float f10;
            float f11;
            float f12;
            float f13;
            int i10 = this.numCoords;
            if (i10 > 0) {
                float[] fArr = this.floatCoords;
                int i11 = i10 - 1;
                float f14 = fArr[i11];
                int i12 = i11 - 1;
                f10 = fArr[i12];
                f12 = f14;
                f13 = f12;
                f11 = f10;
                while (i12 > 0) {
                    float[] fArr2 = this.floatCoords;
                    int i13 = i12 - 1;
                    float f15 = fArr2[i13];
                    i12 = i13 - 1;
                    float f16 = fArr2[i12];
                    if (f16 < f11) {
                        f11 = f16;
                    }
                    if (f15 < f13) {
                        f13 = f15;
                    }
                    if (f16 > f10) {
                        f10 = f16;
                    }
                    if (f15 > f12) {
                        f12 = f15;
                    }
                }
            } else {
                f10 = 0.0f;
                f11 = 0.0f;
                f12 = 0.0f;
                f13 = 0.0f;
            }
            return new Rectangle2D.Float(f11, f13, f10 - f11, f12 - f13);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public q getPathIterator(AffineTransform affineTransform) {
            return affineTransform == null ? new a(this) : new b(this, affineTransform);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public Point2D getPoint(int i10) {
            float[] fArr = this.floatCoords;
            return new Point2D.Float(fArr[i10], fArr[i10 + 1]);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void lineTo(double d, double d10) {
            needRoom(true, 2);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 1;
            float[] fArr = this.floatCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            fArr[i11] = (float) d;
            this.numCoords = i12 + 1;
            fArr[i12] = (float) d10;
        }

        public final synchronized void lineTo(float f10, float f11) {
            needRoom(true, 2);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 1;
            float[] fArr = this.floatCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            fArr[i11] = f10;
            this.numCoords = i12 + 1;
            fArr[i12] = f11;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void moveTo(double d, double d10) {
            int i10 = this.numTypes;
            if (i10 <= 0 || this.pointTypes[i10 - 1] != 0) {
                needRoom(false, 2);
                byte[] bArr = this.pointTypes;
                int i11 = this.numTypes;
                this.numTypes = i11 + 1;
                bArr[i11] = 0;
                float[] fArr = this.floatCoords;
                int i12 = this.numCoords;
                int i13 = i12 + 1;
                fArr[i12] = (float) d;
                this.numCoords = i13 + 1;
                fArr[i13] = (float) d10;
            } else {
                float[] fArr2 = this.floatCoords;
                int i14 = this.numCoords;
                fArr2[i14 - 2] = (float) d;
                fArr2[i14 - 1] = (float) d10;
            }
        }

        public final synchronized void moveTo(float f10, float f11) {
            int i10 = this.numTypes;
            if (i10 <= 0 || this.pointTypes[i10 - 1] != 0) {
                needRoom(false, 2);
                byte[] bArr = this.pointTypes;
                int i11 = this.numTypes;
                this.numTypes = i11 + 1;
                bArr[i11] = 0;
                float[] fArr = this.floatCoords;
                int i12 = this.numCoords;
                int i13 = i12 + 1;
                fArr[i12] = f10;
                this.numCoords = i13 + 1;
                fArr[i13] = f11;
            } else {
                float[] fArr2 = this.floatCoords;
                int i14 = this.numCoords;
                fArr2[i14 - 2] = f10;
                fArr2[i14 - 1] = f11;
            }
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public void needRoom(boolean z10, int i10) {
            int i11 = this.numTypes;
            byte[] bArr = this.pointTypes;
            int length = bArr.length;
            if (i11 >= length) {
                int i12 = Path2D.EXPAND_MAX;
                if (length <= Path2D.EXPAND_MAX) {
                    i12 = length;
                }
                int i13 = length + i12;
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i13));
                this.pointTypes = bArr2;
            }
            float[] fArr = this.floatCoords;
            int length2 = fArr.length;
            if (this.numCoords + i10 > length2) {
                int i14 = length2 <= 1000 ? length2 : 1000;
                if (i14 >= i10) {
                    i10 = i14;
                }
                int i15 = length2 + i10;
                float[] fArr2 = new float[i15];
                System.arraycopy(fArr, 0, fArr2, 0, Math.min(fArr.length, i15));
                this.floatCoords = fArr2;
            }
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public int pointCrossings(double d, double d10) {
            float[] fArr = this.floatCoords;
            float f10 = fArr[0];
            float f11 = fArr[1];
            return 0;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final synchronized void quadTo(double d, double d10, double d11, double d12) {
            needRoom(true, 4);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 2;
            float[] fArr = this.floatCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            fArr[i11] = (float) d;
            int i13 = i12 + 1;
            fArr[i12] = (float) d10;
            int i14 = i13 + 1;
            fArr[i13] = (float) d11;
            this.numCoords = i14 + 1;
            fArr[i14] = (float) d12;
        }

        public final synchronized void quadTo(float f10, float f11, float f12, float f13) {
            needRoom(true, 4);
            byte[] bArr = this.pointTypes;
            int i10 = this.numTypes;
            this.numTypes = i10 + 1;
            bArr[i10] = 2;
            float[] fArr = this.floatCoords;
            int i11 = this.numCoords;
            int i12 = i11 + 1;
            fArr[i11] = f10;
            int i13 = i12 + 1;
            fArr[i12] = f11;
            int i14 = i13 + 1;
            fArr[i13] = f12;
            this.numCoords = i14 + 1;
            fArr[i14] = f13;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public int rectCrossings(double d, double d10, double d11, double d12) {
            float[] fArr = this.floatCoords;
            float f10 = fArr[0];
            float f11 = fArr[1];
            return 0;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Path2D
        public final void transform(AffineTransform affineTransform) {
            float[] fArr = this.floatCoords;
            affineTransform.transform(fArr, 0, fArr, 0, this.numCoords / 2);
        }
    }

    public static abstract class a implements q {
        public static final int[] d = {2, 2, 4, 6, 0};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Path2D f2561c;

        public a(Path2D path2D) {
            this.f2561c = path2D;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.q
        public final int c() {
            return this.f2561c.getWindingRule();
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.q
        public final boolean isDone() {
            return this.f2559a >= this.f2561c.numTypes;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.q
        public final void next() {
            byte[] bArr = this.f2561c.pointTypes;
            int i10 = this.f2559a;
            this.f2559a = i10 + 1;
            this.f2560b += d[bArr[i10]];
        }
    }

    public Path2D() {
    }

    public Path2D(int i10, int i11) {
        setWindingRule(i10);
        this.pointTypes = new byte[i11];
    }

    public static boolean contains(q qVar, double d, double d10) {
        if ((d10 * 0.0d) + (d * 0.0d) == 0.0d) {
            return ((qVar.c() == 1 ? (byte) -1 : (byte) 1) & 0) != 0;
        }
        return false;
    }

    public static boolean contains(q qVar, double d, double d10, double d11, double d12) {
        if (!java.lang.Double.isNaN(d + d11) && !java.lang.Double.isNaN(d10 + d12) && d11 > 0.0d && d12 > 0.0d) {
            qVar.c();
        }
        return false;
    }

    public static boolean contains(q qVar, Point2D point2D) {
        return contains(qVar, point2D.getX(), point2D.getY());
    }

    public static boolean contains(q qVar, Rectangle2D rectangle2D) {
        return contains(qVar, rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public static boolean intersects(q qVar, double d, double d10, double d11, double d12) {
        if (java.lang.Double.isNaN(d + d11) || java.lang.Double.isNaN(d10 + d12) || d11 <= 0.0d || d12 <= 0.0d) {
            return false;
        }
        qVar.c();
        return true;
    }

    public static boolean intersects(q qVar, Rectangle2D rectangle2D) {
        return intersects(qVar, rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public abstract void append(double d, double d10);

    public abstract void append(float f10, float f11);

    public final void append(androidx.appcompat.widget.wps.java.awt.b bVar, boolean z10) {
        append(bVar.getPathIterator(null), z10);
    }

    public abstract void append(q qVar, boolean z10);

    public abstract Object clone();

    public abstract double[] cloneCoordsDouble(AffineTransform affineTransform);

    public abstract float[] cloneCoordsFloat(AffineTransform affineTransform);

    public final synchronized void closePath() {
        int i10 = this.numTypes;
        if (i10 == 0 || this.pointTypes[i10 - 1] != 4) {
            needRoom(true, 0);
            byte[] bArr = this.pointTypes;
            int i11 = this.numTypes;
            this.numTypes = i11 + 1;
            bArr[i11] = 4;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public final boolean contains(double d, double d10) {
        if ((d10 * 0.0d) + (d * 0.0d) != 0.0d || this.numTypes < 2) {
            return false;
        }
        return (pointCrossings(d, d10) & (this.windingRule == 1 ? -1 : 1)) != 0;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public final boolean contains(double d, double d10, double d11, double d12) {
        double d13 = d + d11;
        if (!java.lang.Double.isNaN(d13)) {
            double d14 = d10 + d12;
            if (!java.lang.Double.isNaN(d14)) {
                if (d11 <= 0.0d || d12 <= 0.0d) {
                    return false;
                }
                int i10 = this.windingRule == 1 ? -1 : 2;
                int iRectCrossings = rectCrossings(d, d10, d13, d14);
                return (iRectCrossings == 0 || (iRectCrossings & i10) == 0) ? false : true;
            }
        }
        return false;
    }

    public final boolean contains(Point2D point2D) {
        return contains(point2D.getX(), point2D.getY());
    }

    public final boolean contains(Rectangle2D rectangle2D) {
        return contains(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public final synchronized androidx.appcompat.widget.wps.java.awt.b createTransformedShape(AffineTransform affineTransform) {
        Path2D path2D;
        path2D = (Path2D) clone();
        if (affineTransform != null) {
            path2D.transform(affineTransform);
        }
        return path2D;
    }

    public abstract void curveTo(double d, double d10, double d11, double d12, double d13, double d14);

    public final Rectangle getBounds() {
        return getBounds2D().getBounds();
    }

    public final synchronized Point2D getCurrentPoint() {
        int i10 = this.numCoords;
        int i11 = this.numTypes;
        if (i11 >= 1 && i10 >= 1) {
            if (this.pointTypes[i11 - 1] == 4) {
                for (int i12 = i11 - 2; i12 > 0; i12--) {
                    byte b10 = this.pointTypes[i12];
                    if (b10 == 0) {
                        break;
                    }
                    if (b10 == 1) {
                        i10 -= 2;
                    } else if (b10 == 2) {
                        i10 -= 4;
                    } else if (b10 == 3) {
                        i10 -= 6;
                    }
                }
            }
            return getPoint(i10 - 2);
        }
        return null;
    }

    public q getPathIterator(AffineTransform affineTransform, double d) {
        return new k(getPathIterator(affineTransform), d);
    }

    public abstract Point2D getPoint(int i10);

    public final synchronized int getWindingRule() {
        return this.windingRule;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public final boolean intersects(double d, double d10, double d11, double d12) {
        double d13 = d + d11;
        if (!java.lang.Double.isNaN(d13)) {
            double d14 = d10 + d12;
            if (!java.lang.Double.isNaN(d14)) {
                if (d11 <= 0.0d || d12 <= 0.0d) {
                    return false;
                }
                int i10 = this.windingRule == 1 ? -1 : 2;
                int iRectCrossings = rectCrossings(d, d10, d13, d14);
                return iRectCrossings == 0 || (iRectCrossings & i10) != 0;
            }
        }
        return false;
    }

    public final boolean intersects(Rectangle2D rectangle2D) {
        return intersects(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public abstract void lineTo(double d, double d10);

    public abstract void moveTo(double d, double d10);

    public abstract void needRoom(boolean z10, int i10);

    public abstract int pointCrossings(double d, double d10);

    public abstract void quadTo(double d, double d10, double d11, double d12);

    public final void readObject(ObjectInputStream objectInputStream, boolean z10) throws ClassNotFoundException, IOException {
        byte b10;
        boolean z11;
        int i10;
        objectInputStream.defaultReadObject();
        objectInputStream.readByte();
        int i11 = objectInputStream.readInt();
        int i12 = objectInputStream.readInt();
        try {
            setWindingRule(objectInputStream.readByte());
            this.pointTypes = new byte[i11 < 0 ? 20 : i11];
            if (i12 < 0) {
                i12 = 40;
            }
            if (z10) {
                ((Double) this).doubleCoords = new double[i12];
            } else {
                ((Float) this).floatCoords = new float[i12];
            }
            int i13 = 0;
            while (true) {
                if (i11 < 0 || i13 < i11) {
                    byte b11 = objectInputStream.readByte();
                    if (b11 == 96) {
                        b10 = 4;
                        z11 = false;
                        i10 = 0;
                    } else if (b11 != 97) {
                        b10 = 3;
                        i10 = 2;
                        switch (b11) {
                            case 64:
                                b10 = 0;
                                z11 = false;
                                i10 = 1;
                                break;
                            case 65:
                                b10 = 1;
                                z11 = false;
                                i10 = 1;
                                break;
                            case 66:
                                b10 = 2;
                                z11 = false;
                                break;
                            case 67:
                                z11 = false;
                                i10 = 3;
                                break;
                            default:
                                switch (b11) {
                                    case 80:
                                        b10 = 0;
                                        z11 = true;
                                        i10 = 1;
                                        break;
                                    case 81:
                                        b10 = 1;
                                        z11 = true;
                                        i10 = 1;
                                        break;
                                    case 82:
                                        b10 = 2;
                                        z11 = true;
                                        break;
                                    case 83:
                                        z11 = true;
                                        i10 = 3;
                                        break;
                                    default:
                                        throw new StreamCorruptedException("unrecognized path type");
                                }
                                break;
                        }
                    } else if (i11 >= 0) {
                        throw new StreamCorruptedException("unexpected PATH_END");
                    }
                    needRoom(b10 != 0, i10 * 2);
                    if (z11) {
                        while (true) {
                            i10--;
                            if (i10 >= 0) {
                                append(objectInputStream.readDouble(), objectInputStream.readDouble());
                            }
                        }
                    } else {
                        while (true) {
                            i10--;
                            if (i10 >= 0) {
                                append(objectInputStream.readFloat(), objectInputStream.readFloat());
                            }
                        }
                    }
                    byte[] bArr = this.pointTypes;
                    int i14 = this.numTypes;
                    this.numTypes = i14 + 1;
                    bArr[i14] = b10;
                    i13++;
                }
            }
            if (i11 >= 0 && objectInputStream.readByte() != 97) {
                throw new StreamCorruptedException("missing PATH_END");
            }
        } catch (IllegalArgumentException e4) {
            throw new InvalidObjectException(e4.getMessage());
        }
    }

    public abstract int rectCrossings(double d, double d10, double d11, double d12);

    public final synchronized void reset() {
        this.numCoords = 0;
        this.numTypes = 0;
    }

    public final void setWindingRule(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("winding rule must be WIND_EVEN_ODD or WIND_NON_ZERO");
        }
        this.windingRule = i10;
    }

    public abstract void transform(AffineTransform affineTransform);

    public final void writeObject(ObjectOutputStream objectOutputStream, boolean z10) throws IOException {
        float[] fArr;
        int i10;
        objectOutputStream.defaultWriteObject();
        double[] dArr = null;
        if (z10) {
            fArr = null;
            dArr = ((Double) this).doubleCoords;
        } else {
            fArr = ((Float) this).floatCoords;
        }
        int i11 = this.numTypes;
        objectOutputStream.writeByte(z10 ? 49 : 48);
        objectOutputStream.writeInt(i11);
        objectOutputStream.writeInt(this.numCoords);
        objectOutputStream.writeByte((byte) this.windingRule);
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            byte b10 = this.pointTypes[i13];
            int i14 = 1;
            if (b10 == 0) {
                i10 = z10 ? 80 : 64;
            } else if (b10 != 1) {
                i14 = 2;
                if (b10 != 2) {
                    i14 = 3;
                    if (b10 == 3) {
                        i10 = z10 ? 83 : 67;
                    } else {
                        if (b10 != 4) {
                            throw new InternalError("unrecognized path type");
                        }
                        i10 = 96;
                        i14 = 0;
                    }
                } else {
                    i10 = z10 ? 82 : 66;
                }
            } else {
                i10 = z10 ? 81 : 65;
            }
            objectOutputStream.writeByte(i10);
            while (true) {
                i14--;
                if (i14 >= 0) {
                    int i15 = i12 + 1;
                    if (z10) {
                        objectOutputStream.writeDouble(dArr[i12]);
                        i12 = i15 + 1;
                        objectOutputStream.writeDouble(dArr[i15]);
                    } else {
                        objectOutputStream.writeFloat(fArr[i12]);
                        i12 = i15 + 1;
                        objectOutputStream.writeFloat(fArr[i15]);
                    }
                }
            }
        }
        objectOutputStream.writeByte(97);
    }
}
