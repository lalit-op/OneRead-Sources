package aa;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f211h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f212i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f213j = {0, 17, 34, Field.MACROBUTTON, Field.INCLUDETEXT, Field.DOCPROPERTY, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Canvas f216c;
    public final C0004b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f219g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f222c;
        public final int[] d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f220a = i10;
            this.f221b = iArr;
            this.f222c = iArr2;
            this.d = iArr3;
        }
    }

    /* JADX INFO: renamed from: aa.b$b, reason: collision with other inner class name */
    public static final class C0004b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f225c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f227f;

        public C0004b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f223a = i10;
            this.f224b = i11;
            this.f225c = i12;
            this.d = i13;
            this.f226e = i14;
            this.f227f = i15;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f230c;
        public final byte[] d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f228a = i10;
            this.f229b = z10;
            this.f230c = bArr;
            this.d = bArr2;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<e> f233c;

        public d(int i10, int i11, SparseArray sparseArray) {
            this.f231a = i10;
            this.f232b = i11;
            this.f233c = sparseArray;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f235b;

        public e(int i10, int i11) {
            this.f234a = i10;
            this.f235b = i11;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f238c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f239e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f240f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f241g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f242h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f243i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final SparseArray<g> f244j;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, SparseArray sparseArray) {
            this.f236a = i10;
            this.f237b = z10;
            this.f238c = i11;
            this.d = i12;
            this.f239e = i13;
            this.f240f = i14;
            this.f241g = i15;
            this.f242h = i16;
            this.f243i = i17;
            this.f244j = sparseArray;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f246b;

        public g(int i10, int i11) {
            this.f245a = i10;
            this.f246b = i11;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f249c = new SparseArray<>();
        public final SparseArray<a> d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f250e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<a> f251f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f252g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C0004b f253h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f254i;

        public h(int i10, int i11) {
            this.f247a = i10;
            this.f248b = i11;
        }
    }

    public b(int i10, int i11) {
        Paint paint = new Paint();
        this.f214a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f215b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f216c = new Canvas();
        this.d = new C0004b(719, 575, 0, 719, 0, 575);
        this.f217e = new a(0, new int[]{0, -1, -16777216, -8421505}, a(), b());
        this.f218f = new h(i10, i11);
    }

    public static int[] a() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = c(FunctionEval.FunctionID.EXTERNAL_FUNC, (i10 & 1) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0, (i10 & 2) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0, (i10 & 4) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0);
            } else {
                int i11 = i10 & 1;
                int i12 = ShapeTypes.VERTICAL_SCROLL;
                int i13 = i11 != 0 ? ShapeTypes.VERTICAL_SCROLL : 0;
                int i14 = (i10 & 2) != 0 ? ShapeTypes.VERTICAL_SCROLL : 0;
                if ((i10 & 4) == 0) {
                    i12 = 0;
                }
                iArr[i10] = c(FunctionEval.FunctionID.EXTERNAL_FUNC, i13, i14, i12);
            }
        }
        return iArr;
    }

    public static int[] b() {
        int i10;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            if (i11 < 8) {
                int i13 = (i11 & 1) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
                int i14 = (i11 & 2) != 0 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0;
                if ((i11 & 4) == 0) {
                    i12 = 0;
                }
                iArr[i11] = c(63, i13, i14, i12);
            } else {
                int i15 = i11 & ShapeTypes.FLOW_CHART_INTERNAL_STORAGE;
                int i16 = ShapeTypes.ACTION_BUTTON_DOCUMENT;
                if (i15 == 0) {
                    int i17 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                    int i18 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i16 = 0;
                    }
                    iArr[i11] = c(FunctionEval.FunctionID.EXTERNAL_FUNC, i17, i18, i10 + i16);
                } else if (i15 == 8) {
                    int i19 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                    int i20 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? ShapeTypes.ACTION_BUTTON_DOCUMENT : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i16 = 0;
                    }
                    iArr[i11] = c(ShapeTypes.VERTICAL_SCROLL, i19, i20, i10 + i16);
                } else if (i15 == 128) {
                    iArr[i11] = c(FunctionEval.FunctionID.EXTERNAL_FUNC, ((i11 & 1) != 0 ? 43 : 0) + ShapeTypes.VERTICAL_SCROLL + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + ShapeTypes.VERTICAL_SCROLL + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + ShapeTypes.VERTICAL_SCROLL + ((i11 & 64) == 0 ? 0 : 85));
                } else if (i15 == 136) {
                    iArr[i11] = c(FunctionEval.FunctionID.EXTERNAL_FUNC, ((i11 & 1) != 0 ? 43 : 0) + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + ((i11 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0190  */
    /* JADX WARN: Code duplicated, block: B:102:0x0192  */
    /* JADX WARN: Code duplicated, block: B:103:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01de  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e7 A[LOOP:6: B:85:0x0162->B:117:0x01e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0169  */
    /* JADX WARN: Code duplicated, block: B:90:0x016f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0177  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x017e A[PHI: r2
  0x017e: PHI (r2v5 int) = (r2v4 int), (r2v18 int) binds: [B:86:0x0166, B:94:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x018c A[DONT_INVERT] */
    public static void d(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i13;
        boolean z10;
        int iG;
        boolean z11;
        int i14;
        int iG2;
        int iG3;
        boolean z12;
        int i15;
        int iG4;
        boolean z13;
        int iG5;
        int i16 = 1;
        i9.b bVar = new i9.b(bArr, 1, 0);
        int i17 = i11;
        int i18 = i12;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        while (bVar.b() != 0) {
            int i19 = 8;
            int iG6 = bVar.g(8);
            if (iG6 != 240) {
                int i20 = 4;
                int i21 = 3;
                int i22 = 2;
                switch (iG6) {
                    case 16:
                        if (i10 == 3) {
                            bArr3 = bArr4 == null ? f212i : bArr4;
                        } else {
                            if (i10 == 2) {
                                bArr3 = bArr6 == null ? f211h : bArr6;
                            } else {
                                bArr2 = null;
                            }
                            i13 = i17;
                            z10 = false;
                            while (true) {
                                iG = bVar.g(2);
                                if (iG == 0) {
                                    if (bVar.f()) {
                                        iG3 = bVar.g(3) + 3;
                                    } else if (bVar.f()) {
                                        iG = 0;
                                        z11 = z10;
                                        i14 = 1;
                                    } else {
                                        iG2 = bVar.g(2);
                                        if (iG2 != 0) {
                                            z10 = true;
                                        } else if (iG2 != i16) {
                                            if (iG2 != 2) {
                                                iG3 = bVar.g(4) + 12;
                                            } else if (iG2 != 3) {
                                                iG3 = bVar.g(8) + 29;
                                            }
                                            iG = bVar.g(2);
                                            z11 = z10;
                                            i14 = iG3;
                                        } else {
                                            z11 = z10;
                                            iG = 0;
                                            i14 = 2;
                                        }
                                        z11 = z10;
                                        iG = 0;
                                        i14 = 0;
                                    }
                                    iG = bVar.g(2);
                                    z11 = z10;
                                    i14 = iG3;
                                } else {
                                    z11 = z10;
                                    i14 = 1;
                                }
                                if (i14 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        iG = bArr2[iG];
                                    }
                                    paint.setColor(iArr[iG]);
                                    canvas.drawRect(i13, i18, i13 + i14, i18 + 1, paint);
                                }
                                i13 += i14;
                                if (z11) {
                                    z10 = z11;
                                    i16 = 1;
                                }
                            }
                        }
                        bArr2 = bArr3;
                        i13 = i17;
                        z10 = false;
                        while (true) {
                            iG = bVar.g(2);
                            if (iG == 0) {
                                if (bVar.f()) {
                                    iG3 = bVar.g(3) + 3;
                                } else if (bVar.f()) {
                                    iG = 0;
                                    z11 = z10;
                                    i14 = 1;
                                } else {
                                    iG2 = bVar.g(2);
                                    if (iG2 != 0) {
                                        z10 = true;
                                    } else if (iG2 != i16) {
                                        if (iG2 != 2) {
                                            iG3 = bVar.g(4) + 12;
                                        } else if (iG2 != 3) {
                                            iG3 = bVar.g(8) + 29;
                                        }
                                        iG = bVar.g(2);
                                        z11 = z10;
                                        i14 = iG3;
                                    } else {
                                        z11 = z10;
                                        iG = 0;
                                        i14 = 2;
                                    }
                                    z11 = z10;
                                    iG = 0;
                                    i14 = 0;
                                }
                                iG = bVar.g(2);
                                z11 = z10;
                                i14 = iG3;
                            } else {
                                z11 = z10;
                                i14 = 1;
                            }
                            if (i14 == 0) {
                            }
                            i13 += i14;
                            if (z11) {
                                z10 = z11;
                                i16 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        int i23 = 8;
                        byte[] bArr7 = i10 == 3 ? bArr5 == null ? f213j : bArr5 : null;
                        i13 = i17;
                        boolean z14 = false;
                        while (true) {
                            int iG7 = bVar.g(i20);
                            if (iG7 != 0) {
                                z12 = z14;
                                i15 = 1;
                            } else if (bVar.f()) {
                                if (bVar.f()) {
                                    int iG8 = bVar.g(i22);
                                    if (iG8 == 0) {
                                        iG7 = 0;
                                        z12 = z14;
                                        i15 = 1;
                                    } else if (iG8 == i16) {
                                        z12 = z14;
                                        iG7 = 0;
                                        i15 = 2;
                                    } else if (iG8 == i22) {
                                        iG4 = bVar.g(i20) + 9;
                                    } else if (iG8 != i21) {
                                        z12 = z14;
                                        iG7 = 0;
                                        i15 = 0;
                                    } else {
                                        iG4 = bVar.g(i23) + 25;
                                    }
                                } else {
                                    iG4 = bVar.g(i22) + i20;
                                }
                                i15 = iG4;
                                iG7 = bVar.g(i20);
                                z12 = z14;
                            } else {
                                int iG9 = bVar.g(i21);
                                if (iG9 != 0) {
                                    z12 = z14;
                                    i15 = iG9 + 2;
                                    iG7 = 0;
                                } else {
                                    z14 = true;
                                    z12 = z14;
                                    iG7 = 0;
                                    i15 = 0;
                                }
                            }
                            if (i15 != 0 && paint != null) {
                                if (bArr7 != 0) {
                                    iG7 = bArr7[iG7];
                                }
                                paint.setColor(iArr[iG7]);
                                canvas.drawRect(i13, i18, i13 + i15, i18 + 1, paint);
                            }
                            i13 += i15;
                            if (!z12) {
                                z14 = z12;
                                i22 = 2;
                                i21 = 3;
                                i20 = 4;
                                i23 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i24 = i17;
                        boolean z15 = false;
                        while (true) {
                            int iG10 = bVar.g(i19);
                            if (iG10 != 0) {
                                z13 = z15;
                                iG5 = 1;
                            } else if (bVar.f()) {
                                z13 = z15;
                                iG5 = bVar.g(7);
                                iG10 = bVar.g(i19);
                            } else {
                                int iG11 = bVar.g(7);
                                if (iG11 != 0) {
                                    z13 = z15;
                                    iG5 = iG11;
                                    iG10 = 0;
                                } else {
                                    iG10 = 0;
                                    z13 = true;
                                    iG5 = 0;
                                }
                            }
                            if (iG5 != 0 && paint != null) {
                                paint.setColor(iArr[iG10]);
                                canvas.drawRect(i24, i18, i24 + iG5, i18 + 1, paint);
                            }
                            i24 += iG5;
                            if (z13) {
                                i17 = i24;
                                continue;
                            } else {
                                z15 = z13;
                                i19 = 8;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iG6) {
                            case 32:
                                bArr6 = new byte[4];
                                for (int i25 = 0; i25 < 4; i25++) {
                                    bArr6[i25] = (byte) bVar.g(4);
                                }
                                break;
                            case 33:
                                bArr4 = new byte[4];
                                for (int i26 = 0; i26 < 4; i26++) {
                                    bArr4[i26] = (byte) bVar.g(8);
                                }
                                break;
                            case 34:
                                bArr5 = new byte[16];
                                for (int i27 = 0; i27 < 16; i27++) {
                                    bArr5[i27] = (byte) bVar.g(8);
                                }
                                continue;
                        }
                        break;
                }
                bVar.c();
                i17 = i13;
            } else {
                i18 += 2;
                i17 = i11;
            }
            i16 = 1;
        }
    }

    public static a e(int i10, i9.b bVar) {
        int[] iArr;
        int iG;
        int iG2;
        int iG3;
        int iG4;
        int i11 = 8;
        int iG5 = bVar.g(8);
        bVar.m(8);
        int i12 = i10 - 2;
        int i13 = 4;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrA = a();
        int[] iArrB = b();
        while (i12 > 0) {
            int iG6 = bVar.g(i11);
            int iG7 = bVar.g(i11);
            int i14 = i12 - 2;
            if ((iG7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iG7 & 64) != 0 ? iArrA : iArrB;
            }
            if ((iG7 & 1) != 0) {
                iG3 = bVar.g(i11);
                iG4 = bVar.g(i11);
                iG = bVar.g(i11);
                iG2 = bVar.g(i11);
                i12 = i14 - 4;
            } else {
                int iG8 = bVar.g(6) << 2;
                int iG9 = bVar.g(i13) << i13;
                i12 = i14 - 2;
                iG = bVar.g(i13) << i13;
                iG2 = bVar.g(2) << 6;
                iG3 = iG8;
                iG4 = iG9;
            }
            if (iG3 == 0) {
                iG4 = 0;
                iG = 0;
                iG2 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            }
            double d10 = iG3;
            double d11 = iG4 - 128;
            double d12 = iG - 128;
            iArr[iG6] = c((byte) (255 - (iG2 & FunctionEval.FunctionID.EXTERNAL_FUNC)), z.h((int) ((1.402d * d11) + d10), 0, FunctionEval.FunctionID.EXTERNAL_FUNC), z.h((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, FunctionEval.FunctionID.EXTERNAL_FUNC), z.h((int) ((d12 * 1.772d) + d10), 0, FunctionEval.FunctionID.EXTERNAL_FUNC));
            iArr2 = iArr2;
            iG5 = iG5;
            i11 = 8;
            i13 = 4;
        }
        return new a(iG5, iArr2, iArrA, iArrB);
    }

    public static c f(i9.b bVar) {
        byte[] bArr;
        int iG = bVar.g(16);
        bVar.m(4);
        int iG2 = bVar.g(2);
        boolean zF = bVar.f();
        bVar.m(1);
        byte[] bArr2 = z.f13460f;
        if (iG2 != 1) {
            if (iG2 == 0) {
                int iG3 = bVar.g(16);
                int iG4 = bVar.g(16);
                if (iG3 > 0) {
                    bArr2 = new byte[iG3];
                    bVar.i(iG3, bArr2);
                }
                if (iG4 > 0) {
                    bArr = new byte[iG4];
                    bVar.i(iG4, bArr);
                }
            }
            return new c(iG, zF, bArr2, bArr);
        }
        bVar.m(bVar.g(8) * 16);
        bArr = bArr2;
        return new c(iG, zF, bArr2, bArr);
    }
}
