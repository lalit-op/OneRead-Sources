package h9;

import android.util.Pair;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final double[] f11978q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y8.w f11980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f11981c;
    public final ka.q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f11982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f11983f = new boolean[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f11984g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f11991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11993p;

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f11994e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11997c;
        public byte[] d = new byte[128];

        public final void a(int i10, int i11, byte[] bArr) {
            if (this.f11995a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i13 = this.f11996b;
                if (length < i13 + i12) {
                    this.d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.d, this.f11996b, i12);
                this.f11996b += i12;
            }
        }
    }

    public k(e0 e0Var) {
        ka.q qVar;
        this.f11981c = e0Var;
        if (e0Var != null) {
            this.f11982e = new r(ShapeTypes.MATH_MULTIPLY);
            qVar = new ka.q();
        } else {
            qVar = null;
            this.f11982e = null;
        }
        this.d = qVar;
        this.f11989l = -9223372036854775807L;
        this.f11991n = -9223372036854775807L;
    }

    @Override // h9.j
    public final void a() {
        ka.o.a(this.f11983f);
        a aVar = this.f11984g;
        aVar.f11995a = false;
        aVar.f11996b = 0;
        aVar.f11997c = 0;
        r rVar = this.f11982e;
        if (rVar != null) {
            rVar.c();
        }
        this.f11985h = 0L;
        this.f11986i = false;
        this.f11989l = -9223372036854775807L;
        this.f11991n = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179  */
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
        a aVar;
        r rVar;
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        float f10;
        int i14;
        float f11;
        int i15;
        long j10;
        ka.q qVar2 = qVar;
        ka.a.f(this.f11980b);
        int i16 = qVar2.f13437b;
        int i17 = qVar2.f13438c;
        byte[] bArr = qVar2.f13436a;
        int i18 = i17 - i16;
        this.f11985h += (long) i18;
        this.f11980b.b(i18, qVar2);
        while (true) {
            int iB = ka.o.b(bArr, i16, i17, this.f11983f);
            aVar = this.f11984g;
            rVar = this.f11982e;
            if (iB == i17) {
                break;
            }
            int i19 = iB + 3;
            int i20 = qVar2.f13436a[i19] & 255;
            int i21 = iB - i16;
            if (this.f11987j) {
                i16 = i16;
            } else {
                if (i21 > 0) {
                    aVar.a(i16, iB, bArr);
                }
                int i22 = i21 < 0 ? -i21 : 0;
                if (aVar.f11995a) {
                    int i23 = aVar.f11996b - i22;
                    aVar.f11996b = i23;
                    if (aVar.f11997c == 0 && i20 == 181) {
                        aVar.f11997c = i23;
                    } else {
                        aVar.f11995a = false;
                        z10 = true;
                    }
                    if (z10) {
                        String str = this.f11979a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(aVar.d, aVar.f11996b);
                        int i24 = bArrCopyOf[4] & 255;
                        int i25 = bArrCopyOf[5] & 255;
                        i11 = (i24 << 4) | (i25 >> 4);
                        i12 = (bArrCopyOf[6] & 255) | ((i25 & 15) << 8);
                        i13 = (bArrCopyOf[7] & 240) >> 4;
                        if (i13 != 2) {
                            f10 = i12 * 4;
                            i14 = i11 * 3;
                        } else if (i13 != 3) {
                            if (i13 != 4) {
                                f11 = 1.0f;
                            } else {
                                f10 = i12 * ShapeTypes.CLOUD;
                                i14 = i11 * 100;
                            }
                            j0.a aVar2 = new j0.a();
                            aVar2.f6196a = str;
                            aVar2.f6205k = "video/mpeg2";
                            aVar2.f6210p = i11;
                            aVar2.f6211q = i12;
                            aVar2.t = f11;
                            aVar2.f6207m = Collections.singletonList(bArrCopyOf);
                            j0 j0Var = new j0(aVar2);
                            i15 = (bArrCopyOf[7] & 15) - 1;
                            if (i15 >= 0 || i15 >= 8) {
                                i16 = i16;
                                j10 = 0;
                            } else {
                                double d = f11978q[i15];
                                byte b10 = bArrCopyOf[aVar.f11997c + 9];
                                int i26 = (b10 & 96) >> 5;
                                int i27 = b10 & 31;
                                if (i26 != i27) {
                                    d *= (((double) i26) + 1.0d) / ((double) (i27 + 1));
                                }
                                j10 = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(j0Var, Long.valueOf(j10));
                            this.f11980b.d((j0) pairCreate.first);
                            this.f11988k = ((Long) pairCreate.second).longValue();
                            this.f11987j = true;
                        } else {
                            f10 = i12 * 16;
                            i14 = i11 * 9;
                        }
                        f11 = f10 / i14;
                        j0.a aVar3 = new j0.a();
                        aVar3.f6196a = str;
                        aVar3.f6205k = "video/mpeg2";
                        aVar3.f6210p = i11;
                        aVar3.f6211q = i12;
                        aVar3.t = f11;
                        aVar3.f6207m = Collections.singletonList(bArrCopyOf);
                        j0 j0Var2 = new j0(aVar3);
                        i15 = (bArrCopyOf[7] & 15) - 1;
                        if (i15 >= 0) {
                            i16 = i16;
                            j10 = 0;
                        } else {
                            i16 = i16;
                            j10 = 0;
                        }
                        Pair pairCreate2 = Pair.create(j0Var2, Long.valueOf(j10));
                        this.f11980b.d((j0) pairCreate2.first);
                        this.f11988k = ((Long) pairCreate2.second).longValue();
                        this.f11987j = true;
                    } else {
                        i16 = i16;
                    }
                } else if (i20 == 179) {
                    aVar.f11995a = true;
                }
                aVar.a(0, 3, a.f11994e);
                z10 = false;
                if (z10) {
                    String str2 = this.f11979a;
                    str2.getClass();
                    byte[] bArrCopyOf2 = Arrays.copyOf(aVar.d, aVar.f11996b);
                    int i28 = bArrCopyOf2[4] & 255;
                    int i29 = bArrCopyOf2[5] & 255;
                    i11 = (i28 << 4) | (i29 >> 4);
                    i12 = (bArrCopyOf2[6] & 255) | ((i29 & 15) << 8);
                    i13 = (bArrCopyOf2[7] & 240) >> 4;
                    if (i13 != 2) {
                        f10 = i12 * 4;
                        i14 = i11 * 3;
                    } else if (i13 != 3) {
                        if (i13 != 4) {
                            f11 = 1.0f;
                        } else {
                            f10 = i12 * ShapeTypes.CLOUD;
                            i14 = i11 * 100;
                        }
                        j0.a aVar4 = new j0.a();
                        aVar4.f6196a = str2;
                        aVar4.f6205k = "video/mpeg2";
                        aVar4.f6210p = i11;
                        aVar4.f6211q = i12;
                        aVar4.t = f11;
                        aVar4.f6207m = Collections.singletonList(bArrCopyOf2);
                        j0 j0Var3 = new j0(aVar4);
                        i15 = (bArrCopyOf2[7] & 15) - 1;
                        if (i15 >= 0) {
                            i16 = i16;
                            j10 = 0;
                        } else {
                            i16 = i16;
                            j10 = 0;
                        }
                        Pair pairCreate3 = Pair.create(j0Var3, Long.valueOf(j10));
                        this.f11980b.d((j0) pairCreate3.first);
                        this.f11988k = ((Long) pairCreate3.second).longValue();
                        this.f11987j = true;
                    } else {
                        f10 = i12 * 16;
                        i14 = i11 * 9;
                    }
                    f11 = f10 / i14;
                    j0.a aVar5 = new j0.a();
                    aVar5.f6196a = str2;
                    aVar5.f6205k = "video/mpeg2";
                    aVar5.f6210p = i11;
                    aVar5.f6211q = i12;
                    aVar5.t = f11;
                    aVar5.f6207m = Collections.singletonList(bArrCopyOf2);
                    j0 j0Var4 = new j0(aVar5);
                    i15 = (bArrCopyOf2[7] & 15) - 1;
                    if (i15 >= 0) {
                        i16 = i16;
                        j10 = 0;
                    } else {
                        i16 = i16;
                        j10 = 0;
                    }
                    Pair pairCreate4 = Pair.create(j0Var4, Long.valueOf(j10));
                    this.f11980b.d((j0) pairCreate4.first);
                    this.f11988k = ((Long) pairCreate4.second).longValue();
                    this.f11987j = true;
                } else {
                    i16 = i16;
                }
            }
            if (rVar == null) {
                qVar2 = qVar;
            } else {
                if (i21 > 0) {
                    rVar.a(i16, iB, bArr);
                    i10 = 0;
                } else {
                    i10 = -i21;
                }
                if (rVar.b(i10)) {
                    int iE = ka.o.e(rVar.f12130e, rVar.d);
                    int i30 = ka.z.f13456a;
                    byte[] bArr2 = rVar.d;
                    ka.q qVar3 = this.d;
                    qVar3.z(iE, bArr2);
                    this.f11981c.a(this.f11991n, qVar3);
                }
                if (i20 == 178) {
                    qVar2 = qVar;
                    if (qVar2.f13436a[iB + 2] == 1) {
                        rVar.d(i20);
                    }
                } else {
                    qVar2 = qVar;
                }
            }
            if (i20 == 0 || i20 == 179) {
                int i31 = i17 - iB;
                if (this.f11993p && this.f11987j) {
                    long j11 = this.f11991n;
                    if (j11 != -9223372036854775807L) {
                        this.f11980b.c(j11, this.f11992o ? 1 : 0, ((int) (this.f11985h - this.f11990m)) - i31, i31, null);
                    }
                }
                if (!this.f11986i || this.f11993p) {
                    this.f11990m = this.f11985h - ((long) i31);
                    long j12 = this.f11989l;
                    if (j12 == -9223372036854775807L) {
                        long j13 = this.f11991n;
                        j12 = j13 != -9223372036854775807L ? j13 + this.f11988k : -9223372036854775807L;
                    }
                    this.f11991n = j12;
                    this.f11992o = false;
                    this.f11989l = -9223372036854775807L;
                    this.f11986i = true;
                }
                this.f11993p = i20 == 0;
            } else if (i20 == 184) {
                this.f11992o = true;
            }
            i16 = i19;
        }
        if (!this.f11987j) {
            aVar.a(i16, i17, bArr);
        }
        if (rVar != null) {
            rVar.a(i16, i17, bArr);
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        this.f11989l = j10;
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11979a = dVar.f11927e;
        dVar.b();
        this.f11980b = jVar.r(dVar.d, 2);
        e0 e0Var = this.f11981c;
        if (e0Var != null) {
            e0Var.b(jVar, dVar);
        }
    }
}
