package h9;

import com.google.android.exoplayer2.j0;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f12067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y8.w f12069c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12070e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12077l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f12071f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f12072g = new r(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f12073h = new r(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f12074i = new r(34);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f12075j = new r(39);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f12076k = new r(40);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f12078m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ka.q f12079n = new ka.q();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y8.w f12080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f12081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12082c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f12085g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f12086h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f12087i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12088j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f12089k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f12090l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f12091m;

        public a(y8.w wVar) {
            this.f12080a = wVar;
        }
    }

    public n(z zVar) {
        this.f12067a = zVar;
    }

    @Override // h9.j
    public final void a() {
        this.f12077l = 0L;
        this.f12078m = -9223372036854775807L;
        ka.o.a(this.f12071f);
        this.f12072g.c();
        this.f12073h.c();
        this.f12074i.c();
        this.f12075j.c();
        this.f12076k.c();
        a aVar = this.d;
        if (aVar != null) {
            aVar.f12084f = false;
            aVar.f12085g = false;
            aVar.f12086h = false;
            aVar.f12087i = false;
            aVar.f12088j = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    public final void b(int i10, int i11, byte[] bArr) {
        a aVar = this.d;
        if (aVar.f12084f) {
            int i12 = aVar.d;
            int i13 = (i10 + 2) - i12;
            if (i13 < i11) {
                aVar.f12085g = (bArr[i13] & 128) != 0;
                aVar.f12084f = false;
            } else {
                aVar.d = (i11 - i10) + i12;
            }
        }
        if (!this.f12070e) {
            this.f12072g.a(i10, i11, bArr);
            this.f12073h.a(i10, i11, bArr);
            this.f12074i.a(i10, i11, bArr);
        }
        this.f12075j.a(i10, i11, bArr);
        this.f12076k.a(i10, i11, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0377  */
    /* JADX WARN: Code duplicated, block: B:176:0x0391  */
    /* JADX WARN: Code duplicated, block: B:177:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:180:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:189:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:198:0x040e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0412  */
    /* JADX WARN: Code duplicated, block: B:210:0x0424  */
    /* JADX WARN: Code duplicated, block: B:211:0x042d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0438  */
    /* JADX WARN: Code duplicated, block: B:222:0x0441  */
    /* JADX WARN: Code duplicated, block: B:225:0x0448  */
    /* JADX WARN: Code duplicated, block: B:233:0x0457 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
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
        byte[] bArr;
        int i11;
        boolean z10;
        r rVar;
        r rVar2;
        r rVar3;
        long j10;
        r rVar4;
        boolean zB;
        z zVar;
        ka.q qVar2;
        long j11;
        r rVar5;
        a aVar;
        boolean z11;
        boolean z12;
        boolean z13;
        ka.a.f(this.f12069c);
        int i12 = ka.z.f13456a;
        while (true) {
            int i13 = qVar.f13438c;
            int i14 = qVar.f13437b;
            int i15 = i13 - i14;
            if (i15 <= 0) {
                return;
            }
            byte[] bArr2 = qVar.f13436a;
            this.f12077l += (long) i15;
            this.f12069c.b(i15, qVar);
            while (i14 < i13) {
                int iB = ka.o.b(bArr2, i14, i13, this.f12071f);
                if (iB == i13) {
                    b(i14, i13, bArr2);
                    return;
                }
                int i16 = iB + 3;
                int i17 = (bArr2[i16] & 126) >> 1;
                int i18 = iB - i14;
                if (i18 > 0) {
                    b(i14, iB, bArr2);
                }
                int i19 = i13 - iB;
                long j12 = this.f12077l - ((long) i19);
                int i20 = i18 < 0 ? -i18 : 0;
                long j13 = this.f12078m;
                a aVar2 = this.d;
                boolean z14 = this.f12070e;
                if (aVar2.f12088j && aVar2.f12085g) {
                    aVar2.f12091m = aVar2.f12082c;
                    aVar2.f12088j = false;
                } else {
                    if (aVar2.f12086h || aVar2.f12085g) {
                        if (z14 && aVar2.f12087i) {
                            i10 = i13;
                            long j14 = aVar2.f12081b;
                            bArr = bArr2;
                            i11 = i16;
                            int i21 = ((int) (j12 - j14)) + i19;
                            long j15 = aVar2.f12090l;
                            if (j15 != -9223372036854775807L) {
                                aVar2.f12080a.c(j15, aVar2.f12091m ? 1 : 0, (int) (j14 - aVar2.f12089k), i21, null);
                            }
                            aVar2.f12089k = aVar2.f12081b;
                            aVar2.f12090l = aVar2.f12083e;
                            aVar2.f12091m = aVar2.f12082c;
                            aVar2.f12087i = true;
                        } else {
                            i10 = i13;
                            bArr = bArr2;
                            i11 = i16;
                        }
                        aVar2.f12089k = aVar2.f12081b;
                        aVar2.f12090l = aVar2.f12083e;
                        aVar2.f12091m = aVar2.f12082c;
                        aVar2.f12087i = true;
                    }
                    z10 = this.f12070e;
                    rVar = this.f12074i;
                    rVar2 = this.f12073h;
                    rVar3 = this.f12072g;
                    if (z10) {
                        j12 = j12;
                        rVar3 = rVar3;
                        j10 = j13;
                    } else {
                        rVar3.b(i20);
                        rVar2.b(i20);
                        rVar.b(i20);
                        if (!rVar3.f12129c && rVar2.f12129c && rVar.f12129c) {
                            y8.w wVar = this.f12069c;
                            String str = this.f12068b;
                            int i22 = rVar3.f12130e;
                            byte[] bArr3 = new byte[rVar2.f12130e + i22 + rVar.f12130e];
                            System.arraycopy(rVar3.d, 0, bArr3, 0, i22);
                            System.arraycopy(rVar2.d, 0, bArr3, rVar3.f12130e, rVar2.f12130e);
                            System.arraycopy(rVar.d, 0, bArr3, rVar3.f12130e + rVar2.f12130e, rVar.f12130e);
                            ka.r rVar6 = new ka.r(rVar2.d, 0, rVar2.f12130e);
                            rVar6.j(44);
                            int iE = rVar6.e(3);
                            rVar6.i();
                            int iE2 = rVar6.e(2);
                            boolean zD = rVar6.d();
                            int iE3 = rVar6.e(5);
                            int i23 = 0;
                            int i24 = 0;
                            for (int i25 = 32; i23 < i25; i25 = 32) {
                                if (rVar6.d()) {
                                    i24 |= 1 << i23;
                                }
                                i23++;
                            }
                            int[] iArr = new int[6];
                            for (int i26 = 0; i26 < 6; i26++) {
                                iArr[i26] = rVar6.e(8);
                            }
                            int iE4 = rVar6.e(8);
                            int i27 = 0;
                            for (int i28 = 0; i28 < iE; i28++) {
                                if (rVar6.d()) {
                                    i27 += 89;
                                }
                                if (rVar6.d()) {
                                    i27 += 8;
                                }
                            }
                            rVar6.j(i27);
                            if (iE > 0) {
                                rVar6.j((8 - iE) * 2);
                            }
                            rVar6.f();
                            int iF = rVar6.f();
                            if (iF == 3) {
                                rVar6.i();
                            }
                            int iF2 = rVar6.f();
                            int iF3 = rVar6.f();
                            if (rVar6.d()) {
                                int iF4 = rVar6.f();
                                int iF5 = rVar6.f();
                                int iF6 = rVar6.f();
                                int iF7 = rVar6.f();
                                iF2 -= (iF4 + iF5) * ((iF == 1 || iF == 2) ? 2 : 1);
                                iF3 -= (iF6 + iF7) * (iF == 1 ? 2 : 1);
                            }
                            rVar6.f();
                            rVar6.f();
                            int iF8 = rVar6.f();
                            for (int i29 = rVar6.d() ? 0 : iE; i29 <= iE; i29++) {
                                rVar6.f();
                                rVar6.f();
                                rVar6.f();
                            }
                            rVar6.f();
                            rVar6.f();
                            rVar6.f();
                            rVar6.f();
                            rVar6.f();
                            rVar6.f();
                            if (rVar6.d() && rVar6.d()) {
                                int i30 = 0;
                                for (int i31 = 4; i30 < i31; i31 = 4) {
                                    int i32 = 6;
                                    int i33 = 0;
                                    while (i33 < i32) {
                                        if (rVar6.d()) {
                                            int iMin = Math.min(64, 1 << ((i30 << 1) + 4));
                                            if (i30 > 1) {
                                                rVar6.g();
                                            }
                                            for (int i34 = 0; i34 < iMin; i34++) {
                                                rVar6.g();
                                            }
                                        } else {
                                            rVar6.f();
                                        }
                                        i33 += i30 == 3 ? 3 : 1;
                                        i32 = 6;
                                        j13 = j13;
                                    }
                                    i30++;
                                }
                            }
                            j10 = j13;
                            rVar6.j(2);
                            if (rVar6.d()) {
                                rVar6.j(8);
                                rVar6.f();
                                rVar6.f();
                                rVar6.i();
                            }
                            boolean zD2 = false;
                            int i35 = 0;
                            int i36 = 0;
                            for (int iF9 = rVar6.f(); i35 < iF9; iF9 = iF9) {
                                if (i35 != 0) {
                                    zD2 = rVar6.d();
                                }
                                if (zD2) {
                                    rVar6.i();
                                    rVar6.f();
                                    for (int i37 = 0; i37 <= i36; i37++) {
                                        if (rVar6.d()) {
                                            rVar6.i();
                                        }
                                    }
                                } else {
                                    int iF10 = rVar6.f();
                                    int iF11 = rVar6.f();
                                    int i38 = iF10 + iF11;
                                    for (int i39 = 0; i39 < iF10; i39++) {
                                        rVar6.f();
                                        rVar6.i();
                                    }
                                    for (int i40 = 0; i40 < iF11; i40++) {
                                        rVar6.f();
                                        rVar6.i();
                                    }
                                    i36 = i38;
                                }
                                i35++;
                            }
                            if (rVar6.d()) {
                                for (int i41 = 0; i41 < rVar6.f(); i41++) {
                                    rVar6.j(iF8 + 4 + 1);
                                }
                            }
                            rVar6.j(2);
                            float f10 = 1.0f;
                            if (rVar6.d()) {
                                if (rVar6.d()) {
                                    int iE5 = rVar6.e(8);
                                    if (iE5 == 255) {
                                        int iE6 = rVar6.e(16);
                                        int iE7 = rVar6.e(16);
                                        if (iE6 != 0 && iE7 != 0) {
                                            f10 = iE6 / iE7;
                                        }
                                    } else {
                                        float[] fArr = ka.o.f13408b;
                                        if (iE5 < 17) {
                                            f10 = fArr[iE5];
                                        } else {
                                            a.a.m(46, "Unexpected aspect_ratio_idc value: ", iE5, "H265Reader");
                                        }
                                    }
                                }
                                if (rVar6.d()) {
                                    rVar6.i();
                                }
                                if (rVar6.d()) {
                                    rVar6.j(4);
                                    if (rVar6.d()) {
                                        rVar6.j(24);
                                    }
                                }
                                if (rVar6.d()) {
                                    rVar6.f();
                                    rVar6.f();
                                }
                                rVar6.i();
                                if (rVar6.d()) {
                                    iF3 *= 2;
                                }
                            }
                            String strG = a0.a.g(iE2, zD, iE3, i24, iArr, iE4);
                            j0.a aVar3 = new j0.a();
                            aVar3.f6196a = str;
                            aVar3.f6205k = "video/hevc";
                            aVar3.f6202h = strG;
                            aVar3.f6210p = iF2;
                            aVar3.f6211q = iF3;
                            aVar3.t = f10;
                            aVar3.f6207m = Collections.singletonList(bArr3);
                            wVar.d(new j0(aVar3));
                            this.f12070e = true;
                        } else {
                            j12 = j12;
                            rVar3 = rVar3;
                            j10 = j13;
                        }
                    }
                    rVar4 = this.f12075j;
                    zB = rVar4.b(i20);
                    zVar = this.f12067a;
                    qVar2 = this.f12079n;
                    if (zB) {
                        qVar2.z(ka.o.e(rVar4.f12130e, rVar4.d), rVar4.d);
                        qVar2.C(5);
                        j11 = j10;
                        y8.b.a(j11, qVar2, zVar.f12176b);
                    } else {
                        j11 = j10;
                    }
                    rVar5 = this.f12076k;
                    if (rVar5.b(i20)) {
                        qVar2.z(ka.o.e(rVar5.f12130e, rVar5.d), rVar5.d);
                        qVar2.C(5);
                        y8.b.a(j11, qVar2, zVar.f12176b);
                    }
                    long j16 = this.f12078m;
                    aVar = this.d;
                    boolean z15 = this.f12070e;
                    aVar.f12085g = false;
                    aVar.f12086h = false;
                    aVar.f12083e = j16;
                    aVar.d = 0;
                    long j17 = j12;
                    aVar.f12081b = j17;
                    if (i17 >= 32 || i17 == 40) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        z12 = false;
                    } else {
                        if (aVar.f12087i || aVar.f12088j) {
                            z12 = false;
                        } else {
                            if (z15) {
                                long j18 = aVar.f12090l;
                                if (j18 == -9223372036854775807L) {
                                    z12 = false;
                                } else {
                                    boolean z16 = aVar.f12091m;
                                    int i42 = (int) (j17 - aVar.f12089k);
                                    z12 = false;
                                    aVar.f12080a.c(j18, z16 ? 1 : 0, i42, i19, null);
                                }
                            } else {
                                z12 = false;
                            }
                            aVar.f12087i = z12;
                        }
                        if ((32 > i17 && i17 <= 35) || i17 == 39) {
                            aVar.f12086h = !aVar.f12088j;
                            aVar.f12088j = true;
                        }
                    }
                    if (i17 >= 16 || i17 > 21) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    aVar.f12082c = z13;
                    if (z13 || i17 <= 9) {
                        z12 = true;
                    }
                    aVar.f12084f = z12;
                    if (!this.f12070e) {
                        rVar3.d(i17);
                        rVar2.d(i17);
                        rVar.d(i17);
                    }
                    rVar4.d(i17);
                    rVar5.d(i17);
                    i13 = i10;
                    bArr2 = bArr;
                    i14 = i11;
                }
                i10 = i13;
                bArr = bArr2;
                i11 = i16;
                i19 = i19;
                z10 = this.f12070e;
                rVar = this.f12074i;
                rVar2 = this.f12073h;
                rVar3 = this.f12072g;
                if (z10) {
                    rVar3.b(i20);
                    rVar2.b(i20);
                    rVar.b(i20);
                    if (!rVar3.f12129c) {
                        j12 = j12;
                        rVar3 = rVar3;
                        j10 = j13;
                    } else {
                        j12 = j12;
                        rVar3 = rVar3;
                        j10 = j13;
                    }
                } else {
                    j12 = j12;
                    rVar3 = rVar3;
                    j10 = j13;
                }
                rVar4 = this.f12075j;
                zB = rVar4.b(i20);
                zVar = this.f12067a;
                qVar2 = this.f12079n;
                if (zB) {
                    qVar2.z(ka.o.e(rVar4.f12130e, rVar4.d), rVar4.d);
                    qVar2.C(5);
                    j11 = j10;
                    y8.b.a(j11, qVar2, zVar.f12176b);
                } else {
                    j11 = j10;
                }
                rVar5 = this.f12076k;
                if (rVar5.b(i20)) {
                    qVar2.z(ka.o.e(rVar5.f12130e, rVar5.d), rVar5.d);
                    qVar2.C(5);
                    y8.b.a(j11, qVar2, zVar.f12176b);
                }
                long j19 = this.f12078m;
                aVar = this.d;
                boolean z17 = this.f12070e;
                aVar.f12085g = false;
                aVar.f12086h = false;
                aVar.f12083e = j19;
                aVar.d = 0;
                long j110 = j12;
                aVar.f12081b = j110;
                if (i17 >= 32) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (z11) {
                    if (aVar.f12087i) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if ((32 > i17 && i17 <= 35) || i17 == 39) {
                        aVar.f12086h = !aVar.f12088j;
                        aVar.f12088j = true;
                    }
                } else {
                    z12 = false;
                }
                if (i17 >= 16) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                aVar.f12082c = z13;
                if (z13) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                aVar.f12084f = z12;
                if (!this.f12070e) {
                    rVar3.d(i17);
                    rVar2.d(i17);
                    rVar.d(i17);
                }
                rVar4.d(i17);
                rVar5.d(i17);
                i13 = i10;
                bArr2 = bArr;
                i14 = i11;
            }
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f12078m = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f12068b = dVar.f11927e;
        dVar.b();
        y8.w wVarR = jVar.r(dVar.d, 2);
        this.f12069c = wVarR;
        this.d = new a(wVarR);
        this.f12067a.a(jVar, dVar);
    }
}
