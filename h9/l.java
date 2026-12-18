package h9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class l implements j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f11998l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f11999a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f12003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f12004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y8.w f12006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12007j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f12001c = new boolean[4];
    public final a d = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12008k = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f12002e = new r(ShapeTypes.MATH_MULTIPLY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f12000b = new ka.q();

    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f12009f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12012c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f12013e = new byte[128];

        public final void a(int i10, int i11, byte[] bArr) {
            if (this.f12010a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f12013e;
                int length = bArr2.length;
                int i13 = this.f12012c;
                if (length < i13 + i12) {
                    this.f12013e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f12013e, this.f12012c, i12);
                this.f12012c += i12;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y8.w f12014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12016c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12018f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f12019g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f12020h;

        public b(y8.w wVar) {
            this.f12014a = wVar;
        }

        public final void a(int i10, int i11, byte[] bArr) {
            if (this.f12016c) {
                int i12 = this.f12018f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f12018f = (i11 - i10) + i12;
                } else {
                    this.d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f12016c = false;
                }
            }
        }
    }

    public l(e0 e0Var) {
        this.f11999a = e0Var;
    }

    @Override // h9.j
    public final void a() {
        ka.o.a(this.f12001c);
        a aVar = this.d;
        aVar.f12010a = false;
        aVar.f12012c = 0;
        aVar.f12011b = 0;
        b bVar = this.f12003f;
        if (bVar != null) {
            bVar.f12015b = false;
            bVar.f12016c = false;
            bVar.d = false;
            bVar.f12017e = -1;
        }
        r rVar = this.f12002e;
        if (rVar != null) {
            rVar.c();
        }
        this.f12004g = 0L;
        this.f12008k = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0238  */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:0x0122  */
    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017f A[LOOP:1: B:77:0x017d->B:78:0x017f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x0205  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // h9.j
    public final void c(ka.q qVar) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        i9.b bVar;
        int iG;
        float f10;
        int iG2;
        int i13;
        int i14;
        int iG3;
        int iG4;
        int i15;
        ka.a.f(this.f12003f);
        ka.a.f(this.f12006i);
        int i16 = qVar.f13437b;
        int i17 = qVar.f13438c;
        byte[] bArr = qVar.f13436a;
        int i18 = i17 - i16;
        this.f12004g += (long) i18;
        this.f12006i.b(i18, qVar);
        while (true) {
            int iB = ka.o.b(bArr, i16, i17, this.f12001c);
            a aVar = this.d;
            r rVar = this.f12002e;
            if (iB == i17) {
                if (!this.f12007j) {
                    aVar.a(i16, i17, bArr);
                }
                this.f12003f.a(i16, i17, bArr);
                if (rVar != null) {
                    rVar.a(i16, i17, bArr);
                    return;
                }
                return;
            }
            int i19 = iB + 3;
            int i20 = qVar.f13436a[i19] & 255;
            int i21 = iB - i16;
            if (this.f12007j) {
                i10 = i19;
            } else {
                if (i21 > 0) {
                    aVar.a(i16, iB, bArr);
                }
                int i22 = i21 < 0 ? -i21 : 0;
                int i23 = aVar.f12011b;
                if (i23 != 0) {
                    i10 = i19;
                    if (i23 != 1) {
                        if (i23 != 2) {
                            if (i23 != 3) {
                                if (i23 != 4) {
                                    throw new IllegalStateException();
                                }
                                if (i20 == 179 || i20 == 181) {
                                    aVar.f12012c -= i22;
                                    aVar.f12010a = false;
                                    z10 = true;
                                }
                            } else if ((i20 & 240) != 32) {
                                Log.w("H263Reader", "Unexpected start code value");
                                aVar.f12010a = false;
                                aVar.f12012c = 0;
                                aVar.f12011b = 0;
                            } else {
                                aVar.d = aVar.f12012c;
                                i15 = 4;
                                aVar.f12011b = i15;
                            }
                        } else if (i20 > 31) {
                            Log.w("H263Reader", "Unexpected start code value");
                            aVar.f12010a = false;
                            aVar.f12012c = 0;
                            aVar.f12011b = 0;
                        } else {
                            i15 = 3;
                            aVar.f12011b = i15;
                        }
                    } else if (i20 != 181) {
                        Log.w("H263Reader", "Unexpected start code value");
                        aVar.f12010a = false;
                        aVar.f12012c = 0;
                        aVar.f12011b = 0;
                    } else {
                        i15 = 2;
                        aVar.f12011b = i15;
                    }
                    if (z10) {
                        y8.w wVar = this.f12006i;
                        int i24 = aVar.d;
                        String str = this.f12005h;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(aVar.f12013e, aVar.f12012c);
                        bVar = new i9.b(bArrCopyOf, 1, 0);
                        bVar.n(i24);
                        bVar.n(4);
                        bVar.l();
                        bVar.m(8);
                        if (bVar.f()) {
                            bVar.m(4);
                            bVar.m(3);
                        }
                        iG = bVar.g(4);
                        if (iG == 15) {
                            iG3 = bVar.g(8);
                            iG4 = bVar.g(8);
                            if (iG4 == 0) {
                                Log.w("H263Reader", "Invalid aspect ratio");
                                f10 = 1.0f;
                            } else {
                                f10 = iG3 / iG4;
                            }
                        } else if (iG < 7) {
                            f10 = f11998l[iG];
                        } else {
                            Log.w("H263Reader", "Invalid aspect ratio");
                            f10 = 1.0f;
                        }
                        if (bVar.f()) {
                            bVar.m(2);
                            bVar.m(1);
                            if (bVar.f()) {
                                bVar.m(15);
                                bVar.l();
                                bVar.m(15);
                                bVar.l();
                                bVar.m(15);
                                bVar.l();
                                bVar.m(3);
                                bVar.m(11);
                                bVar.l();
                                bVar.m(15);
                                bVar.l();
                            }
                        }
                        if (bVar.g(2) != 0) {
                            Log.w("H263Reader", "Unhandled video object layer shape");
                        }
                        bVar.l();
                        iG2 = bVar.g(16);
                        bVar.l();
                        if (bVar.f()) {
                            if (iG2 == 0) {
                                Log.w("H263Reader", "Invalid vop_increment_time_resolution");
                            } else {
                                i14 = 0;
                                for (i13 = iG2 - 1; i13 > 0; i13 >>= 1) {
                                    i14++;
                                }
                                bVar.m(i14);
                            }
                        }
                        bVar.l();
                        int iG5 = bVar.g(13);
                        bVar.l();
                        int iG6 = bVar.g(13);
                        bVar.l();
                        bVar.l();
                        j0.a aVar2 = new j0.a();
                        aVar2.f6196a = str;
                        aVar2.f6205k = "video/mp4v-es";
                        aVar2.f6210p = iG5;
                        aVar2.f6211q = iG6;
                        aVar2.t = f10;
                        aVar2.f6207m = Collections.singletonList(bArrCopyOf);
                        wVar.d(new j0(aVar2));
                        this.f12007j = true;
                    }
                } else {
                    i10 = i19;
                    if (i20 == 176) {
                        aVar.f12011b = 1;
                        aVar.f12010a = true;
                    }
                }
                aVar.a(0, 3, a.f12009f);
                z10 = false;
                if (z10) {
                    y8.w wVar2 = this.f12006i;
                    int i25 = aVar.d;
                    String str2 = this.f12005h;
                    str2.getClass();
                    byte[] bArrCopyOf2 = Arrays.copyOf(aVar.f12013e, aVar.f12012c);
                    bVar = new i9.b(bArrCopyOf2, 1, 0);
                    bVar.n(i25);
                    bVar.n(4);
                    bVar.l();
                    bVar.m(8);
                    if (bVar.f()) {
                        bVar.m(4);
                        bVar.m(3);
                    }
                    iG = bVar.g(4);
                    if (iG == 15) {
                        iG3 = bVar.g(8);
                        iG4 = bVar.g(8);
                        if (iG4 == 0) {
                            Log.w("H263Reader", "Invalid aspect ratio");
                            f10 = 1.0f;
                        } else {
                            f10 = iG3 / iG4;
                        }
                    } else if (iG < 7) {
                        f10 = f11998l[iG];
                    } else {
                        Log.w("H263Reader", "Invalid aspect ratio");
                        f10 = 1.0f;
                    }
                    if (bVar.f()) {
                        bVar.m(2);
                        bVar.m(1);
                        if (bVar.f()) {
                            bVar.m(15);
                            bVar.l();
                            bVar.m(15);
                            bVar.l();
                            bVar.m(15);
                            bVar.l();
                            bVar.m(3);
                            bVar.m(11);
                            bVar.l();
                            bVar.m(15);
                            bVar.l();
                        }
                    }
                    if (bVar.g(2) != 0) {
                        Log.w("H263Reader", "Unhandled video object layer shape");
                    }
                    bVar.l();
                    iG2 = bVar.g(16);
                    bVar.l();
                    if (bVar.f()) {
                        if (iG2 == 0) {
                            Log.w("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            i14 = 0;
                            while (i13 > 0) {
                                i14++;
                            }
                            bVar.m(i14);
                        }
                    }
                    bVar.l();
                    int iG7 = bVar.g(13);
                    bVar.l();
                    int iG8 = bVar.g(13);
                    bVar.l();
                    bVar.l();
                    j0.a aVar3 = new j0.a();
                    aVar3.f6196a = str2;
                    aVar3.f6205k = "video/mp4v-es";
                    aVar3.f6210p = iG7;
                    aVar3.f6211q = iG8;
                    aVar3.t = f10;
                    aVar3.f6207m = Collections.singletonList(bArrCopyOf2);
                    wVar2.d(new j0(aVar3));
                    this.f12007j = true;
                }
            }
            this.f12003f.a(i16, iB, bArr);
            if (rVar != null) {
                if (i21 > 0) {
                    rVar.a(i16, iB, bArr);
                    i12 = 0;
                } else {
                    i12 = -i21;
                }
                if (rVar.b(i12)) {
                    int iE = ka.o.e(rVar.f12130e, rVar.d);
                    int i26 = ka.z.f13456a;
                    byte[] bArr2 = rVar.d;
                    ka.q qVar2 = this.f12000b;
                    qVar2.z(iE, bArr2);
                    this.f11999a.a(this.f12008k, qVar2);
                }
                if (i20 == 178) {
                    if (qVar.f13436a[iB + 2] == 1) {
                        rVar.d(i20);
                    }
                }
            }
            int i27 = i17 - iB;
            long j10 = this.f12004g - ((long) i27);
            b bVar2 = this.f12003f;
            boolean z11 = this.f12007j;
            if (bVar2.f12017e == 182 && z11 && bVar2.f12015b) {
                long j11 = bVar2.f12020h;
                if (j11 != -9223372036854775807L) {
                    int i28 = (int) (j10 - bVar2.f12019g);
                    boolean z12 = bVar2.d;
                    y8.w wVar3 = bVar2.f12014a;
                    i11 = ShapeTypes.CORNER_TABS;
                    wVar3.c(j11, z12 ? 1 : 0, i28, i27, null);
                } else {
                    i11 = ShapeTypes.CORNER_TABS;
                }
            } else {
                i11 = ShapeTypes.CORNER_TABS;
            }
            if (bVar2.f12017e != 179) {
                bVar2.f12019g = j10;
            }
            b bVar3 = this.f12003f;
            long j12 = this.f12008k;
            bVar3.f12017e = i20;
            bVar3.d = false;
            bVar3.f12015b = i20 == i11 || i20 == 179;
            bVar3.f12016c = i20 == i11;
            bVar3.f12018f = 0;
            bVar3.f12020h = j12;
            i16 = i10;
            i17 = i17;
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f12008k = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f12005h = dVar.f11927e;
        dVar.b();
        y8.w wVarR = jVar.r(dVar.d, 2);
        this.f12006i = wVarR;
        this.f12003f = new b(wVarR);
        e0 e0Var = this.f11999a;
        if (e0Var != null) {
            e0Var.b(jVar, dVar);
        }
    }
}
