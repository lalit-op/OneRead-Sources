package f9;

import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ka.o;
import ka.q;
import ka.z;
import y8.t;
import y8.u;
import y8.v;
import y8.w;
import y8.x;

/* JADX INFO: loaded from: classes.dex */
public final class g implements y8.h, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f11175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f11176c;
    public final q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f11177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<f9.a.C0114a> f11178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f11179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f11180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q f11185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11187o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11188p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11189q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public y8.j f11190r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a[] f11191s;
    public long[][] t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11193v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11194w;
    public q9.b x;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f11195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f11196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w f11197c;
        public final x d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11198e;

        public a(j jVar, m mVar, w wVar) {
            this.f11195a = jVar;
            this.f11196b = mVar;
            this.f11197c = wVar;
            this.d = "audio/true-hd".equals(jVar.f11212f.f6183l) ? new x() : null;
        }
    }

    public g() {
        this(0);
    }

    public g(int i10) {
        this.f11174a = 0;
        this.f11181i = 0;
        this.f11179g = new i();
        this.f11180h = new ArrayList();
        this.f11177e = new q(16);
        this.f11178f = new ArrayDeque<>();
        this.f11175b = new q(o.f13407a);
        this.f11176c = new q(4);
        this.d = new q();
        this.f11186n = -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:242:0x046d  */
    /* JADX WARN: Code duplicated, block: B:263:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:264:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:266:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:273:0x0516  */
    /* JADX WARN: Code duplicated, block: B:277:0x052a  */
    /* JADX WARN: Code duplicated, block: B:279:0x0534  */
    /* JADX WARN: Code duplicated, block: B:292:0x0552  */
    /* JADX WARN: Code duplicated, block: B:295:0x0558  */
    /* JADX WARN: Code duplicated, block: B:297:0x0567  */
    /* JADX WARN: Code duplicated, block: B:301:0x0584  */
    /* JADX WARN: Code duplicated, block: B:305:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:306:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:308:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:310:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:345:0x060a  */
    /* JADX WARN: Code duplicated, block: B:347:0x060d  */
    /* JADX WARN: Code duplicated, block: B:349:0x0611  */
    /* JADX WARN: Code duplicated, block: B:350:0x0613  */
    /* JADX WARN: Code duplicated, block: B:353:0x0620  */
    /* JADX WARN: Code duplicated, block: B:354:0x0622  */
    /* JADX WARN: Code duplicated, block: B:356:0x0639  */
    /* JADX WARN: Code duplicated, block: B:358:0x0649  */
    /* JADX WARN: Code duplicated, block: B:371:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x066a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    @Override // y8.h
    public final int b(y8.i iVar, t tVar) throws ParserException {
        long j10;
        int i10;
        char c4;
        boolean z10;
        boolean z11;
        long j11;
        long length;
        long position;
        f9.a.C0114a c0114aPeek;
        long j12;
        int i11;
        int i12;
        boolean z12;
        boolean z13;
        long j13;
        long j14;
        q qVar;
        boolean z14;
        boolean z15;
        boolean z16;
        long j15;
        long j16;
        long j17;
        int i13;
        while (true) {
            int i14 = this.f11181i;
            ArrayDeque<f9.a.C0114a> arrayDeque = this.f11178f;
            int i15 = 4;
            q qVar2 = this.d;
            if (i14 == 0) {
                int i16 = this.f11184l;
                q qVar3 = this.f11177e;
                if (i16 != 0) {
                    j11 = this.f11183k;
                    if (j11 == 1) {
                        iVar.readFully(qVar3.f13436a, 8, 8);
                        this.f11184l += 8;
                        position = qVar3.v();
                    } else {
                        if (j11 == 0) {
                            length = iVar.getLength();
                            if (length == -1 && (c0114aPeek = arrayDeque.peek()) != null) {
                                length = c0114aPeek.f11110b;
                            }
                            if (length != -1) {
                                position = (length - iVar.getPosition()) + ((long) this.f11184l);
                            }
                        }
                        j12 = this.f11183k;
                        i11 = this.f11184l;
                        if (j12 >= i11) {
                            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                        }
                        i12 = this.f11182j;
                        if (i12 != 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1701082227 || i12 == 1835365473) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long position2 = iVar.getPosition();
                            j15 = this.f11183k;
                            j16 = this.f11184l;
                            j17 = (position2 + j15) - j16;
                            if (j15 != j16 && this.f11182j == 1835365473) {
                                qVar2.y(8);
                                iVar.a(0, 8, qVar2.f13436a);
                                byte[] bArr = b.f11113a;
                                i13 = qVar2.f13437b;
                                qVar2.C(4);
                                if (qVar2.c() != 1751411826) {
                                    i13 += 4;
                                }
                                qVar2.B(i13);
                                iVar.j(qVar2.f13437b);
                                iVar.i();
                            }
                            arrayDeque.push(new f9.a.C0114a(this.f11182j, j17));
                            if (this.f11183k == this.f11184l) {
                                j(j17);
                            } else {
                                this.f11181i = 0;
                                this.f11184l = 0;
                            }
                        } else {
                            if (i12 != 1835296868 || i12 == 1836476516 || i12 == 1751411826 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1937011571 || i12 == 1668576371 || i12 == 1701606260 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1953196132 || i12 == 1718909296 || i12 == 1969517665 || i12 == 1801812339 || i12 == 1768715124) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                if (i11 == 8) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                ka.a.e(z14);
                                if (this.f11183k <= 2147483647L) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                ka.a.e(z15);
                                qVar = new q((int) this.f11183k);
                                System.arraycopy(qVar3.f13436a, 0, qVar.f13436a, 0, 8);
                            } else {
                                long position3 = iVar.getPosition();
                                j13 = this.f11184l;
                                j14 = position3 - j13;
                                if (this.f11182j == 1836086884) {
                                    this.x = new q9.b(0L, j14, -9223372036854775807L, j14 + j13, this.f11183k - j13);
                                }
                                qVar = null;
                            }
                            this.f11185m = qVar;
                            this.f11181i = 1;
                        }
                        z16 = true;
                    }
                    this.f11183k = position;
                    j12 = this.f11183k;
                    i11 = this.f11184l;
                    if (j12 >= i11) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    i12 = this.f11182j;
                    if (i12 != 1836019574) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        long position4 = iVar.getPosition();
                        j15 = this.f11183k;
                        j16 = this.f11184l;
                        j17 = (position4 + j15) - j16;
                        if (j15 != j16) {
                            qVar2.y(8);
                            iVar.a(0, 8, qVar2.f13436a);
                            byte[] bArr2 = b.f11113a;
                            i13 = qVar2.f13437b;
                            qVar2.C(4);
                            if (qVar2.c() != 1751411826) {
                                i13 += 4;
                            }
                            qVar2.B(i13);
                            iVar.j(qVar2.f13437b);
                            iVar.i();
                        }
                        arrayDeque.push(new f9.a.C0114a(this.f11182j, j17));
                        if (this.f11183k == this.f11184l) {
                            j(j17);
                        } else {
                            this.f11181i = 0;
                            this.f11184l = 0;
                        }
                    } else {
                        if (i12 != 1835296868) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            if (i11 == 8) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            ka.a.e(z14);
                            if (this.f11183k <= 2147483647L) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            ka.a.e(z15);
                            qVar = new q((int) this.f11183k);
                            System.arraycopy(qVar3.f13436a, 0, qVar.f13436a, 0, 8);
                        } else {
                            long position5 = iVar.getPosition();
                            j13 = this.f11184l;
                            j14 = position5 - j13;
                            if (this.f11182j == 1836086884) {
                                this.x = new q9.b(0L, j14, -9223372036854775807L, j14 + j13, this.f11183k - j13);
                            }
                            qVar = null;
                        }
                        this.f11185m = qVar;
                        this.f11181i = 1;
                    }
                    z16 = true;
                } else if (iVar.c(qVar3.f13436a, 0, 8, true)) {
                    this.f11184l = 8;
                    qVar3.B(0);
                    this.f11183k = qVar3.s();
                    this.f11182j = qVar3.c();
                    j11 = this.f11183k;
                    if (j11 == 1) {
                        iVar.readFully(qVar3.f13436a, 8, 8);
                        this.f11184l += 8;
                        position = qVar3.v();
                    } else {
                        if (j11 == 0) {
                            length = iVar.getLength();
                            if (length == -1) {
                                length = c0114aPeek.f11110b;
                            }
                            if (length != -1) {
                                position = (length - iVar.getPosition()) + ((long) this.f11184l);
                            }
                        }
                        j12 = this.f11183k;
                        i11 = this.f11184l;
                        if (j12 >= i11) {
                            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                        }
                        i12 = this.f11182j;
                        if (i12 != 1836019574) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            long position6 = iVar.getPosition();
                            j15 = this.f11183k;
                            j16 = this.f11184l;
                            j17 = (position6 + j15) - j16;
                            if (j15 != j16) {
                                qVar2.y(8);
                                iVar.a(0, 8, qVar2.f13436a);
                                byte[] bArr3 = b.f11113a;
                                i13 = qVar2.f13437b;
                                qVar2.C(4);
                                if (qVar2.c() != 1751411826) {
                                    i13 += 4;
                                }
                                qVar2.B(i13);
                                iVar.j(qVar2.f13437b);
                                iVar.i();
                            }
                            arrayDeque.push(new f9.a.C0114a(this.f11182j, j17));
                            if (this.f11183k == this.f11184l) {
                                j(j17);
                            } else {
                                this.f11181i = 0;
                                this.f11184l = 0;
                            }
                        } else {
                            if (i12 != 1835296868) {
                                z13 = true;
                            } else {
                                z13 = true;
                            }
                            if (z13) {
                                if (i11 == 8) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                ka.a.e(z14);
                                if (this.f11183k <= 2147483647L) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                ka.a.e(z15);
                                qVar = new q((int) this.f11183k);
                                System.arraycopy(qVar3.f13436a, 0, qVar.f13436a, 0, 8);
                            } else {
                                long position7 = iVar.getPosition();
                                j13 = this.f11184l;
                                j14 = position7 - j13;
                                if (this.f11182j == 1836086884) {
                                    this.x = new q9.b(0L, j14, -9223372036854775807L, j14 + j13, this.f11183k - j13);
                                }
                                qVar = null;
                            }
                            this.f11185m = qVar;
                            this.f11181i = 1;
                        }
                        z16 = true;
                    }
                    this.f11183k = position;
                    j12 = this.f11183k;
                    i11 = this.f11184l;
                    if (j12 >= i11) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    i12 = this.f11182j;
                    if (i12 != 1836019574) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        long position8 = iVar.getPosition();
                        j15 = this.f11183k;
                        j16 = this.f11184l;
                        j17 = (position8 + j15) - j16;
                        if (j15 != j16) {
                            qVar2.y(8);
                            iVar.a(0, 8, qVar2.f13436a);
                            byte[] bArr4 = b.f11113a;
                            i13 = qVar2.f13437b;
                            qVar2.C(4);
                            if (qVar2.c() != 1751411826) {
                                i13 += 4;
                            }
                            qVar2.B(i13);
                            iVar.j(qVar2.f13437b);
                            iVar.i();
                        }
                        arrayDeque.push(new f9.a.C0114a(this.f11182j, j17));
                        if (this.f11183k == this.f11184l) {
                            j(j17);
                        } else {
                            this.f11181i = 0;
                            this.f11184l = 0;
                        }
                    } else {
                        if (i12 != 1835296868) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            if (i11 == 8) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            ka.a.e(z14);
                            if (this.f11183k <= 2147483647L) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            ka.a.e(z15);
                            qVar = new q((int) this.f11183k);
                            System.arraycopy(qVar3.f13436a, 0, qVar.f13436a, 0, 8);
                        } else {
                            long position9 = iVar.getPosition();
                            j13 = this.f11184l;
                            j14 = position9 - j13;
                            if (this.f11182j == 1836086884) {
                                this.x = new q9.b(0L, j14, -9223372036854775807L, j14 + j13, this.f11183k - j13);
                            }
                            qVar = null;
                        }
                        this.f11185m = qVar;
                        this.f11181i = 1;
                    }
                    z16 = true;
                } else {
                    if (this.f11194w == 2 && (this.f11174a & 2) != 0) {
                        y8.j jVar = this.f11190r;
                        jVar.getClass();
                        w wVarR = jVar.r(0, 4);
                        q9.b bVar = this.x;
                        k9.a aVar = bVar == null ? null : new k9.a(bVar);
                        j0.a aVar2 = new j0.a();
                        aVar2.f6203i = aVar;
                        wVarR.d(new j0(aVar2));
                        jVar.m();
                        jVar.u(new u.b(-9223372036854775807L));
                    }
                    z16 = false;
                }
                if (!z16) {
                    return -1;
                }
            } else {
                if (i14 != 1) {
                    if (i14 == 2) {
                        long position10 = iVar.getPosition();
                        if (this.f11186n == -1) {
                            int i17 = -1;
                            int i18 = -1;
                            int i19 = 0;
                            boolean z17 = true;
                            boolean z18 = true;
                            long j18 = Long.MAX_VALUE;
                            long j19 = Long.MAX_VALUE;
                            long j20 = Long.MAX_VALUE;
                            while (true) {
                                a[] aVarArr = this.f11191s;
                                int i20 = z.f13456a;
                                if (i19 >= aVarArr.length) {
                                    break;
                                }
                                a aVar3 = aVarArr[i19];
                                int i21 = aVar3.f11198e;
                                m mVar = aVar3.f11196b;
                                if (i21 != mVar.f11239b) {
                                    long j21 = mVar.f11240c[i21];
                                    long j22 = this.t[i19][i21];
                                    long j23 = j21 - position10;
                                    boolean z19 = j23 < 0 || j23 >= 262144;
                                    if ((!z19 && z18) || (z19 == z18 && j23 < j20)) {
                                        z18 = z19;
                                        i18 = i19;
                                        j20 = j23;
                                        j19 = j22;
                                    }
                                    if (j22 < j18) {
                                        z17 = z19;
                                        i17 = i19;
                                        j18 = j22;
                                    }
                                }
                                i19++;
                            }
                            if (j18 == Long.MAX_VALUE || !z17 || j19 < j18 + 10485760) {
                                i17 = i18;
                            }
                            this.f11186n = i17;
                            if (i17 == -1) {
                                return -1;
                            }
                        }
                        a[] aVarArr2 = this.f11191s;
                        int i22 = z.f13456a;
                        a aVar4 = aVarArr2[this.f11186n];
                        w wVar = aVar4.f11197c;
                        int i23 = aVar4.f11198e;
                        m mVar2 = aVar4.f11196b;
                        long j24 = mVar2.f11240c[i23];
                        int i24 = mVar2.d[i23];
                        long j25 = (j24 - position10) + ((long) this.f11187o);
                        if (j25 < 0 || j25 >= 262144) {
                            tVar.f19022a = j24;
                            return 1;
                        }
                        j jVar2 = aVar4.f11195a;
                        if (jVar2.f11213g == 1) {
                            j25 += 8;
                            i24 -= 8;
                        }
                        iVar.j((int) j25);
                        int i25 = jVar2.f11216j;
                        x xVar = aVar4.d;
                        if (i25 == 0) {
                            if ("audio/ac4".equals(jVar2.f11212f.f6183l)) {
                                if (this.f11188p == 0) {
                                    v8.c.a(i24, qVar2);
                                    wVar.b(7, qVar2);
                                    this.f11188p += 7;
                                }
                                i24 += 7;
                            } else if (xVar != null) {
                                xVar.c(iVar);
                            }
                            while (true) {
                                int i26 = this.f11188p;
                                if (i26 >= i24) {
                                    break;
                                }
                                int iA = wVar.a(iVar, i24 - i26, false);
                                this.f11187o += iA;
                                this.f11188p += iA;
                                this.f11189q -= iA;
                            }
                        } else {
                            q qVar4 = this.f11176c;
                            byte[] bArr5 = qVar4.f13436a;
                            bArr5[0] = 0;
                            bArr5[1] = 0;
                            bArr5[2] = 0;
                            int i27 = 4 - i25;
                            while (this.f11188p < i24) {
                                int i28 = this.f11189q;
                                if (i28 == 0) {
                                    iVar.readFully(bArr5, i27, i25);
                                    this.f11187o += i25;
                                    qVar4.B(0);
                                    int iC = qVar4.c();
                                    if (iC < 0) {
                                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                    }
                                    this.f11189q = iC;
                                    q qVar5 = this.f11175b;
                                    qVar5.B(0);
                                    wVar.b(4, qVar5);
                                    this.f11188p += 4;
                                    i24 += i27;
                                } else {
                                    int iA2 = wVar.a(iVar, i28, false);
                                    this.f11187o += iA2;
                                    this.f11188p += iA2;
                                    this.f11189q -= iA2;
                                }
                            }
                        }
                        long j26 = mVar2.f11242f[i23];
                        int i29 = mVar2.f11243g[i23];
                        if (xVar != null) {
                            xVar.b(wVar, j26, i29, i24, 0, null);
                            if (i23 + 1 == mVar2.f11239b) {
                                xVar.a(wVar, null);
                            }
                        } else {
                            wVar.c(j26, i29, i24, 0, null);
                        }
                        aVar4.f11198e++;
                        this.f11186n = -1;
                        this.f11187o = 0;
                        this.f11188p = 0;
                        this.f11189q = 0;
                        return 0;
                    }
                    if (i14 != 3) {
                        throw new IllegalStateException();
                    }
                    ArrayList arrayList = this.f11180h;
                    i iVar2 = this.f11179g;
                    int i30 = iVar2.f11204b;
                    if (i30 == 0) {
                        long length2 = iVar.getLength();
                        tVar.f19022a = (length2 == -1 || length2 < 8) ? 0L : length2 - 8;
                        iVar2.f11204b = 1;
                    } else if (i30 != 1) {
                        ArrayList arrayList2 = iVar2.f11203a;
                        short s10 = 2192;
                        if (i30 == 2) {
                            long length3 = iVar.getLength();
                            int i31 = (iVar2.f11205c - 12) - 8;
                            q qVar6 = new q(i31);
                            iVar.readFully(qVar6.f13436a, 0, i31);
                            int i32 = 0;
                            while (i32 < i31 / 12) {
                                qVar6.C(2);
                                short sG = qVar6.g();
                                if (sG != s10 && sG != 2816 && sG != 2817 && sG != 2819) {
                                    if (sG != 2820) {
                                        qVar6.C(8);
                                    }
                                    i32++;
                                    s10 = 2192;
                                }
                                arrayList2.add(new i.a((length3 - ((long) iVar2.f11205c)) - ((long) qVar6.e()), qVar6.e()));
                                i32++;
                                s10 = 2192;
                            }
                            if (arrayList2.isEmpty()) {
                                j10 = 0;
                            } else {
                                iVar2.f11204b = 3;
                                j10 = ((i.a) arrayList2.get(0)).f11206a;
                            }
                            tVar.f19022a = j10;
                        } else {
                            if (i30 != 3) {
                                throw new IllegalStateException();
                            }
                            long position11 = iVar.getPosition();
                            int length4 = (int) ((iVar.getLength() - iVar.getPosition()) - ((long) iVar2.f11205c));
                            q qVar7 = new q(length4);
                            iVar.readFully(qVar7.f13436a, 0, length4);
                            int i33 = 0;
                            while (i33 < arrayList2.size()) {
                                i.a aVar5 = (i.a) arrayList2.get(i33);
                                qVar7.B((int) (aVar5.f11206a - position11));
                                qVar7.C(i15);
                                int iE = qVar7.e();
                                switch (qVar7.o(iE)) {
                                    case "SlowMotion_Data":
                                        i10 = 0;
                                        break;
                                    case "Super_SlowMotion_Edit_Data":
                                        i10 = 1;
                                        break;
                                    case "Super_SlowMotion_Data":
                                        i10 = 2;
                                        break;
                                    case "Super_SlowMotion_Deflickering_On":
                                        i10 = 3;
                                        break;
                                    case "Super_SlowMotion_BGM":
                                        i10 = 4;
                                        break;
                                    default:
                                        i10 = -1;
                                        break;
                                }
                                if (i10 == 0) {
                                    c4 = 2192;
                                } else if (i10 == 1) {
                                    c4 = 2819;
                                } else if (i10 == 2) {
                                    c4 = 2816;
                                } else if (i10 == 3) {
                                    c4 = 2820;
                                } else {
                                    if (i10 != i15) {
                                        throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                    }
                                    c4 = 2817;
                                }
                                int i34 = aVar5.f11207b - (iE + 8);
                                if (c4 == 2192) {
                                    ArrayList arrayList3 = new ArrayList();
                                    List<String> listA = i.f11202e.a(qVar7.o(i34));
                                    for (int i35 = 0; i35 < listA.size(); i35++) {
                                        List<String> listA2 = i.d.a(listA.get(i35));
                                        if (listA2.size() != 3) {
                                            throw ParserException.createForMalformedContainer(null, null);
                                        }
                                        try {
                                            arrayList3.add(new q9.c.b(1 << (Integer.parseInt(listA2.get(2)) - 1), Long.parseLong(listA2.get(0)), Long.parseLong(listA2.get(1))));
                                        } catch (NumberFormatException e4) {
                                            throw ParserException.createForMalformedContainer(null, e4);
                                        }
                                    }
                                    arrayList.add(new q9.c(arrayList3));
                                } else if (c4 != 2816 && c4 != 2817 && c4 != 2819 && c4 != 2820) {
                                    throw new IllegalStateException();
                                }
                                i33++;
                                i15 = 4;
                            }
                            tVar.f19022a = 0L;
                        }
                    } else {
                        q qVar8 = new q(8);
                        iVar.readFully(qVar8.f13436a, 0, 8);
                        iVar2.f11205c = qVar8.e() + 8;
                        if (qVar8.c() != 1397048916) {
                            tVar.f19022a = 0L;
                        } else {
                            tVar.f19022a = iVar.getPosition() - ((long) (iVar2.f11205c - 12));
                            iVar2.f11204b = 2;
                        }
                    }
                    if (tVar.f19022a != 0) {
                        return 1;
                    }
                    this.f11181i = 0;
                    this.f11184l = 0;
                    return 1;
                }
                long j27 = this.f11183k - ((long) this.f11184l);
                long position12 = iVar.getPosition() + j27;
                q qVar9 = this.f11185m;
                if (qVar9 != null) {
                    iVar.readFully(qVar9.f13436a, this.f11184l, (int) j27);
                    if (this.f11182j == 1718909296) {
                        qVar9.B(8);
                        int iC2 = qVar9.c();
                        int i36 = iC2 != 1751476579 ? iC2 != 1903435808 ? 0 : 1 : 2;
                        if (i36 == 0) {
                            qVar9.C(4);
                            do {
                                if (qVar9.f13438c - qVar9.f13437b <= 0) {
                                    i36 = 0;
                                    break;
                                }
                                int iC3 = qVar9.c();
                                i36 = iC3 != 1751476579 ? iC3 != 1903435808 ? 0 : 1 : 2;
                            } while (i36 == 0);
                        }
                        this.f11194w = i36;
                    } else if (!arrayDeque.isEmpty()) {
                        arrayDeque.peek().f11111c.add(new f9.a.b(this.f11182j, qVar9));
                    }
                } else {
                    if (j27 < 262144) {
                        iVar.j((int) j27);
                    } else {
                        tVar.f19022a = iVar.getPosition() + j27;
                        z10 = true;
                    }
                    j(position12);
                    if (z10 || this.f11181i == 2) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        return 1;
                    }
                }
                z10 = false;
                j(position12);
                if (z10) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z11) {
                    return 1;
                }
            }
        }
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) {
        return a0.b.s(iVar, false, (this.f11174a & 2) != 0);
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.f11178f.clear();
        this.f11184l = 0;
        this.f11186n = -1;
        this.f11187o = 0;
        this.f11188p = 0;
        this.f11189q = 0;
        if (j10 == 0) {
            if (this.f11181i != 3) {
                this.f11181i = 0;
                this.f11184l = 0;
                return;
            } else {
                i iVar = this.f11179g;
                iVar.f11203a.clear();
                iVar.f11204b = 0;
                this.f11180h.clear();
                return;
            }
        }
        a[] aVarArr = this.f11191s;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                m mVar = aVar.f11196b;
                int iF = z.f(mVar.f11242f, j11, false);
                while (true) {
                    if (iF < 0) {
                        iF = -1;
                        break;
                    } else if ((mVar.f11243g[iF] & 1) != 0) {
                        break;
                    } else {
                        iF--;
                    }
                }
                if (iF == -1) {
                    iF = mVar.a(j11);
                }
                aVar.f11198e = iF;
                x xVar = aVar.d;
                if (xVar != null) {
                    xVar.f19034b = false;
                    xVar.f19035c = 0;
                }
            }
        }
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.f11190r = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e0 A[PHI: r11
  0x00e0: PHI (r11v2 long) = (r11v1 long), (r11v4 long) binds: [B:35:0x0081, B:49:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // y8.u
    public final u.a h(long j10) {
        long j11;
        long j12;
        long jMin;
        long j13;
        int iA;
        long j14 = j10;
        a[] aVarArr = this.f11191s;
        aVarArr.getClass();
        int length = aVarArr.length;
        v vVar = v.f19027c;
        if (length == 0) {
            return new u.a(vVar, vVar);
        }
        int i10 = this.f11192u;
        boolean z10 = false;
        int i11 = -1;
        if (i10 != -1) {
            m mVar = this.f11191s[i10].f11196b;
            int iF = z.f(mVar.f11242f, j14, false);
            while (true) {
                if (iF < 0) {
                    iF = -1;
                    break;
                }
                if ((mVar.f11243g[iF] & 1) != 0) {
                    break;
                }
                iF--;
            }
            if (iF == -1) {
                iF = mVar.a(j14);
            }
            if (iF == -1) {
                return new u.a(vVar, vVar);
            }
            long[] jArr = mVar.f11242f;
            long j15 = jArr[iF];
            long[] jArr2 = mVar.f11240c;
            j11 = jArr2[iF];
            if (j15 >= j14 || iF >= mVar.f11239b - 1 || (iA = mVar.a(j14)) == -1 || iA == iF) {
                j13 = -9223372036854775807L;
                jMin = -1;
            } else {
                j13 = jArr[iA];
                jMin = jArr2[iA];
            }
            j12 = j13;
            j14 = j15;
        } else {
            j11 = Long.MAX_VALUE;
            j12 = -9223372036854775807L;
            jMin = -1;
        }
        long jMin2 = j11;
        int i12 = 0;
        while (true) {
            a[] aVarArr2 = this.f11191s;
            if (i12 >= aVarArr2.length) {
                break;
            }
            if (i12 != this.f11192u) {
                m mVar2 = aVarArr2[i12].f11196b;
                int iF2 = z.f(mVar2.f11242f, j14, z10);
                while (true) {
                    if (iF2 < 0) {
                        iF2 = -1;
                        break;
                    }
                    if ((mVar2.f11243g[iF2] & 1) != 0) {
                        break;
                    }
                    iF2--;
                }
                if (iF2 == i11) {
                    iF2 = mVar2.a(j14);
                }
                if (iF2 != i11) {
                    jMin2 = Math.min(mVar2.f11240c[iF2], jMin2);
                }
                if (j12 != -9223372036854775807L) {
                    int iF3 = z.f(mVar2.f11242f, j12, false);
                    while (true) {
                        if (iF3 < 0) {
                            iF3 = -1;
                            break;
                        }
                        if ((mVar2.f11243g[iF3] & 1) != 0) {
                            break;
                        }
                        iF3--;
                    }
                    if (iF3 == -1) {
                        iF3 = mVar2.a(j12);
                    }
                    if (iF3 != -1) {
                        jMin = Math.min(mVar2.f11240c[iF3], jMin);
                    }
                }
            }
            i12++;
            z10 = false;
            i11 = -1;
        }
        v vVar2 = new v(j14, jMin2);
        return j12 == -9223372036854775807L ? new u.a(vVar2, vVar2) : new u.a(vVar2, new v(j12, jMin));
    }

    @Override // y8.u
    public final long i() {
        return this.f11193v;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x02de A[Catch: all -> 0x027a, TryCatch #0 {all -> 0x027a, blocks: (B:38:0x00c5, B:42:0x00cf, B:45:0x00d9, B:46:0x00e3, B:53:0x00fd, B:57:0x0110, B:59:0x011b, B:61:0x012f, B:62:0x014d, B:63:0x0155, B:65:0x0166, B:67:0x0170, B:66:0x016b, B:70:0x017d, B:100:0x01d6, B:77:0x0196, B:167:0x02c1, B:103:0x01e0, B:114:0x0207, B:116:0x020b, B:118:0x0220, B:121:0x022c, B:125:0x023b, B:133:0x024e, B:171:0x02ce, B:173:0x02de, B:175:0x02e9, B:174:0x02e3, B:135:0x0267, B:137:0x0274), top: B:357:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x02e3 A[Catch: all -> 0x027a, TryCatch #0 {all -> 0x027a, blocks: (B:38:0x00c5, B:42:0x00cf, B:45:0x00d9, B:46:0x00e3, B:53:0x00fd, B:57:0x0110, B:59:0x011b, B:61:0x012f, B:62:0x014d, B:63:0x0155, B:65:0x0166, B:67:0x0170, B:66:0x016b, B:70:0x017d, B:100:0x01d6, B:77:0x0196, B:167:0x02c1, B:103:0x01e0, B:114:0x0207, B:116:0x020b, B:118:0x0220, B:121:0x022c, B:125:0x023b, B:133:0x024e, B:171:0x02ce, B:173:0x02de, B:175:0x02e9, B:174:0x02e3, B:135:0x0267, B:137:0x0274), top: B:357:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:317:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 A[Catch: all -> 0x027a, TryCatch #0 {all -> 0x027a, blocks: (B:38:0x00c5, B:42:0x00cf, B:45:0x00d9, B:46:0x00e3, B:53:0x00fd, B:57:0x0110, B:59:0x011b, B:61:0x012f, B:62:0x014d, B:63:0x0155, B:65:0x0166, B:67:0x0170, B:66:0x016b, B:70:0x017d, B:100:0x01d6, B:77:0x0196, B:167:0x02c1, B:103:0x01e0, B:114:0x0207, B:116:0x020b, B:118:0x0220, B:121:0x022c, B:125:0x023b, B:133:0x024e, B:171:0x02ce, B:173:0x02de, B:175:0x02e9, B:174:0x02e3, B:135:0x0267, B:137:0x0274), top: B:357:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166 A[Catch: all -> 0x027a, TryCatch #0 {all -> 0x027a, blocks: (B:38:0x00c5, B:42:0x00cf, B:45:0x00d9, B:46:0x00e3, B:53:0x00fd, B:57:0x0110, B:59:0x011b, B:61:0x012f, B:62:0x014d, B:63:0x0155, B:65:0x0166, B:67:0x0170, B:66:0x016b, B:70:0x017d, B:100:0x01d6, B:77:0x0196, B:167:0x02c1, B:103:0x01e0, B:114:0x0207, B:116:0x020b, B:118:0x0220, B:121:0x022c, B:125:0x023b, B:133:0x024e, B:171:0x02ce, B:173:0x02de, B:175:0x02e9, B:174:0x02e3, B:135:0x0267, B:137:0x0274), top: B:357:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016b A[Catch: all -> 0x027a, TryCatch #0 {all -> 0x027a, blocks: (B:38:0x00c5, B:42:0x00cf, B:45:0x00d9, B:46:0x00e3, B:53:0x00fd, B:57:0x0110, B:59:0x011b, B:61:0x012f, B:62:0x014d, B:63:0x0155, B:65:0x0166, B:67:0x0170, B:66:0x016b, B:70:0x017d, B:100:0x01d6, B:77:0x0196, B:167:0x02c1, B:103:0x01e0, B:114:0x0207, B:116:0x020b, B:118:0x0220, B:121:0x022c, B:125:0x023b, B:133:0x024e, B:171:0x02ce, B:173:0x02de, B:175:0x02e9, B:174:0x02e3, B:135:0x0267, B:137:0x0274), top: B:357:0x00c5 }] */
    public final void j(long j10) throws ParserException {
        ArrayDeque<f9.a.C0114a> arrayDeque;
        ArrayList arrayList;
        boolean z10;
        k9.a aVar;
        k9.a aVar2;
        k9.a aVar3;
        k9.a aVar4;
        k9.a aVar5;
        int i10;
        k9.a.b[] bVarArr;
        k9.a aVar6;
        ArrayList arrayList2;
        int i11;
        int i12;
        q9.a aVar7;
        ArrayDeque<f9.a.C0114a> arrayDeque2;
        ArrayList arrayList3;
        boolean z11;
        k9.a aVar8;
        ArrayList arrayList4;
        boolean z12;
        p9.h hVarA;
        String strValueOf;
        String str;
        p9.h hVarD;
        String str2;
        boolean z13;
        String str3;
        String strValueOf2;
        String str4;
        while (true) {
            ArrayDeque<f9.a.C0114a> arrayDeque3 = this.f11178f;
            if (arrayDeque3.isEmpty() || arrayDeque3.peek().f11110b != j10) {
                break;
            }
            f9.a.C0114a c0114aPop = arrayDeque3.pop();
            if (c0114aPop.f11109a == 1836019574) {
                ArrayList arrayList5 = new ArrayList();
                boolean z14 = this.f11194w == 1;
                y8.q qVar = new y8.q();
                f9.a.b bVarC = c0114aPop.c(1969517665);
                int i13 = 1768715124;
                int i14 = 1751411826;
                int i15 = 1835365473;
                int i16 = 4;
                int i17 = 8;
                if (bVarC != null) {
                    byte[] bArr = b.f11113a;
                    q qVar2 = bVarC.f11112b;
                    qVar2.B(8);
                    k9.a aVar9 = null;
                    k9.a aVar10 = null;
                    while (true) {
                        int i18 = qVar2.f13438c;
                        int i19 = qVar2.f13437b;
                        if (i18 - i19 < i17) {
                            break;
                        }
                        int iC = qVar2.c();
                        int i20 = i13;
                        int iC2 = qVar2.c();
                        if (iC2 == i15) {
                            qVar2.B(i19);
                            int i21 = i19 + iC;
                            qVar2.C(i17);
                            int i22 = qVar2.f13437b;
                            qVar2.C(i16);
                            if (qVar2.c() != i14) {
                                i22 += 4;
                            }
                            qVar2.B(i22);
                            int i23 = i20;
                            while (true) {
                                int i24 = qVar2.f13437b;
                                if (i24 < i21) {
                                    int iC3 = qVar2.c();
                                    if (qVar2.c() == i23) {
                                        qVar2.B(i24);
                                        int i25 = i24 + iC3;
                                        qVar2.C(i17);
                                        ArrayList arrayList6 = new ArrayList();
                                        while (true) {
                                            int i26 = qVar2.f13437b;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            int iC4 = qVar2.c() + i26;
                                            int iC5 = qVar2.c();
                                            int i27 = (iC5 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                            int i28 = i25;
                                            ArrayDeque<f9.a.C0114a> arrayDeque4 = arrayDeque3;
                                            String str5 = "TCON";
                                            if (i27 == 169 || i27 == 253) {
                                                arrayList4 = arrayList5;
                                                z12 = z14;
                                                int i29 = 16777215 & iC5;
                                                if (i29 == 6516084) {
                                                    hVarA = f.a(iC5, qVar2);
                                                } else {
                                                    if (i29 == 7233901 || i29 == 7631467) {
                                                        str5 = "TIT2";
                                                    } else if (i29 == 6516589 || i29 == 7828084) {
                                                        str5 = "TCOM";
                                                    } else if (i29 == 6578553) {
                                                        str5 = "TDRC";
                                                    } else if (i29 == 4280916) {
                                                        str5 = "TPE1";
                                                    } else if (i29 == 7630703) {
                                                        str5 = "TSSE";
                                                    } else if (i29 == 6384738) {
                                                        str5 = "TALB";
                                                    } else if (i29 == 7108978) {
                                                        str5 = "USLT";
                                                    } else if (i29 != 6776174) {
                                                        if (i29 == 6779504) {
                                                            str5 = "TIT1";
                                                        }
                                                        strValueOf = String.valueOf(f9.a.a(iC5));
                                                        if (strValueOf.length() != 0) {
                                                            str = "Skipped unknown metadata entry: ".concat(strValueOf);
                                                        } else {
                                                            str = new String("Skipped unknown metadata entry: ");
                                                        }
                                                        Log.d("MetadataUtil", str);
                                                        hVarA = null;
                                                    }
                                                    hVarA = f.c(iC5, qVar2, str5);
                                                }
                                            } else if (iC5 == 1735291493) {
                                                try {
                                                    int iE = f.e(qVar2);
                                                    String str6 = (iE <= 0 || iE > 192) ? null : f.f11173a[iE - 1];
                                                    if (str6 != null) {
                                                        hVarA = new p9.l("TCON", null, str6);
                                                        arrayList4 = arrayList5;
                                                        z12 = z14;
                                                    } else {
                                                        Log.w("MetadataUtil", "Failed to parse standard genre code");
                                                        arrayList4 = arrayList5;
                                                        z12 = z14;
                                                        hVarA = null;
                                                    }
                                                } catch (Throwable th2) {
                                                    qVar2.B(iC4);
                                                    throw th2;
                                                }
                                            } else {
                                                if (iC5 == 1684632427) {
                                                    str3 = "TPOS";
                                                } else if (iC5 == 1953655662) {
                                                    str3 = "TRCK";
                                                } else {
                                                    arrayList4 = arrayList5;
                                                    String strM = null;
                                                    if (iC5 == 1953329263) {
                                                        hVarD = f.d(iC5, "TBPM", qVar2, true, false);
                                                    } else {
                                                        if (iC5 == 1668311404) {
                                                            str2 = "TCMP";
                                                            z13 = true;
                                                        } else if (iC5 == 1668249202) {
                                                            hVarA = f.b(qVar2);
                                                            z12 = z14;
                                                        } else {
                                                            if (iC5 == 1631670868) {
                                                                str5 = "TPE2";
                                                            } else if (iC5 == 1936682605) {
                                                                str5 = "TSOT";
                                                            } else if (iC5 == 1936679276) {
                                                                str5 = "TSO2";
                                                            } else if (iC5 == 1936679282) {
                                                                str5 = "TSOA";
                                                            } else if (iC5 == 1936679265) {
                                                                str5 = "TSOP";
                                                            } else if (iC5 == 1936679791) {
                                                                str5 = "TSOC";
                                                            } else if (iC5 == 1920233063) {
                                                                str2 = "ITUNESADVISORY";
                                                                z13 = false;
                                                            } else if (iC5 == 1885823344) {
                                                                hVarD = f.d(iC5, "ITUNESGAPLESS", qVar2, false, true);
                                                            } else if (iC5 == 1936683886) {
                                                                str5 = "TVSHOWSORT";
                                                            } else if (iC5 == 1953919848) {
                                                                str5 = "TVSHOW";
                                                            } else if (iC5 == 757935405) {
                                                                String strM2 = null;
                                                                int i30 = -1;
                                                                int i31 = -1;
                                                                while (true) {
                                                                    int i32 = qVar2.f13437b;
                                                                    if (i32 >= iC4) {
                                                                        break;
                                                                    }
                                                                    int iC6 = qVar2.c();
                                                                    int iC7 = qVar2.c();
                                                                    boolean z15 = z14;
                                                                    qVar2.C(4);
                                                                    if (iC7 == 1835360622) {
                                                                        strM = qVar2.m(iC6 - 12);
                                                                    } else if (iC7 == 1851878757) {
                                                                        strM2 = qVar2.m(iC6 - 12);
                                                                    } else {
                                                                        if (iC7 == 1684108385) {
                                                                            i31 = iC6;
                                                                            i30 = i32;
                                                                        }
                                                                        qVar2.C(iC6 - 12);
                                                                    }
                                                                    z14 = z15;
                                                                }
                                                                z12 = z14;
                                                                if (strM == null || strM2 == null || i30 == -1) {
                                                                    hVarA = null;
                                                                } else {
                                                                    qVar2.B(i30);
                                                                    qVar2.C(16);
                                                                    hVarA = new p9.i(strM, strM2, qVar2.m(i31 - 16));
                                                                }
                                                            } else {
                                                                z12 = z14;
                                                                strValueOf = String.valueOf(f9.a.a(iC5));
                                                                if (strValueOf.length() != 0) {
                                                                    str = "Skipped unknown metadata entry: ".concat(strValueOf);
                                                                } else {
                                                                    str = new String("Skipped unknown metadata entry: ");
                                                                }
                                                                Log.d("MetadataUtil", str);
                                                                hVarA = null;
                                                            }
                                                            z12 = z14;
                                                            hVarA = f.c(iC5, qVar2, str5);
                                                        }
                                                        hVarA = f.d(iC5, str2, qVar2, z13, z13);
                                                        z12 = z14;
                                                    }
                                                    hVarA = hVarD;
                                                    z12 = z14;
                                                }
                                                int iC8 = qVar2.c();
                                                arrayList4 = arrayList5;
                                                if (qVar2.c() != 1684108385 || iC8 < 22) {
                                                    hVarA = null;
                                                    strValueOf2 = String.valueOf(f9.a.a(iC5));
                                                    if (strValueOf2.length() != 0) {
                                                        str4 = "Failed to parse index/count attribute: ".concat(strValueOf2);
                                                    } else {
                                                        str4 = new String("Failed to parse index/count attribute: ");
                                                    }
                                                    Log.w("MetadataUtil", str4);
                                                } else {
                                                    qVar2.C(10);
                                                    int iW = qVar2.w();
                                                    if (iW > 0) {
                                                        StringBuilder sb2 = new StringBuilder(11);
                                                        sb2.append(iW);
                                                        String string = sb2.toString();
                                                        int iW2 = qVar2.w();
                                                        if (iW2 > 0) {
                                                            String strValueOf3 = String.valueOf(string);
                                                            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 12);
                                                            sb3.append(strValueOf3);
                                                            sb3.append(PackagingURIHelper.FORWARD_SLASH_STRING);
                                                            sb3.append(iW2);
                                                            string = sb3.toString();
                                                        }
                                                        hVarA = new p9.l(str3, null, string);
                                                    } else {
                                                        hVarA = null;
                                                        strValueOf2 = String.valueOf(f9.a.a(iC5));
                                                        if (strValueOf2.length() != 0) {
                                                            str4 = "Failed to parse index/count attribute: ".concat(strValueOf2);
                                                        } else {
                                                            str4 = new String("Failed to parse index/count attribute: ");
                                                        }
                                                        Log.w("MetadataUtil", str4);
                                                    }
                                                }
                                                z12 = z14;
                                            }
                                            qVar2.B(iC4);
                                            if (hVarA != null) {
                                                arrayList6.add(hVarA);
                                            }
                                            i25 = i28;
                                            arrayDeque3 = arrayDeque4;
                                            arrayList5 = arrayList4;
                                            z14 = z12;
                                        }
                                        arrayDeque2 = arrayDeque3;
                                        arrayList3 = arrayList5;
                                        z11 = z14;
                                        if (!arrayList6.isEmpty()) {
                                            aVar8 = new k9.a(arrayList6);
                                            break;
                                        }
                                        break;
                                    }
                                    qVar2.B(i24 + iC3);
                                    i23 = 1768715124;
                                    i17 = 8;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    arrayList3 = arrayList5;
                                    z11 = z14;
                                }
                                aVar8 = null;
                                break;
                            }
                            aVar9 = aVar8;
                        } else {
                            arrayDeque2 = arrayDeque3;
                            arrayList3 = arrayList5;
                            z11 = z14;
                            if (iC2 == 1936553057) {
                                qVar2.B(i19);
                                int i33 = i19 + iC;
                                qVar2.C(12);
                                while (true) {
                                    int i34 = qVar2.f13437b;
                                    if (i34 < i33) {
                                        int iC9 = qVar2.c();
                                        if (qVar2.c() != 1935766900) {
                                            qVar2.B(i34 + iC9);
                                        } else if (iC9 >= 14) {
                                            qVar2.C(5);
                                            int iR = qVar2.r();
                                            if (iR == 12 || iR == 13) {
                                                float f10 = iR == 12 ? 240.0f : 120.0f;
                                                qVar2.C(1);
                                                aVar10 = new k9.a(new q9.d(f10, qVar2.r()));
                                                break;
                                            }
                                        }
                                    }
                                    aVar10 = null;
                                    break;
                                }
                            }
                        }
                        qVar2.B(i19 + iC);
                        i16 = 4;
                        i13 = 1768715124;
                        i14 = 1751411826;
                        i15 = 1835365473;
                        i17 = 8;
                        arrayDeque3 = arrayDeque2;
                        arrayList5 = arrayList3;
                        z14 = z11;
                    }
                    arrayDeque = arrayDeque3;
                    arrayList = arrayList5;
                    z10 = z14;
                    Pair pairCreate = Pair.create(aVar9, aVar10);
                    aVar2 = (k9.a) pairCreate.first;
                    aVar = (k9.a) pairCreate.second;
                    if (aVar2 != null) {
                        qVar.b(aVar2);
                    }
                } else {
                    arrayDeque = arrayDeque3;
                    arrayList = arrayList5;
                    z10 = z14;
                    aVar = null;
                    aVar2 = null;
                }
                f9.a.C0114a c0114aB = c0114aPop.b(1835365473);
                if (c0114aB != null) {
                    byte[] bArr2 = b.f11113a;
                    f9.a.b bVarC2 = c0114aB.c(1751411826);
                    f9.a.b bVarC3 = c0114aB.c(1801812339);
                    f9.a.b bVarC4 = c0114aB.c(1768715124);
                    if (bVarC2 == null || bVarC3 == null || bVarC4 == null) {
                        aVar3 = null;
                    } else {
                        q qVar3 = bVarC2.f11112b;
                        qVar3.B(16);
                        if (qVar3.c() != 1835299937) {
                            aVar3 = null;
                        } else {
                            q qVar4 = bVarC3.f11112b;
                            qVar4.B(12);
                            int iC10 = qVar4.c();
                            String[] strArr = new String[iC10];
                            for (int i35 = 0; i35 < iC10; i35++) {
                                int iC11 = qVar4.c();
                                qVar4.C(4);
                                strArr[i35] = qVar4.o(iC11 - 8);
                            }
                            int i36 = 8;
                            q qVar5 = bVarC4.f11112b;
                            qVar5.B(8);
                            ArrayList arrayList7 = new ArrayList();
                            while (true) {
                                int i37 = qVar5.f13438c;
                                int i38 = qVar5.f13437b;
                                if (i37 - i38 <= i36) {
                                    break;
                                }
                                int iC12 = qVar5.c();
                                int iC13 = qVar5.c() - 1;
                                if (iC13 < 0 || iC13 >= iC10) {
                                    i12 = iC10;
                                    a.a.m(52, "Skipped metadata with unknown key index: ", iC13, "AtomParsers");
                                } else {
                                    String str7 = strArr[iC13];
                                    int i39 = i38 + iC12;
                                    while (true) {
                                        int i40 = qVar5.f13437b;
                                        if (i40 >= i39) {
                                            i12 = iC10;
                                            aVar7 = null;
                                            break;
                                        }
                                        int iC14 = qVar5.c();
                                        i12 = iC10;
                                        if (qVar5.c() == 1684108385) {
                                            int iC15 = qVar5.c();
                                            int iC16 = qVar5.c();
                                            int i41 = iC14 - 16;
                                            byte[] bArr3 = new byte[i41];
                                            qVar5.b(0, i41, bArr3);
                                            aVar7 = new q9.a(str7, bArr3, iC16, iC15);
                                            break;
                                        }
                                        qVar5.B(i40 + iC14);
                                        iC10 = i12;
                                    }
                                    if (aVar7 != null) {
                                        arrayList7.add(aVar7);
                                    }
                                }
                                qVar5.B(i38 + iC12);
                                i36 = 8;
                                iC10 = i12;
                            }
                            if (arrayList7.isEmpty()) {
                                aVar3 = null;
                            } else {
                                aVar3 = new k9.a(arrayList7);
                            }
                        }
                    }
                } else {
                    aVar3 = null;
                }
                k9.a aVar11 = aVar3;
                ArrayList arrayListE = b.e(c0114aPop, qVar, -9223372036854775807L, null, (this.f11174a & 1) != 0, z10, new androidx.appcompat.widget.wps.fc.codec.a());
                y8.j jVar = this.f11190r;
                jVar.getClass();
                int size = arrayListE.size();
                long j11 = -9223372036854775807L;
                long j12 = -9223372036854775807L;
                int size2 = -1;
                int i42 = 0;
                while (i42 < size) {
                    m mVar = (m) arrayListE.get(i42);
                    if (mVar.f11239b == 0) {
                        aVar6 = aVar;
                        aVar4 = aVar2;
                        arrayList2 = arrayList;
                    } else {
                        j jVar2 = mVar.f11238a;
                        aVar4 = aVar2;
                        long j13 = jVar2.f11211e;
                        if (j13 == j12) {
                            j13 = mVar.f11244h;
                        }
                        long jMax = Math.max(j11, j13);
                        int i43 = jVar2.f11209b;
                        a aVar12 = new a(jVar2, mVar, jVar.r(i42, i43));
                        j0 j0Var = jVar2.f11212f;
                        boolean zEquals = "audio/true-hd".equals(j0Var.f6183l);
                        int i44 = mVar.f11241e;
                        int i45 = zEquals ? i44 * 16 : i44 + 30;
                        j0.a aVar13 = new j0.a(j0Var);
                        aVar13.f6206l = i45;
                        if (i43 == 2 && j13 > 0 && (i11 = mVar.f11239b) > 1) {
                            aVar13.f6212r = i11 / (j13 / 1000000.0f);
                        }
                        if (i43 == 1) {
                            int i46 = qVar.f19016a;
                            if ((i46 == -1 || qVar.f19017b == -1) ? false : true) {
                                aVar13.A = i46;
                                aVar13.B = qVar.f19017b;
                            }
                        }
                        k9.a[] aVarArr = new k9.a[2];
                        aVarArr[0] = aVar;
                        ArrayList arrayList8 = this.f11180h;
                        if (arrayList8.isEmpty()) {
                            i10 = 1;
                            aVar5 = null;
                        } else {
                            aVar5 = new k9.a(arrayList8);
                            i10 = 1;
                        }
                        aVarArr[i10] = aVar5;
                        k9.a aVar14 = new k9.a(new k9.a.b[0]);
                        if (i43 != i10) {
                            if (i43 == 2 && aVar11 != null) {
                                int i47 = 0;
                                while (true) {
                                    k9.a.b[] bVarArr2 = aVar11.f13366a;
                                    if (i47 >= bVarArr2.length) {
                                        break;
                                    }
                                    k9.a.b bVar = bVarArr2[i47];
                                    if (bVar instanceof q9.a) {
                                        q9.a aVar15 = (q9.a) bVar;
                                        if ("com.android.capture.fps".equals(aVar15.f15507a)) {
                                            aVar14 = new k9.a(aVar15);
                                            break;
                                        }
                                    }
                                    i47++;
                                }
                            }
                        } else if (aVar4 != null) {
                            aVar14 = aVar4;
                        }
                        int i48 = 0;
                        while (true) {
                            bVarArr = aVar14.f13366a;
                            if (i48 >= 2) {
                                break;
                            }
                            k9.a aVar16 = aVarArr[i48];
                            if (aVar16 != null) {
                                k9.a.b[] bVarArr3 = aVar16.f13366a;
                                if (bVarArr3.length != 0) {
                                    int i49 = z.f13456a;
                                    Object[] objArrCopyOf = Arrays.copyOf(bVarArr, bVarArr.length + bVarArr3.length);
                                    System.arraycopy(bVarArr3, 0, objArrCopyOf, bVarArr.length, bVarArr3.length);
                                    aVar14 = new k9.a((k9.a.b[]) objArrCopyOf);
                                }
                            }
                            i48++;
                            aVarArr = aVarArr;
                            aVar = aVar;
                        }
                        aVar6 = aVar;
                        if (bVarArr.length > 0) {
                            aVar13.f6203i = aVar14;
                        }
                        aVar12.f11197c.d(new j0(aVar13));
                        if (i43 == 2 && size2 == -1) {
                            size2 = arrayList.size();
                        }
                        arrayList2 = arrayList;
                        arrayList2.add(aVar12);
                        j11 = jMax;
                    }
                    i42++;
                    j12 = -9223372036854775807L;
                    arrayList = arrayList2;
                    aVar2 = aVar4;
                    arrayListE = arrayListE;
                    size = size;
                    aVar = aVar6;
                }
                this.f11192u = size2;
                this.f11193v = j11;
                a[] aVarArr2 = (a[]) arrayList.toArray(new a[0]);
                this.f11191s = aVarArr2;
                long[][] jArr = new long[aVarArr2.length][];
                int[] iArr = new int[aVarArr2.length];
                long[] jArr2 = new long[aVarArr2.length];
                boolean[] zArr = new boolean[aVarArr2.length];
                for (int i50 = 0; i50 < aVarArr2.length; i50++) {
                    jArr[i50] = new long[aVarArr2[i50].f11196b.f11239b];
                    jArr2[i50] = aVarArr2[i50].f11196b.f11242f[0];
                }
                int i51 = 0;
                long j14 = 0;
                while (i51 < aVarArr2.length) {
                    long j15 = Long.MAX_VALUE;
                    int i52 = -1;
                    for (int i53 = 0; i53 < aVarArr2.length; i53++) {
                        if (!zArr[i53]) {
                            long j16 = jArr2[i53];
                            if (j16 <= j15) {
                                i52 = i53;
                                j15 = j16;
                            }
                        }
                    }
                    int i54 = iArr[i52];
                    long[] jArr3 = jArr[i52];
                    jArr3[i54] = j14;
                    m mVar2 = aVarArr2[i52].f11196b;
                    j14 += (long) mVar2.d[i54];
                    int i55 = i54 + 1;
                    iArr[i52] = i55;
                    if (i55 < jArr3.length) {
                        jArr2[i52] = mVar2.f11242f[i55];
                    } else {
                        zArr[i52] = true;
                        i51++;
                    }
                }
                this.t = jArr;
                jVar.m();
                jVar.u(this);
                arrayDeque.clear();
                this.f11181i = 2;
            } else if (!arrayDeque3.isEmpty()) {
                arrayDeque3.peek().d.add(c0114aPop);
            }
        }
        if (this.f11181i != 2) {
            this.f11181i = 0;
            this.f11184l = 0;
        }
    }

    @Override // y8.h
    public final void release() {
    }
}
