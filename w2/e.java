package w2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import i2.j;
import j2.h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import net.lingala.zip4j.exception.ZipException;
import w1.i;
import w1.k;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f17468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f17469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17470c;

    public /* synthetic */ e() {
        this.f17468a = new byte[2];
        this.f17469b = new byte[4];
        this.f17470c = new byte[8];
    }

    public e(String str) {
        this.f17468a = str;
        this.f17469b = str;
        this.f17470c = str;
    }

    public /* synthetic */ e(g gVar) {
        this.f17468a = gVar;
        this.f17469b = new Rect();
        this.f17470c = new Rect();
    }

    public static void c(Canvas canvas, w1.g gVar, Rect rect) {
        float rotation = gVar.getRotation();
        if (gVar.b()) {
            rotation += 180.0f;
        }
        if (rotation != 0.0f) {
            canvas.rotate(rotation, rect.centerX(), rect.centerY());
        }
    }

    public static void d(PushbackInputStream pushbackInputStream, byte[] bArr, int i10) throws ZipException {
        if (rb.a.b0(pushbackInputStream, bArr, 0, i10) != i10) {
            throw new ZipException("Could not fill buffer");
        }
    }

    public static int e(int i10, byte[] bArr) {
        return ((((bArr[i10 + 3] & 255) << 8) | (bArr[i10 + 2] & 255)) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    public static int j(int i10, byte[] bArr) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    public static void o(byte[] bArr, long j10) {
        bArr[7] = (byte) (j10 >>> 56);
        bArr[6] = (byte) (j10 >>> 48);
        bArr[5] = (byte) (j10 >>> 40);
        bArr[4] = (byte) (j10 >>> 32);
        bArr[3] = (byte) (j10 >>> 24);
        bArr[2] = (byte) (j10 >>> 16);
        bArr[1] = (byte) (j10 >>> 8);
        bArr[0] = (byte) (j10 & 255);
    }

    public final void a(Canvas canvas) {
        w1.g gVar;
        Rect clipBounds = canvas.getClipBounds();
        g gVar2 = (g) this.f17468a;
        clipBounds.left = gVar2.f17473b.f17466b;
        clipBounds.top = gVar2.f17474c.f17463b;
        int size = gVar2.f17472a.f14691r.size();
        androidx.appcompat.widget.wps.system.g control = ((g) this.f17468a).d.getControl();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar3 = (g) this.f17468a;
            if (gVar3.d.f2738c) {
                return;
            }
            n2.d dVar = gVar3.f17472a;
            if (i10 >= 0) {
                if (i10 < dVar.f14691r.size()) {
                    gVar = (w1.g) dVar.f14691r.get(i10);
                }
                b(canvas, clipBounds, control, null, gVar);
            } else {
                dVar.getClass();
            }
            gVar = null;
            b(canvas, clipBounds, control, null, gVar);
        }
    }

    public final void b(Canvas canvas, Rect rect, androidx.appcompat.widget.wps.system.g gVar, w1.g gVar2, w1.g gVar3) {
        int iRound;
        Rect rect2;
        canvas.save();
        Rectangle bounds = gVar3.getBounds();
        int i10 = 0;
        if (bounds == null && gVar3.getType() == 5) {
            DisplayMetrics displayMetrics = ((alldocumentreader.office.viewer.filereader.viewer.wps.g) ((g) this.f17468a).d.getControl().i()).f1483g.getResources().getDisplayMetrics();
            Rectangle rectangle = new Rectangle(0, 0, Math.round(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)), Math.round(Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels)));
            gVar3.d(rectangle);
            bounds = rectangle;
        }
        g gVar4 = (g) this.f17468a;
        float f10 = gVar4.f17475e;
        if (gVar2 == null || !(gVar2 instanceof k)) {
            int i11 = gVar4.f17473b.f17466b;
            int i12 = gVar4.f17474c.f17463b;
            float f11 = gVar4.f17477g;
            float f12 = gVar4.f17478h;
            ((Rect) this.f17469b).left = Math.round((bounds.x - f11) * f10) + i11;
            ((Rect) this.f17469b).right = Math.round(((bounds.x + bounds.width) - f11) * f10) + i11;
            ((Rect) this.f17469b).top = Math.round((bounds.f2535y - f12) * f10) + i12;
            Rect rect3 = (Rect) this.f17469b;
            iRound = Math.round(((bounds.f2535y + bounds.height) - f12) * f10) + i12;
            rect2 = rect3;
        } else {
            ((Rect) this.f17469b).left = Math.round(bounds.x * f10);
            ((Rect) this.f17469b).right = Math.round((bounds.x + bounds.width) * f10);
            ((Rect) this.f17469b).top = Math.round(bounds.f2535y * f10);
            rect2 = (Rect) this.f17469b;
            iRound = Math.round((bounds.f2535y + bounds.height) * f10);
        }
        rect2.bottom = iRound;
        Rect rect4 = (Rect) this.f17470c;
        Rect rect5 = (Rect) this.f17469b;
        rect4.set(rect5.left, rect5.top, rect5.right, rect5.bottom);
        if (((Rect) this.f17470c).intersect(rect) || gVar2 != null) {
            if (gVar3 instanceof w1.f) {
                if (gVar3.b()) {
                    Rect rect6 = (Rect) this.f17469b;
                    canvas.translate(rect6.left, rect6.bottom);
                    canvas.scale(1.0f, -1.0f);
                    Rect rect7 = (Rect) this.f17469b;
                    canvas.translate(-rect7.left, -rect7.top);
                }
                if (gVar3.a()) {
                    Rect rect8 = (Rect) this.f17469b;
                    canvas.translate(rect8.right, rect8.top);
                    canvas.scale(-1.0f, 1.0f);
                    Rect rect9 = (Rect) this.f17469b;
                    canvas.translate(-rect9.left, -rect9.top);
                }
                w1.g[] gVarArrO = ((w1.f) gVar3).o();
                while (i10 < gVarArrO.length) {
                    w1.g gVar5 = gVarArrO[i10];
                    if (!gVar3.isHidden()) {
                        b(canvas, rect, gVar, gVar3, gVar5);
                    }
                    i10++;
                }
            } else {
                short type = gVar3.getType();
                if (type == 0) {
                    i iVar = (i) gVar3;
                    c(canvas, iVar, (Rect) this.f17469b);
                    b1.a.d(canvas, gVar, ((g) this.f17468a).g(), iVar, (Rect) this.f17469b, ((g) this.f17468a).f17475e);
                    u1.a aVarI = gVar.c().g().i(iVar.f17419k);
                    u1.c cVar = u1.c.f16393c;
                    androidx.appcompat.widget.wps.system.g control = ((g) this.f17468a).d.getControl();
                    int iG = ((g) this.f17468a).g();
                    Rect rect10 = (Rect) this.f17469b;
                    cVar.e(canvas, control, iG, aVarI, rect10.left, rect10.top, ((g) this.f17468a).f17475e, rect10.width(), ((Rect) this.f17469b).height(), iVar.f17420l);
                } else if (type == 1) {
                    Rect rect11 = (Rect) this.f17469b;
                    n nVar = (n) gVar3;
                    i2.k kVar = nVar.f17438l;
                    if (kVar.f12265b - kVar.f12264a != 0) {
                        c(canvas, nVar, rect11);
                        h hVar = nVar.f17439m;
                        if (hVar == null) {
                            j jVar = new j();
                            jVar.f12277a = kVar;
                            i2.e eVar = kVar.f12266c;
                            double width = nVar.d.getWidth();
                            double d = x1.a.f18673i;
                            i2.b bVar = (i2.b) eVar;
                            bVar.e((short) 8192, (int) Math.round(width * d));
                            bVar.e((short) 8193, (int) Math.round(nVar.d.getHeight() * d));
                            h hVar2 = new h(((g) this.f17468a).d.getEditor(), jVar);
                            hVar2.f12710p = nVar.f17437k;
                            hVar2.G();
                            nVar.f17439m = hVar2;
                            hVar = hVar2;
                        }
                        hVar.s(rect11.left, rect11.top, ((g) this.f17468a).f17475e, canvas);
                    }
                } else if (type == 2 || type == 4) {
                    c1.a aVar = c1.a.f4819c;
                    Rect rect12 = (Rect) this.f17469b;
                    float f13 = ((g) this.f17468a).f17475e;
                    aVar.getClass();
                    c1.a.a(canvas, gVar, ((g) this.f17468a).g(), (w1.e) gVar3, rect12, f13);
                } else if (type == 5) {
                    w1.a aVar2 = (w1.a) gVar3;
                    if (aVar2.f17397k != null) {
                        c(canvas, gVar3, (Rect) this.f17469b);
                        aVar2.f17397k.l(((g) this.f17468a).f17475e);
                        c3.a aVar3 = aVar2.f17397k;
                        Rect rect13 = (Rect) this.f17469b;
                        aVar3.a(canvas, gVar, rect13.left, rect13.top, rect13.width(), ((Rect) this.f17469b).height(), b1.c.f4683c.a());
                    }
                } else if (type == 8) {
                    k kVar2 = (k) gVar3;
                    b1.a.d(canvas, gVar, ((g) this.f17468a).g(), kVar2, (Rect) this.f17469b, ((g) this.f17468a).f17475e);
                    Rect rect14 = (Rect) this.f17469b;
                    canvas.translate(rect14.left, rect14.top);
                    w1.g[] gVarArrN = kVar2.n();
                    int length = gVarArrN.length;
                    while (i10 < length) {
                        b(canvas, rect, gVar, kVar2, gVarArrN[i10]);
                        i10++;
                    }
                }
            }
            canvas.restore();
        }
    }

    public final int f(PushbackInputStream pushbackInputStream) throws ZipException {
        d(pushbackInputStream, (byte[]) this.f17469b, 4);
        return e(0, (byte[]) this.f17469b);
    }

    public final int g(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully((byte[]) this.f17469b);
        return e(0, (byte[]) this.f17469b);
    }

    public final long h(int i10, byte[] bArr) {
        if (bArr.length - i10 < 8) {
            Arrays.fill((byte[]) this.f17470c, (byte) 0);
        }
        System.arraycopy(bArr, i10, (byte[]) this.f17470c, 0, bArr.length < 8 ? bArr.length - i10 : 8);
        Object obj = this.f17470c;
        return ((long) (((byte[]) obj)[0] & 255)) | ((((((((((((((((long) (((byte[]) obj)[7] & 255)) | 0) << 8) | ((long) (((byte[]) obj)[6] & 255))) << 8) | ((long) (((byte[]) obj)[5] & 255))) << 8) | ((long) (((byte[]) obj)[4] & 255))) << 8) | ((long) (((byte[]) obj)[3] & 255))) << 8) | ((long) (((byte[]) obj)[2] & 255))) << 8) | ((long) (((byte[]) obj)[1] & 255))) << 8);
    }

    public final long i(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully((byte[]) this.f17470c);
        return h(0, (byte[]) this.f17470c);
    }

    public final int k(PushbackInputStream pushbackInputStream) throws ZipException {
        byte[] bArr = (byte[]) this.f17468a;
        d(pushbackInputStream, bArr, bArr.length);
        return j(0, (byte[]) this.f17468a);
    }

    public final int l(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully((byte[]) this.f17468a);
        return j(0, (byte[]) this.f17468a);
    }

    public final void m(OutputStream outputStream, int i10) {
        Object obj = this.f17469b;
        byte[] bArr = (byte[]) obj;
        bArr[3] = (byte) (i10 >>> 24);
        bArr[2] = (byte) (i10 >>> 16);
        bArr[1] = (byte) (i10 >>> 8);
        bArr[0] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
        outputStream.write((byte[]) obj);
    }

    public final void n(OutputStream outputStream, long j10) {
        o((byte[]) this.f17470c, j10);
        outputStream.write((byte[]) this.f17470c);
    }

    public final void p(ByteArrayOutputStream byteArrayOutputStream, int i10) {
        byte[] bArr = (byte[]) this.f17468a;
        bArr[1] = (byte) (i10 >>> 8);
        bArr[0] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
        byteArrayOutputStream.write(bArr);
    }
}
