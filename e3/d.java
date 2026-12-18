package e3;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import androidx.appcompat.widget.wps.java.awt.geom.q;
import androidx.appcompat.widget.wps.thirdpart.emf.io.IncompleteTagException;
import f3.j0;
import f3.m;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Map;
import java.util.Stack;
import java.util.Vector;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final Logger A = Logger.getLogger("androidx.appcompat.widget.wps.thirdpart.emf");
    public static final double B = 0.1763888888888889d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f10537b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.appcompat.widget.wps.java.awt.geom.b f10540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Canvas f10541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0[] f10542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.appcompat.widget.wps.java.awt.c f10543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f10544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f10545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Color f10547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10549o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10550p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10551q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10552r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10553s;
    public final Vector t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public GeneralPath f10554u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AffineTransform f10555v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Stack f10556w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.appcompat.widget.wps.java.awt.geom.b f10557y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10558z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GeneralPath f10536a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Dimension f10538c = null;
    public Dimension d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10539e = false;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.widget.wps.java.awt.b f10559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Matrix f10560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public GeneralPath f10561c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10562e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10563f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f10564g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f10565h;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0129 A[SYNTHETIC] */
    public d(c cVar) throws IOException {
        PrintStream printStream;
        StringBuilder sbI;
        int length;
        g3.c cVarB;
        byte[] bArrQ;
        double d = B;
        AffineTransform.getScaleInstance(d, d);
        this.f10542h = new j0[256];
        this.f10543i = new m();
        Paint paint = new Paint();
        this.f10544j = paint;
        Paint paint2 = new Paint();
        this.f10545k = paint2;
        this.f10546l = 0;
        Color color = Color.BLACK;
        this.f10547m = color;
        this.f10548n = 0;
        this.f10549o = 2;
        this.f10550p = true;
        this.f10551q = 10;
        this.f10552r = 13;
        this.f10553s = 4;
        new Point(0, 0);
        this.t = new Vector(0);
        this.f10554u = null;
        this.f10555v = new AffineTransform();
        this.f10556w = new Stack();
        this.x = 1;
        this.f10558z = 0;
        paint.setColor(new Color(0, 0, 0, 0).getRGB());
        paint2.setColor(color.getRGB());
        if (cVar.f10535k == null) {
            cVar.f10535k = new e3.a(cVar);
        }
        while (true) {
            int i10 = cVar.read();
            g3.d dVar = i10 == -1 ? null : new g3.d(i10 | (cVar.readUnsignedByte() << 8) | (cVar.readUnsignedByte() << 16) | (cVar.readUnsignedByte() << 24), ((long) ((int) cVar.m())) - 8);
            cVar.f11444j = dVar;
            if (dVar == null) {
                cVarB = null;
            } else {
                int i11 = (int) dVar.f11440b;
                h2.c cVar2 = cVar.f11443i;
                g3.c cVar3 = (g3.c) ((Map) cVar2.f11747a).get(new Integer(dVar.f11439a));
                cVar3 = cVar3 == null ? (g3.c) cVar2.f11748b : cVar3;
                int i12 = cVar.f11441g;
                int[] iArr = cVar.f11442h;
                if (i12 >= iArr.length - 1) {
                    printStream = System.err;
                    sbI = new StringBuilder("ByteCountInputStream: trying to push more buffers than stackDepth: ");
                    length = iArr.length;
                } else {
                    if (i12 >= 0) {
                        int i13 = iArr[i12];
                        if (i13 < i11) {
                            printStream = System.err;
                            sbI = a.a.i("ByteCountInputStream: trying to set a length: ", i11, ", longer than the underlying buffer: ");
                            length = iArr[cVar.f11441g];
                        } else {
                            iArr[i12] = i13 - i11;
                        }
                    }
                    int i14 = i12 + 1;
                    cVar.f11441g = i14;
                    iArr[i14] = i11;
                    cVarB = cVar3.b(cVar.f11444j.f11439a, cVar, i11);
                    bArrQ = cVar.q();
                    if (bArrQ != null) {
                        throw new IncompleteTagException(cVarB, bArrQ);
                    }
                }
                sbI.append(length);
                printStream.println(sbI.toString());
                cVarB = cVar3.b(cVar.f11444j.f11439a, cVar, i11);
                bArrQ = cVar.q();
                if (bArrQ != null) {
                    throw new IncompleteTagException(cVarB, bArrQ);
                }
            }
            if (cVarB == null) {
                cVar.close();
                return;
            }
            this.t.add(cVarB);
        }
    }

    public static float[] c(AffineTransform affineTransform) {
        double[] dArr = new double[9];
        affineTransform.getMatrix(dArr);
        return new float[]{(float) dArr[0], (float) dArr[2], (float) dArr[4], (float) dArr[1], (float) dArr[3], (float) dArr[5], 0.0f, 0.0f, 1.0f};
    }

    public static Path h(androidx.appcompat.widget.wps.java.awt.b bVar) {
        Path path = new Path();
        q pathIterator = bVar.getPathIterator(null);
        while (!pathIterator.isDone()) {
            float[] fArr = new float[6];
            int iB = pathIterator.b(fArr);
            if (iB == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else if (iB == 1) {
                path.lineTo(fArr[0], fArr[1]);
            } else if (iB == 2) {
                path.quadTo(fArr[0], fArr[1], fArr[2], fArr[3]);
            } else if (iB == 3) {
                path.cubicTo(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]);
            } else if (iB == 4) {
                path.close();
            }
            pathIterator.next();
        }
        return path;
    }

    public final boolean a(androidx.appcompat.widget.wps.java.awt.b bVar) {
        if (this.f10554u == null) {
            return false;
        }
        AffineTransform affineTransform = this.f10555v;
        if (affineTransform != null) {
            bVar = affineTransform.createTransformedShape(bVar);
        }
        this.f10554u.append(bVar, false);
        return true;
    }

    public final void b(androidx.appcompat.widget.wps.java.awt.b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f10541g.clipPath(h(bVar));
        } else {
            this.f10541g.clipPath(h(bVar), Region.Op.REPLACE);
        }
    }

    public final void d(Canvas canvas, androidx.appcompat.widget.wps.java.awt.b bVar) {
        PorterDuffXfermode porterDuffXfermode;
        Color color;
        m(this.f10543i);
        int i10 = this.f10552r;
        Paint paint = this.f10545k;
        if (i10 != 1) {
            if (i10 != 13 && i10 != 11) {
                if (i10 == 16) {
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                    color = Color.white;
                } else if (i10 == 4) {
                    porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);
                } else if (i10 == 7) {
                    porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.XOR);
                } else {
                    A.warning("got unsupported ROP" + this.f10552r);
                }
                canvas.drawPath(h(bVar), paint);
            }
            porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);
            paint.setXfermode(porterDuffXfermode);
            canvas.drawPath(h(bVar), paint);
        }
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        color = Color.black;
        paint.setColor(color.getRGB());
        canvas.drawPath(h(bVar), paint);
    }

    public final void e(androidx.appcompat.widget.wps.java.awt.b bVar) {
        Canvas canvas = this.f10541g;
        if (a(bVar)) {
            return;
        }
        f(bVar);
        d(canvas, bVar);
    }

    public final void f(androidx.appcompat.widget.wps.java.awt.b bVar) {
        Paint paint = this.f10544j;
        Paint.Style style = paint.getStyle();
        paint.setStyle(Paint.Style.FILL);
        this.f10541g.drawPath(h(bVar), paint);
        paint.setStyle(style);
    }

    public final void g() {
        Dimension dimension;
        if (!this.f10539e || this.f10538c == null || (dimension = this.d) == null) {
            return;
        }
        dimension.setSize(dimension.getWidth(), (this.f10538c.getHeight() / this.f10538c.getWidth()) * this.d.getWidth());
    }

    public final void i(Canvas canvas) {
        Matrix matrix = this.f10537b;
        if (matrix == null) {
            matrix = new Matrix();
        }
        canvas.setMatrix(matrix);
        Dimension dimension = this.d;
        if (dimension == null || this.f10538c == null) {
            return;
        }
        canvas.scale((float) (dimension.getWidth() / this.f10538c.getWidth()), (float) (this.d.getHeight() / this.f10538c.getHeight()));
    }

    public final void j(Color color) {
        this.f10544j.setColor(color.getRGB());
    }

    public final void k(androidx.appcompat.widget.wps.java.awt.b bVar) {
        this.f10557y = new androidx.appcompat.widget.wps.java.awt.geom.b(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0053 A[PHI: r1
  0x0053: PHI (r1v2 int) = (r1v1 int), (r1v3 int), (r1v4 int) binds: [B:26:0x0048, B:28:0x004b, B:30:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void l(h2.a aVar) {
        String str;
        Typeface typefaceCreate;
        if (aVar == null) {
            return;
        }
        String str2 = aVar.f11736a;
        if (str2 == null) {
            str = "";
        } else if (str2.equalsIgnoreCase("Serif") || str2.equalsIgnoreCase("TimesRoman")) {
            str = "serif";
        } else {
            str = "sans-serif";
            if (!str2.equalsIgnoreCase("SansSerif") && !str2.equalsIgnoreCase("Helvetica") && (str2.equalsIgnoreCase("Monospaced") || str2.equalsIgnoreCase("Courier"))) {
                str = "monospace";
            }
        }
        int i10 = aVar.f11743i;
        if (i10 != 0) {
            int i11 = 1;
            if (i10 != 1) {
                i11 = 2;
                if (i10 != 2) {
                    i11 = 3;
                    if (i10 != 3) {
                        typefaceCreate = Typeface.DEFAULT;
                    } else {
                        typefaceCreate = Typeface.create(str, i11);
                    }
                } else {
                    typefaceCreate = Typeface.create(str, i11);
                }
            } else {
                typefaceCreate = Typeface.create(str, i11);
            }
        } else {
            typefaceCreate = Typeface.create(str, 0);
        }
        Paint paint = this.f10545k;
        paint.setTextSize((float) aVar.f11737b);
        paint.setTypeface(typefaceCreate);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    public final void m(androidx.appcompat.widget.wps.java.awt.c cVar) {
        Paint.Cap cap;
        int i10;
        Paint.Join join;
        if (cVar instanceof m) {
            m mVar = (m) cVar;
            Paint paint = this.f10545k;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(mVar.f10901a);
            int i11 = mVar.f10903c;
            if (i11 == 0) {
                cap = Paint.Cap.BUTT;
            } else {
                if (i11 != 1) {
                    if (i11 == 2) {
                        cap = Paint.Cap.SQUARE;
                    }
                    i10 = mVar.f10902b;
                    if (i10 == 0) {
                        join = Paint.Join.MITER;
                    } else {
                        if (i10 == 1) {
                            if (i10 == 2) {
                                join = Paint.Join.BEVEL;
                            }
                            paint.setStrokeMiter(mVar.d);
                        }
                        join = Paint.Join.ROUND;
                    }
                    paint.setStrokeJoin(join);
                    paint.setStrokeMiter(mVar.d);
                }
                cap = Paint.Cap.ROUND;
            }
            paint.setStrokeCap(cap);
            i10 = mVar.f10902b;
            if (i10 == 0) {
                join = Paint.Join.MITER;
            } else {
                if (i10 == 1) {
                    if (i10 == 2) {
                        join = Paint.Join.BEVEL;
                    }
                    paint.setStrokeMiter(mVar.d);
                }
                join = Paint.Join.ROUND;
            }
            paint.setStrokeJoin(join);
            paint.setStrokeMiter(mVar.d);
        }
    }
}
