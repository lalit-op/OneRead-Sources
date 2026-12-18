package h9;

import android.util.SparseArray;
import com.google.android.exoplayer2.j0;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f12021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12023c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f12026g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f12028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y8.w f12029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f12030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12031l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12033n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f12027h = new boolean[3];
    public final r d = new r(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f12024e = new r(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f12025f = new r(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f12032m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ka.q f12034o = new ka.q();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y8.w f12035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f12036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f12037c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ka.r f12039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte[] f12040g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12041h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12042i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f12043j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f12045l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f12049p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f12050q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f12051r;
        public final SparseArray<ka.o.c> d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<ka.o.b> f12038e = new SparseArray<>();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public C0129a f12046m = new C0129a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public C0129a f12047n = new C0129a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12044k = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f12048o = false;

        /* JADX INFO: renamed from: h9.m$a$a, reason: collision with other inner class name */
        public static final class C0129a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f12052a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f12053b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public ka.o.c f12054c;
            public int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f12055e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f12056f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f12057g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f12058h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public boolean f12059i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f12060j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean f12061k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f12062l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f12063m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public int f12064n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int f12065o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public int f12066p;
        }

        public a(y8.w wVar, boolean z10, boolean z11) {
            this.f12035a = wVar;
            this.f12036b = z10;
            this.f12037c = z11;
            byte[] bArr = new byte[128];
            this.f12040g = bArr;
            this.f12039f = new ka.r(bArr, 0, 0);
            C0129a c0129a = this.f12047n;
            c0129a.f12053b = false;
            c0129a.f12052a = false;
        }
    }

    public m(z zVar, boolean z10, boolean z11) {
        this.f12021a = zVar;
        this.f12022b = z10;
        this.f12023c = z11;
    }

    @Override // h9.j
    public final void a() {
        this.f12026g = 0L;
        this.f12033n = false;
        this.f12032m = -9223372036854775807L;
        ka.o.a(this.f12027h);
        this.d.c();
        this.f12024e.c();
        this.f12025f.c();
        a aVar = this.f12030k;
        if (aVar != null) {
            aVar.f12044k = false;
            aVar.f12048o = false;
            a.C0129a c0129a = aVar.f12047n;
            c0129a.f12053b = false;
            c0129a.f12052a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:58:0x0103  */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    /* JADX WARN: Code duplicated, block: B:68:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x013a  */
    /* JADX WARN: Code duplicated, block: B:90:0x015b  */
    @RequiresNonNull({"sampleReader"})
    public final void b(int i10, int i11, byte[] bArr) {
        boolean zD;
        boolean zD2;
        boolean z10;
        boolean z11;
        int iF;
        boolean z12;
        int i12;
        int iG;
        int iG2;
        int i13;
        int i14;
        int i15;
        int iE;
        int i16;
        int iG3;
        if (!this.f12031l || this.f12030k.f12037c) {
            this.d.a(i10, i11, bArr);
            this.f12024e.a(i10, i11, bArr);
        }
        this.f12025f.a(i10, i11, bArr);
        a aVar = this.f12030k;
        if (aVar.f12044k) {
            int i17 = i11 - i10;
            byte[] bArr2 = aVar.f12040g;
            int length = bArr2.length;
            int i18 = aVar.f12041h + i17;
            if (length < i18) {
                aVar.f12040g = Arrays.copyOf(bArr2, i18 * 2);
            }
            System.arraycopy(bArr, i10, aVar.f12040g, aVar.f12041h, i17);
            int i19 = aVar.f12041h + i17;
            aVar.f12041h = i19;
            byte[] bArr3 = aVar.f12040g;
            ka.r rVar = aVar.f12039f;
            rVar.f13439a = bArr3;
            rVar.f13441c = 0;
            rVar.f13440b = i19;
            rVar.d = 0;
            rVar.a();
            if (rVar.b(8)) {
                rVar.i();
                int iE2 = rVar.e(2);
                rVar.j(5);
                if (rVar.c()) {
                    rVar.f();
                    if (rVar.c()) {
                        int iF2 = rVar.f();
                        if (!aVar.f12037c) {
                            aVar.f12044k = false;
                            a.C0129a c0129a = aVar.f12047n;
                            c0129a.f12055e = iF2;
                            c0129a.f12053b = true;
                            return;
                        }
                        if (rVar.c()) {
                            int iF3 = rVar.f();
                            SparseArray<ka.o.b> sparseArray = aVar.f12038e;
                            if (sparseArray.indexOfKey(iF3) < 0) {
                                aVar.f12044k = false;
                                return;
                            }
                            ka.o.b bVar = sparseArray.get(iF3);
                            ka.o.c cVar = aVar.d.get(bVar.f13416a);
                            if (cVar.f13424h) {
                                if (!rVar.b(2)) {
                                    return;
                                } else {
                                    rVar.j(2);
                                }
                            }
                            int i20 = cVar.f13426j;
                            if (rVar.b(i20)) {
                                int iE3 = rVar.e(i20);
                                if (!cVar.f13425i) {
                                    if (rVar.b(1)) {
                                        zD = rVar.d();
                                        if (zD) {
                                            if (!rVar.b(1)) {
                                                return;
                                            }
                                            zD2 = rVar.d();
                                            z10 = true;
                                        }
                                        if (aVar.f12042i == 5) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            iF = 0;
                                        } else if (!rVar.c()) {
                                            return;
                                        } else {
                                            iF = rVar.f();
                                        }
                                        z12 = bVar.f13417b;
                                        i12 = cVar.f13427k;
                                        if (i12 == 0) {
                                            i16 = cVar.f13428l;
                                            if (!rVar.b(i16)) {
                                                return;
                                            }
                                            iE = rVar.e(i16);
                                            if (z12 || zD) {
                                                iG3 = 0;
                                            } else if (!rVar.c()) {
                                                return;
                                            } else {
                                                iG3 = rVar.g();
                                            }
                                            i14 = iG3;
                                            i15 = 0;
                                            i13 = 0;
                                        } else {
                                            if (i12 == 1 || cVar.f13429m) {
                                                iG = 0;
                                            } else {
                                                if (!rVar.c()) {
                                                    return;
                                                }
                                                iG = rVar.g();
                                                if (z12 && !zD) {
                                                    if (!rVar.c()) {
                                                        return;
                                                    } else {
                                                        iG2 = rVar.g();
                                                    }
                                                }
                                                i13 = iG2;
                                                i14 = 0;
                                                i15 = iG;
                                                iE = 0;
                                            }
                                            iG2 = 0;
                                            i13 = iG2;
                                            i14 = 0;
                                            i15 = iG;
                                            iE = 0;
                                        }
                                        a.C0129a c0129a2 = aVar.f12047n;
                                        c0129a2.f12054c = cVar;
                                        c0129a2.d = iE2;
                                        c0129a2.f12055e = iF2;
                                        c0129a2.f12056f = iE3;
                                        c0129a2.f12057g = iF3;
                                        c0129a2.f12058h = zD;
                                        c0129a2.f12059i = z10;
                                        c0129a2.f12060j = zD2;
                                        c0129a2.f12061k = z11;
                                        c0129a2.f12062l = iF;
                                        c0129a2.f12063m = iE;
                                        c0129a2.f12064n = i14;
                                        c0129a2.f12065o = i15;
                                        c0129a2.f12066p = i13;
                                        c0129a2.f12052a = true;
                                        c0129a2.f12053b = true;
                                        aVar.f12044k = false;
                                    }
                                    return;
                                }
                                zD = false;
                                zD2 = false;
                                z10 = false;
                                if (aVar.f12042i == 5) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    iF = 0;
                                } else if (!rVar.c()) {
                                    return;
                                } else {
                                    iF = rVar.f();
                                }
                                z12 = bVar.f13417b;
                                i12 = cVar.f13427k;
                                if (i12 == 0) {
                                    i16 = cVar.f13428l;
                                    if (!rVar.b(i16)) {
                                        return;
                                    }
                                    iE = rVar.e(i16);
                                    if (z12) {
                                        iG3 = 0;
                                    } else {
                                        iG3 = 0;
                                    }
                                    i14 = iG3;
                                    i15 = 0;
                                    i13 = 0;
                                } else {
                                    if (i12 == 1) {
                                        iG = 0;
                                        iG2 = 0;
                                    } else {
                                        iG = 0;
                                        iG2 = 0;
                                    }
                                    i13 = iG2;
                                    i14 = 0;
                                    i15 = iG;
                                    iE = 0;
                                }
                                a.C0129a c0129a3 = aVar.f12047n;
                                c0129a3.f12054c = cVar;
                                c0129a3.d = iE2;
                                c0129a3.f12055e = iF2;
                                c0129a3.f12056f = iE3;
                                c0129a3.f12057g = iF3;
                                c0129a3.f12058h = zD;
                                c0129a3.f12059i = z10;
                                c0129a3.f12060j = zD2;
                                c0129a3.f12061k = z11;
                                c0129a3.f12062l = iF;
                                c0129a3.f12063m = iE;
                                c0129a3.f12064n = i14;
                                c0129a3.f12065o = i15;
                                c0129a3.f12066p = i13;
                                c0129a3.f12052a = true;
                                c0129a3.f12053b = true;
                                aVar.f12044k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0204  */
    /* JADX WARN: Code duplicated, block: B:92:0x021d  */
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
        byte[] bArr;
        int i12;
        int i13;
        long j10;
        int i14;
        long j11;
        int i15;
        int i16;
        int i17;
        boolean z10;
        int i18;
        int i19;
        boolean z11;
        ka.a.f(this.f12029j);
        int i20 = ka.z.f13456a;
        int i21 = qVar.f13437b;
        int i22 = qVar.f13438c;
        byte[] bArr2 = qVar.f13436a;
        int i23 = i22 - i21;
        this.f12026g += (long) i23;
        this.f12029j.b(i23, qVar);
        while (true) {
            int iB = ka.o.b(bArr2, i21, i22, this.f12027h);
            if (iB == i22) {
                b(i21, i22, bArr2);
                return;
            }
            int i24 = iB + 3;
            int i25 = bArr2[i24] & 31;
            int i26 = iB - i21;
            if (i26 > 0) {
                b(i21, iB, bArr2);
            }
            int i27 = i22 - iB;
            long j12 = this.f12026g - ((long) i27);
            int i28 = i26 < 0 ? -i26 : 0;
            long j13 = this.f12032m;
            boolean z12 = this.f12031l;
            r rVar = this.f12024e;
            r rVar2 = this.d;
            if (!z12 || this.f12030k.f12037c) {
                rVar2.b(i28);
                rVar.b(i28);
                if (this.f12031l) {
                    i10 = i27;
                    i11 = i22;
                    bArr = bArr2;
                    i12 = i24;
                    i13 = i25;
                    if (rVar2.f12129c) {
                        ka.o.c cVarD = ka.o.d(3, rVar2.f12130e, rVar2.d);
                        this.f12030k.d.append(cVarD.d, cVarD);
                        rVar2.c();
                    } else if (rVar.f12129c) {
                        ka.r rVar3 = new ka.r(rVar.d, 4, rVar.f12130e);
                        int iF = rVar3.f();
                        int iF2 = rVar3.f();
                        rVar3.i();
                        this.f12030k.f12038e.append(iF, new ka.o.b(iF, iF2, rVar3.d()));
                    }
                } else if (rVar2.f12129c && rVar.f12129c) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(rVar2.d, rVar2.f12130e));
                    arrayList.add(Arrays.copyOf(rVar.d, rVar.f12130e));
                    i11 = i22;
                    ka.o.c cVarD2 = ka.o.d(3, rVar2.f12130e, rVar2.d);
                    bArr = bArr2;
                    i12 = i24;
                    ka.r rVar4 = new ka.r(rVar.d, 4, rVar.f12130e);
                    int iF3 = rVar4.f();
                    int iF4 = rVar4.f();
                    rVar4.i();
                    ka.o.b bVar = new ka.o.b(iF3, iF4, rVar4.d());
                    i13 = i25;
                    String strF = a0.a.f(cVarD2.f13418a, cVarD2.f13419b, cVarD2.f13420c);
                    y8.w wVar = this.f12029j;
                    j0.a aVar = new j0.a();
                    i10 = i27;
                    aVar.f6196a = this.f12028i;
                    aVar.f6205k = "video/avc";
                    aVar.f6202h = strF;
                    aVar.f6210p = cVarD2.f13421e;
                    aVar.f6211q = cVarD2.f13422f;
                    aVar.t = cVarD2.f13423g;
                    aVar.f6207m = arrayList;
                    wVar.d(new j0(aVar));
                    this.f12031l = true;
                    this.f12030k.d.append(cVarD2.d, cVarD2);
                    this.f12030k.f12038e.append(iF3, bVar);
                    rVar2.c();
                } else {
                    i10 = i27;
                    i11 = i22;
                    bArr = bArr2;
                    i12 = i24;
                    i13 = i25;
                }
                rVar.c();
            } else {
                i10 = i27;
                i11 = i22;
                bArr = bArr2;
                i12 = i24;
                i13 = i25;
            }
            r rVar5 = this.f12025f;
            if (rVar5.b(i28)) {
                int iE = ka.o.e(rVar5.f12130e, rVar5.d);
                byte[] bArr3 = rVar5.d;
                ka.q qVar2 = this.f12034o;
                qVar2.z(iE, bArr3);
                qVar2.B(4);
                y8.b.a(j13, qVar2, this.f12021a.f12176b);
            }
            a aVar2 = this.f12030k;
            boolean z13 = this.f12031l;
            boolean z14 = this.f12033n;
            if (aVar2.f12042i == 9) {
                if (z13 && aVar2.f12048o) {
                    j10 = aVar2.f12043j;
                    i14 = i10 + ((int) (j12 - j10));
                    j11 = aVar2.f12050q;
                    if (j11 != -9223372036854775807L) {
                        aVar2.f12035a.c(j11, aVar2.f12051r ? 1 : 0, (int) (j10 - aVar2.f12049p), i14, null);
                    }
                }
                aVar2.f12049p = aVar2.f12043j;
                aVar2.f12050q = aVar2.f12045l;
                aVar2.f12051r = false;
                aVar2.f12048o = true;
            } else if (aVar2.f12037c) {
                a.C0129a c0129a = aVar2.f12047n;
                a.C0129a c0129a2 = aVar2.f12046m;
                if (c0129a.f12052a) {
                    if (c0129a2.f12052a) {
                        ka.o.c cVar = c0129a.f12054c;
                        ka.a.f(cVar);
                        ka.o.c cVar2 = c0129a2.f12054c;
                        ka.a.f(cVar2);
                        if (c0129a.f12056f == c0129a2.f12056f && c0129a.f12057g == c0129a2.f12057g && c0129a.f12058h == c0129a2.f12058h && ((!c0129a.f12059i || !c0129a2.f12059i || c0129a.f12060j == c0129a2.f12060j) && ((i18 = c0129a.d) == (i19 = c0129a2.d) || (i18 != 0 && i19 != 0)))) {
                            int i29 = cVar2.f13427k;
                            int i30 = cVar.f13427k;
                            z10 = (i30 == 0 && i29 == 0 && !(c0129a.f12063m == c0129a2.f12063m && c0129a.f12064n == c0129a2.f12064n)) || (i30 == 1 && i29 == 1 && !(c0129a.f12065o == c0129a2.f12065o && c0129a.f12066p == c0129a2.f12066p)) || (z11 = c0129a.f12061k) != c0129a2.f12061k || (z11 && c0129a.f12062l != c0129a2.f12062l);
                        }
                    }
                }
                if (z10) {
                    if (z13) {
                        j10 = aVar2.f12043j;
                        i14 = i10 + ((int) (j12 - j10));
                        j11 = aVar2.f12050q;
                        if (j11 != -9223372036854775807L) {
                            aVar2.f12035a.c(j11, aVar2.f12051r ? 1 : 0, (int) (j10 - aVar2.f12049p), i14, null);
                        }
                    }
                    aVar2.f12049p = aVar2.f12043j;
                    aVar2.f12050q = aVar2.f12045l;
                    aVar2.f12051r = false;
                    aVar2.f12048o = true;
                }
            }
            if (aVar2.f12036b) {
                a.C0129a c0129a3 = aVar2.f12047n;
                z14 = c0129a3.f12053b && ((i17 = c0129a3.f12055e) == 7 || i17 == 2);
            }
            boolean z15 = aVar2.f12051r;
            int i31 = aVar2.f12042i;
            boolean z16 = z15 | (i31 == 5 || (z14 && i31 == 1));
            aVar2.f12051r = z16;
            if (z16) {
                this.f12033n = false;
            }
            long j14 = this.f12032m;
            if (!this.f12031l || this.f12030k.f12037c) {
                i15 = i13;
                rVar2.d(i15);
                rVar.d(i15);
            } else {
                i15 = i13;
            }
            rVar5.d(i15);
            a aVar3 = this.f12030k;
            aVar3.f12042i = i15;
            aVar3.f12045l = j14;
            aVar3.f12043j = j12;
            if (aVar3.f12036b) {
                i16 = 1;
                if (i15 == 1) {
                    a.C0129a c0129a4 = aVar3.f12046m;
                    aVar3.f12046m = aVar3.f12047n;
                    aVar3.f12047n = c0129a4;
                    c0129a4.f12053b = false;
                    c0129a4.f12052a = false;
                    aVar3.f12041h = 0;
                    aVar3.f12044k = true;
                }
                i22 = i11;
                bArr2 = bArr;
                i21 = i12;
            } else {
                i16 = 1;
            }
            if (aVar3.f12037c && (i15 == 5 || i15 == i16 || i15 == 2)) {
                a.C0129a c0129a5 = aVar3.f12046m;
                aVar3.f12046m = aVar3.f12047n;
                aVar3.f12047n = c0129a5;
                c0129a5.f12053b = false;
                c0129a5.f12052a = false;
                aVar3.f12041h = 0;
                aVar3.f12044k = true;
            }
            i22 = i11;
            bArr2 = bArr;
            i21 = i12;
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f12032m = j10;
        }
        this.f12033n = ((i10 & 2) != 0) | this.f12033n;
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f12028i = dVar.f11927e;
        dVar.b();
        y8.w wVarR = jVar.r(dVar.d, 2);
        this.f12029j = wVarR;
        this.f12030k = new a(wVarR, this.f12022b, this.f12023c);
        this.f12021a.a(jVar, dVar);
    }
}
