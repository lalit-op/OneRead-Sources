package e9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.io.EOFException;
import ka.q;
import ka.z;
import n4.m;
import p9.l;
import v8.n;
import y8.h;
import y8.i;
import y8.j;
import y8.r;
import y8.t;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f10733u = new m(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f10736c;
    public final n.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y8.q f10737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f10738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y8.g f10739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f10740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f10741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w f10742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k9.a f10744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f10745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f10749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10751s;
    public long t;

    public d() {
        this(0);
    }

    public d(int i10) {
        this(-9223372036854775807L);
    }

    public d(long j10) {
        this.f10734a = 0;
        this.f10735b = j10;
        this.f10736c = new q(10);
        this.d = new n.a();
        this.f10737e = new y8.q();
        this.f10745m = -9223372036854775807L;
        this.f10738f = new r();
        y8.g gVar = new y8.g();
        this.f10739g = gVar;
        this.f10742j = gVar;
    }

    public static long c(k9.a aVar) {
        if (aVar == null) {
            return -9223372036854775807L;
        }
        for (k9.a.b bVar : aVar.f13366a) {
            if (bVar instanceof l) {
                l lVar = (l) bVar;
                if (lVar.f15316a.equals("TLEN")) {
                    return z.A(Long.parseLong(lVar.f15326c));
                }
            }
        }
        return -9223372036854775807L;
    }

    public final a a(i iVar, boolean z10) {
        q qVar = this.f10736c;
        iVar.a(0, 4, qVar.f13436a);
        qVar.B(0);
        this.d.a(qVar.c());
        return new a(iVar.getLength(), iVar.getPosition(), this.d, z10);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0320  */
    /* JADX WARN: Code duplicated, block: B:146:0x0324  */
    /* JADX WARN: Code duplicated, block: B:147:0x0326  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:191:0x044d  */
    /* JADX WARN: Code duplicated, block: B:192:0x044f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0458  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // y8.h
    public final int b(i iVar, t tVar) throws ParserException {
        n.a aVar;
        int i10;
        d dVar;
        i iVar2;
        q qVar;
        int iA;
        int i11;
        int i12;
        int i13;
        int iC;
        e eVarA;
        y8.q qVar2;
        q qVar3;
        int iU;
        y8.q qVar4;
        c cVar;
        boolean z10;
        e eVarA2;
        long jC;
        long j10;
        y8.q qVar5;
        q qVar6;
        n.a aVar2;
        int iR;
        ka.a.f(this.f10741i);
        int i14 = z.f13456a;
        int i15 = this.f10743k;
        n.a aVar3 = this.d;
        if (i15 == 0) {
            try {
                h(iVar, false);
            } catch (EOFException unused) {
                aVar = aVar3;
                i10 = -1;
                dVar = this;
            }
        }
        e eVar = this.f10749q;
        q qVar7 = this.f10736c;
        if (eVar == null) {
            q qVar8 = new q(aVar3.f17070c);
            iVar.a(0, aVar3.f17070c, qVar8.f13436a);
            if ((aVar3.f17068a & 1) != 0) {
                if (aVar3.f17071e != 1) {
                    i13 = 36;
                } else {
                    i13 = 21;
                }
            } else if (aVar3.f17071e != 1) {
                i13 = 21;
            } else {
                i13 = 13;
            }
            if (qVar8.f13438c >= i13 + 4) {
                qVar8.B(i13);
                iC = qVar8.c();
                if (iC != 1483304551 && iC != 1231971951) {
                    if (qVar8.f13438c >= 40) {
                        qVar8.B(36);
                        if (qVar8.c() == 1447187017) {
                            iC = 1447187017;
                        } else {
                            iC = 0;
                        }
                    } else {
                        iC = 0;
                    }
                }
            } else if (qVar8.f13438c >= 40) {
                qVar8.B(36);
                if (qVar8.c() == 1447187017) {
                    iC = 1447187017;
                } else {
                    iC = 0;
                }
            } else {
                iC = 0;
            }
            y8.q qVar9 = this.f10737e;
            long jA = -1;
            String str = ", ";
            if (iC == 1483304551 || iC == 1231971951) {
                iVar2 = iVar;
                aVar = aVar3;
                long length = iVar.getLength();
                long position = iVar.getPosition();
                int i16 = aVar.f17073g;
                int i17 = aVar.d;
                int iC2 = qVar8.c();
                if ((iC2 & 1) != 1 || (iU = qVar8.u()) == 0) {
                    eVarA = null;
                } else {
                    long jE = z.E(iU, ((long) i16) * 1000000, i17);
                    if ((iC2 & 6) != 6) {
                        eVarA = new g(position, aVar.f17070c, jE, -1L, null);
                    } else {
                        long jS = qVar8.s();
                        long[] jArr = new long[100];
                        for (int i18 = 0; i18 < 100; i18++) {
                            jArr[i18] = qVar8.r();
                        }
                        if (length != -1) {
                            long j11 = position + jS;
                            if (length != j11) {
                                StringBuilder sb2 = new StringBuilder(67);
                                sb2.append("XING data size mismatch: ");
                                sb2.append(length);
                                sb2.append(", ");
                                sb2.append(j11);
                                Log.w("XingSeeker", sb2.toString());
                            }
                        }
                        eVarA = new g(position, aVar.f17070c, jE, jS, jArr);
                    }
                }
                qVar2 = qVar9;
                if (eVarA == null) {
                    qVar3 = qVar7;
                } else if ((qVar2.f19016a == -1 || qVar2.f19017b == -1) ? false : true) {
                    qVar3 = qVar7;
                } else {
                    iVar.i();
                    iVar2.g(i13 + ShapeTypes.FLOW_CHART_MANUAL_INPUT);
                    qVar3 = qVar7;
                    iVar2.a(0, 3, qVar3.f13436a);
                    qVar3.B(0);
                    int iT = qVar3.t();
                    int i19 = iT >> 12;
                    int i20 = iT & 4095;
                    if (i19 > 0 || i20 > 0) {
                        qVar2.f19016a = i19;
                        qVar2.f19017b = i20;
                    }
                }
                iVar2.j(aVar.f17070c);
                if (eVarA == null || eVarA.c() || iC != 1231971951) {
                    dVar = this;
                } else {
                    dVar = this;
                    eVarA = dVar.a(iVar2, false);
                }
            } else {
                if (iC == 1447187017) {
                    long length2 = iVar.getLength();
                    long position2 = iVar.getPosition();
                    qVar8.C(10);
                    int iC3 = qVar8.c();
                    if (iC3 <= 0) {
                        aVar2 = aVar3;
                        qVar5 = qVar9;
                        qVar6 = qVar7;
                    } else {
                        int i21 = aVar3.d;
                        qVar6 = qVar7;
                        long jE2 = z.E(iC3, ((long) (i21 >= 32000 ? 1152 : 576)) * 1000000, i21);
                        int iW = qVar8.w();
                        int iW2 = qVar8.w();
                        int iW3 = qVar8.w();
                        qVar8.C(2);
                        long j12 = position2 + ((long) aVar3.f17070c);
                        long[] jArr2 = new long[iW];
                        long[] jArr3 = new long[iW];
                        int i22 = 0;
                        aVar2 = aVar3;
                        qVar5 = qVar9;
                        long j13 = position2;
                        while (true) {
                            if (i22 >= iW) {
                                String str2 = str;
                                if (length2 != -1 && length2 != j13) {
                                    StringBuilder sb3 = new StringBuilder(67);
                                    sb3.append("VBRI data size mismatch: ");
                                    sb3.append(length2);
                                    sb3.append(str2);
                                    sb3.append(j13);
                                    Log.w("VbriSeeker", sb3.toString());
                                }
                                eVarA = new f(jArr2, jArr3, jE2, j13);
                                break;
                            }
                            long j14 = j12;
                            String str3 = str;
                            jArr2[i22] = (((long) i22) * jE2) / ((long) iW);
                            jArr3[i22] = Math.max(j13, j14);
                            if (iW3 == 1) {
                                iR = qVar8.r();
                            } else if (iW3 == 2) {
                                iR = qVar8.w();
                            } else if (iW3 == 3) {
                                iR = qVar8.t();
                            } else if (iW3 == 4) {
                                iR = qVar8.u();
                            }
                            j13 += (long) (iR * iW2);
                            i22++;
                            j12 = j14;
                            str = str3;
                        }
                        aVar = aVar2;
                        iVar2 = iVar;
                        iVar2.j(aVar.f17070c);
                    }
                    eVarA = null;
                    aVar = aVar2;
                    iVar2 = iVar;
                    iVar2.j(aVar.f17070c);
                } else {
                    iVar2 = iVar;
                    aVar = aVar3;
                    qVar5 = qVar9;
                    qVar6 = qVar7;
                    iVar.i();
                    eVarA = null;
                }
                dVar = this;
                qVar2 = qVar5;
                qVar3 = qVar6;
            }
            k9.a aVar4 = dVar.f10744l;
            long position3 = iVar.getPosition();
            if (aVar4 == null) {
                qVar4 = qVar2;
                qVar = qVar3;
                cVar = null;
                break;
            }
            k9.a.b[] bVarArr = aVar4.f13366a;
            int length3 = bVarArr.length;
            int i23 = 0;
            while (true) {
                if (i23 >= length3) {
                    qVar4 = qVar2;
                    qVar = qVar3;
                    cVar = null;
                    break;
                }
                k9.a.b bVar = bVarArr[i23];
                if (bVar instanceof p9.j) {
                    p9.j jVar = (p9.j) bVar;
                    long jC2 = c(aVar4);
                    int length4 = jVar.f15321e.length;
                    int i24 = length4 + 1;
                    long[] jArr4 = new long[i24];
                    long[] jArr5 = new long[i24];
                    jArr4[0] = position3;
                    jArr5[0] = 0;
                    int i25 = 1;
                    long j15 = 0;
                    while (i25 <= length4) {
                        int i26 = i25 - 1;
                        position3 += (long) (jVar.f15320c + jVar.f15321e[i26]);
                        j15 += (long) (jVar.d + jVar.f15322f[i26]);
                        jArr4[i25] = position3;
                        jArr5[i25] = j15;
                        i25++;
                        length4 = length4;
                        qVar2 = qVar2;
                        qVar3 = qVar3;
                    }
                    qVar4 = qVar2;
                    qVar = qVar3;
                    cVar = new c(jArr4, jArr5, jC2);
                    break;
                }
                i23++;
            }
            boolean z11 = dVar.f10750r;
            int i27 = dVar.f10734a;
            if (z11) {
                eVarA2 = new e.a();
            } else {
                e eVar2 = cVar;
                if ((i27 & 4) != 0) {
                    if (cVar != null) {
                        jC = cVar.f10732c;
                    } else {
                        if (eVarA != null) {
                            long jI = eVarA.i();
                            jA = eVarA.a();
                            j10 = jI;
                        } else {
                            jC = c(dVar.f10744l);
                        }
                        eVarA = new b(j10, iVar.getPosition(), jA);
                    }
                    j10 = jC;
                    eVarA = new b(j10, iVar.getPosition(), jA);
                } else {
                    if (cVar == null) {
                        if (eVarA == null) {
                            eVar2 = null;
                        }
                    }
                    if (eVar2 == null && (eVar2.c() || (i27 & 1) == 0)) {
                        eVarA2 = eVar2;
                    } else {
                        if ((i27 & 2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        eVarA2 = dVar.a(iVar2, z10);
                    }
                }
                eVar2 = eVarA;
                if (eVar2 == null) {
                    if ((i27 & 2) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    eVarA2 = dVar.a(iVar2, z10);
                } else {
                    if ((i27 & 2) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    eVarA2 = dVar.a(iVar2, z10);
                }
            }
            dVar.f10749q = eVarA2;
            dVar.f10740h.u(eVarA2);
            w wVar = dVar.f10742j;
            j0.a aVar5 = new j0.a();
            aVar5.f6205k = aVar.f17069b;
            aVar5.f6206l = 4096;
            aVar5.x = aVar.f17071e;
            aVar5.f6217y = aVar.d;
            y8.q qVar10 = qVar4;
            aVar5.A = qVar10.f19016a;
            aVar5.B = qVar10.f19017b;
            aVar5.f6203i = (i27 & 8) != 0 ? null : dVar.f10744l;
            wVar.d(new j0(aVar5));
            dVar.f10747o = iVar.getPosition();
        } else {
            iVar2 = iVar;
            aVar = aVar3;
            qVar = qVar7;
            dVar = this;
            if (dVar.f10747o != 0) {
                long position4 = iVar.getPosition();
                long j16 = dVar.f10747o;
                if (position4 < j16) {
                    iVar2.j((int) (j16 - position4));
                }
            }
        }
        if (dVar.f10748p == 0) {
            iVar.i();
            if (d(iVar)) {
                i12 = -1;
            } else {
                q qVar11 = qVar;
                qVar11.B(0);
                int iC4 = qVar11.c();
                if (!(((long) ((-128000) & iC4)) == (((long) dVar.f10743k) & (-128000))) || n.a(iC4) == -1) {
                    iVar2.j(1);
                    dVar.f10743k = 0;
                } else {
                    aVar.a(iC4);
                    if (dVar.f10745m == -9223372036854775807L) {
                        dVar.f10745m = dVar.f10749q.d(iVar.getPosition());
                        long j17 = dVar.f10735b;
                        if (j17 != -9223372036854775807L) {
                            dVar.f10745m = (j17 - dVar.f10749q.d(0L)) + dVar.f10745m;
                        }
                    }
                    dVar.f10748p = aVar.f17070c;
                    e eVar3 = dVar.f10749q;
                    if (eVar3 instanceof b) {
                        b bVar2 = (b) eVar3;
                        long j18 = (((dVar.f10746n + ((long) aVar.f17073g)) * 1000000) / ((long) aVar.d)) + dVar.f10745m;
                        long position5 = iVar.getPosition() + ((long) aVar.f17070c);
                        if (!bVar2.b(j18)) {
                            bVar2.f10728b.a(j18);
                            bVar2.f10729c.a(position5);
                        }
                        if (dVar.f10751s && bVar2.b(dVar.t)) {
                            dVar.f10751s = false;
                            dVar.f10742j = dVar.f10741i;
                        }
                    }
                    iA = dVar.f10742j.a(iVar2, dVar.f10748p, true);
                    if (iA == -1) {
                        i12 = -1;
                    } else {
                        i11 = dVar.f10748p - iA;
                        dVar.f10748p = i11;
                        if (i11 <= 0) {
                            dVar.f10742j.c(dVar.f10745m + ((dVar.f10746n * 1000000) / ((long) aVar.d)), 1, aVar.f17070c, 0, null);
                            dVar.f10746n += (long) aVar.f17073g;
                            dVar.f10748p = 0;
                        }
                    }
                }
                i12 = 0;
            }
            i10 = i12;
        } else {
            iA = dVar.f10742j.a(iVar2, dVar.f10748p, true);
            if (iA == -1) {
                i12 = -1;
            } else {
                i11 = dVar.f10748p - iA;
                dVar.f10748p = i11;
                if (i11 <= 0) {
                    dVar.f10742j.c(dVar.f10745m + ((dVar.f10746n * 1000000) / ((long) aVar.d)), 1, aVar.f17070c, 0, null);
                    dVar.f10746n += (long) aVar.f17073g;
                    dVar.f10748p = 0;
                }
                i12 = 0;
            }
            i10 = i12;
        }
        if (i10 == -1) {
            e eVar4 = dVar.f10749q;
            if (eVar4 instanceof b) {
                long j19 = ((dVar.f10746n * 1000000) / ((long) aVar.d)) + dVar.f10745m;
                if (eVar4.i() != j19) {
                    e eVar5 = dVar.f10749q;
                    ((b) eVar5).d = j19;
                    dVar.f10740h.u(eVar5);
                }
            }
        }
        return i10;
    }

    public final boolean d(i iVar) {
        e eVar = this.f10749q;
        if (eVar != null) {
            long jA = eVar.a();
            if (jA != -1 && iVar.f() > jA - 4) {
                return true;
            }
        }
        try {
            return !iVar.e(this.f10736c.f13436a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @Override // y8.h
    public final boolean e(i iVar) {
        return h(iVar, true);
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.f10743k = 0;
        this.f10745m = -9223372036854775807L;
        this.f10746n = 0L;
        this.f10748p = 0;
        this.t = j11;
        e eVar = this.f10749q;
        if (!(eVar instanceof b) || ((b) eVar).b(j11)) {
            return;
        }
        this.f10751s = true;
        this.f10742j = this.f10739g;
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f10740h = jVar;
        w wVarR = jVar.r(0, 1);
        this.f10741i = wVarR;
        this.f10742j = wVarR;
        this.f10740h.m();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab A[EDGE_INSN: B:64:0x00ab->B:53:0x00ab BREAK  A[LOOP:0: B:23:0x0049->B:65:0x0049], SYNTHETIC] */
    public final boolean h(i iVar, boolean z10) throws ParserException, EOFException {
        int iF;
        int iA;
        int i10;
        int i11 = z10 ? Variant.VT_RESERVED : 131072;
        iVar.i();
        if (iVar.getPosition() == 0) {
            k9.a aVarA = this.f10738f.a(iVar, (this.f10734a & 8) == 0 ? null : f10733u);
            this.f10744l = aVarA;
            if (aVarA != null) {
                this.f10737e.b(aVarA);
            }
            iF = (int) iVar.f();
            if (!z10) {
                iVar.j(iF);
            }
        } else {
            iF = 0;
        }
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (d(iVar)) {
                if (i13 > 0) {
                    break;
                }
                throw new EOFException();
            }
            q qVar = this.f10736c;
            qVar.B(0);
            int iC = qVar.c();
            if (i12 == 0) {
                iA = n.a(iC);
                if (iA != -1) {
                    i10 = i14 + 1;
                    if (i14 == i11) {
                        if (z10) {
                            return false;
                        }
                        throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                    }
                    if (z10) {
                        iVar.i();
                        iVar.g(iF + i10);
                    } else {
                        iVar.j(1);
                    }
                    i14 = i10;
                    i12 = 0;
                    i13 = 0;
                } else {
                    i13++;
                    if (i13 == 1) {
                        if (i13 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(iC);
                        i12 = iC;
                    }
                    iVar.g(iA - 4);
                }
            } else {
                if (((long) ((-128000) & iC)) == (((long) i12) & (-128000))) {
                    iA = n.a(iC);
                    if (iA != -1) {
                        i13++;
                        if (i13 == 1) {
                            if (i13 == 4) {
                                break;
                                break;
                            }
                        } else {
                            this.d.a(iC);
                            i12 = iC;
                        }
                        iVar.g(iA - 4);
                    }
                }
                i10 = i14 + 1;
                if (i14 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                }
                if (z10) {
                    iVar.i();
                    iVar.g(iF + i10);
                } else {
                    iVar.j(1);
                }
                i14 = i10;
                i12 = 0;
                i13 = 0;
            }
        }
        if (z10) {
            iVar.j(iF + i14);
        } else {
            iVar.i();
        }
        this.f10743k = i12;
        return true;
    }

    @Override // y8.h
    public final void release() {
    }
}
