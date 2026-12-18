package h9;

import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements y8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<ka.w> f11885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.q f11886c;
    public final SparseIntArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0.c f11887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseArray<d0> f11888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseBooleanArray f11889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f11890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f11891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a0 f11892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y8.j f11893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11894l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11895m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11896n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d0 f11898p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11899q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11900r;

    public class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i9.b f11901a = new i9.b(new byte[4], 1, 0);

        public a() {
        }

        @Override // h9.x
        public final void b(ka.w wVar, y8.j jVar, d0.d dVar) {
        }

        @Override // h9.x
        public final void c(ka.q qVar) {
            c0 c0Var;
            if (qVar.r() == 0 && (qVar.r() & 128) != 0) {
                qVar.C(6);
                int i10 = (qVar.f13438c - qVar.f13437b) / 4;
                int i11 = 0;
                while (true) {
                    c0Var = c0.this;
                    if (i11 >= i10) {
                        break;
                    }
                    i9.b bVar = this.f11901a;
                    qVar.b(0, 4, bVar.f12455b);
                    bVar.k(0);
                    int iG = bVar.g(16);
                    bVar.m(3);
                    if (iG == 0) {
                        bVar.m(13);
                    } else {
                        int iG2 = bVar.g(13);
                        if (c0Var.f11888f.get(iG2) == null) {
                            c0Var.f11888f.put(iG2, new y(c0Var.new b(iG2)));
                            c0Var.f11894l++;
                        }
                    }
                    i11++;
                }
                if (c0Var.f11884a != 2) {
                    c0Var.f11888f.remove(0);
                }
            }
        }
    }

    public class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i9.b f11903a = new i9.b(new byte[5], 1, 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<d0> f11904b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseIntArray f11905c = new SparseIntArray();
        public final int d;

        public b(int i10) {
            this.d = i10;
        }

        @Override // h9.x
        public final void b(ka.w wVar, y8.j jVar, d0.d dVar) {
        }

        /* JADX WARN: Code duplicated, block: B:48:0x0127  */
        /* JADX WARN: Code duplicated, block: B:52:0x0134  */
        /* JADX WARN: Code duplicated, block: B:57:0x0147  */
        /* JADX WARN: Code duplicated, block: B:58:0x014e  */
        @Override // h9.x
        public final void c(ka.q qVar) {
            ka.w wVar;
            SparseBooleanArray sparseBooleanArray;
            SparseArray<d0> sparseArray;
            ka.w wVar2;
            int i10;
            SparseArray<d0> sparseArray2;
            int i11;
            SparseIntArray sparseIntArray;
            int i12;
            SparseArray<d0> sparseArray3;
            SparseIntArray sparseIntArray2;
            if (qVar.r() != 2) {
                return;
            }
            c0 c0Var = c0.this;
            int i13 = c0Var.f11884a;
            int i14 = 0;
            List<ka.w> list = c0Var.f11885b;
            if (i13 == 1 || i13 == 2 || c0Var.f11894l == 1) {
                wVar = list.get(0);
            } else {
                wVar = new ka.w(list.get(0).c());
                list.add(wVar);
            }
            if ((qVar.r() & 128) == 0) {
                return;
            }
            qVar.C(1);
            int iW = qVar.w();
            int i15 = 3;
            qVar.C(3);
            i9.b bVar = this.f11903a;
            qVar.b(0, 2, bVar.f12455b);
            bVar.k(0);
            bVar.m(3);
            c0Var.f11900r = bVar.g(13);
            qVar.b(0, 2, bVar.f12455b);
            bVar.k(0);
            bVar.m(4);
            qVar.C(bVar.g(12));
            d0.c cVar = c0Var.f11887e;
            int i16 = c0Var.f11884a;
            if (i16 == 2 && c0Var.f11898p == null) {
                d0 d0VarA = cVar.a(21, new d0.b(21, null, null, ka.z.f13460f));
                c0Var.f11898p = d0VarA;
                if (d0VarA != null) {
                    d0VarA.b(wVar, c0Var.f11893k, new d0.d(iW, 21, 8192));
                }
            }
            SparseArray<d0> sparseArray4 = this.f11904b;
            sparseArray4.clear();
            SparseIntArray sparseIntArray3 = this.f11905c;
            sparseIntArray3.clear();
            int i17 = qVar.f13438c - qVar.f13437b;
            while (true) {
                sparseBooleanArray = c0Var.f11889g;
                if (i17 <= 0) {
                    break;
                }
                qVar.b(i14, 5, bVar.f12455b);
                bVar.k(i14);
                int iG = bVar.g(8);
                bVar.m(i15);
                int iG2 = bVar.g(13);
                bVar.m(4);
                int iG3 = bVar.g(12);
                int i18 = qVar.f13437b;
                int i19 = iG3 + i18;
                ka.w wVar3 = wVar;
                int i20 = iW;
                i9.b bVar2 = bVar;
                String strTrim = null;
                ArrayList arrayList = null;
                int i21 = -1;
                while (true) {
                    if (qVar.f13437b >= i19) {
                        sparseArray2 = sparseArray4;
                        i11 = iG2;
                        break;
                    }
                    int iR = qVar.r();
                    sparseArray2 = sparseArray4;
                    int iR2 = qVar.f13437b + qVar.r();
                    i11 = iG2;
                    if (iR2 > i19) {
                        break;
                    }
                    if (iR == 5) {
                        long jS = qVar.s();
                        if (jS == 1094921523) {
                            sparseIntArray2 = sparseIntArray3;
                            i21 = 129;
                        } else if (jS == 1161904947) {
                            sparseIntArray2 = sparseIntArray3;
                            i21 = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                        } else if (jS == 1094921524) {
                            sparseIntArray2 = sparseIntArray3;
                            i21 = ShapeTypes.ACTION_BUTTON_MOVIE;
                        } else if (jS == 1212503619) {
                            sparseIntArray2 = sparseIntArray3;
                            i21 = 36;
                        } else {
                            sparseIntArray2 = sparseIntArray3;
                        }
                    } else if (iR == 106) {
                        sparseIntArray2 = sparseIntArray3;
                        i21 = 129;
                    } else if (iR == 122) {
                        sparseIntArray2 = sparseIntArray3;
                        i21 = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                    } else if (iR == 127) {
                        if (qVar.r() == 21) {
                            sparseIntArray2 = sparseIntArray3;
                            i21 = ShapeTypes.ACTION_BUTTON_MOVIE;
                        } else {
                            sparseIntArray2 = sparseIntArray3;
                        }
                    } else if (iR == 123) {
                        sparseIntArray2 = sparseIntArray3;
                        i21 = ShapeTypes.FLOW_CHART_MULTIDOCUMENT;
                    } else if (iR == 10) {
                        strTrim = qVar.o(3).trim();
                        sparseIntArray2 = sparseIntArray3;
                    } else if (iR == 89) {
                        arrayList = new ArrayList();
                        while (qVar.f13437b < iR2) {
                            String strTrim2 = qVar.o(3).trim();
                            qVar.r();
                            byte[] bArr = new byte[4];
                            qVar.b(0, 4, bArr);
                            arrayList.add(new d0.a(strTrim2, bArr));
                            sparseIntArray3 = sparseIntArray3;
                        }
                        sparseIntArray2 = sparseIntArray3;
                        i21 = 89;
                    } else {
                        sparseIntArray2 = sparseIntArray3;
                        if (iR == 111) {
                            i21 = 257;
                        }
                    }
                    qVar.C(iR2 - qVar.f13437b);
                    sparseIntArray3 = sparseIntArray2;
                    sparseArray4 = sparseArray2;
                    iG2 = i11;
                }
                SparseIntArray sparseIntArray4 = sparseIntArray3;
                qVar.B(i19);
                d0.b bVar3 = new d0.b(i21, strTrim, arrayList, Arrays.copyOfRange(qVar.f13436a, i18, i19));
                if (iG == 6 || iG == 5) {
                    iG = i21;
                }
                i17 -= iG3 + 5;
                int i22 = i16 == 2 ? iG : i11;
                if (sparseBooleanArray.get(i22)) {
                    sparseIntArray = sparseIntArray4;
                    sparseArray3 = sparseArray2;
                } else {
                    d0 d0VarA2 = (i16 == 2 && iG == 21) ? c0Var.f11898p : cVar.a(iG, bVar3);
                    if (i16 == 2) {
                        sparseIntArray = sparseIntArray4;
                        i12 = i11;
                        if (i12 >= sparseIntArray.get(i22, 8192)) {
                            sparseArray3 = sparseArray2;
                        }
                    } else {
                        sparseIntArray = sparseIntArray4;
                        i12 = i11;
                    }
                    sparseIntArray.put(i22, i12);
                    sparseArray3 = sparseArray2;
                    sparseArray3.put(i22, d0VarA2);
                }
                sparseIntArray3 = sparseIntArray;
                sparseArray4 = sparseArray3;
                bVar = bVar2;
                wVar = wVar3;
                iW = i20;
                i14 = 0;
                i15 = 3;
            }
            ka.w wVar4 = wVar;
            int i23 = iW;
            SparseIntArray sparseIntArray5 = sparseIntArray3;
            SparseArray<d0> sparseArray5 = sparseArray4;
            int size = sparseIntArray5.size();
            int i24 = 0;
            while (true) {
                sparseArray = c0Var.f11888f;
                if (i24 >= size) {
                    break;
                }
                int iKeyAt = sparseIntArray5.keyAt(i24);
                int iValueAt = sparseIntArray5.valueAt(i24);
                sparseBooleanArray.put(iKeyAt, true);
                c0Var.f11890h.put(iValueAt, true);
                d0 d0VarValueAt = sparseArray5.valueAt(i24);
                if (d0VarValueAt != null) {
                    if (d0VarValueAt != c0Var.f11898p) {
                        y8.j jVar = c0Var.f11893k;
                        i10 = i23;
                        d0.d dVar = new d0.d(i10, iKeyAt, 8192);
                        wVar2 = wVar4;
                        d0VarValueAt.b(wVar2, jVar, dVar);
                    } else {
                        wVar2 = wVar4;
                        i10 = i23;
                    }
                    sparseArray.put(iValueAt, d0VarValueAt);
                } else {
                    wVar2 = wVar4;
                    i10 = i23;
                }
                i24++;
                wVar4 = wVar2;
                i23 = i10;
            }
            if (i16 == 2) {
                if (!c0Var.f11895m) {
                    c0Var.f11893k.m();
                    c0Var.f11894l = 0;
                    c0Var.f11895m = true;
                }
                return;
            }
            sparseArray.remove(this.d);
            int i25 = i16 == 1 ? 0 : c0Var.f11894l - 1;
            c0Var.f11894l = i25;
            if (i25 == 0) {
                c0Var.f11893k.m();
                c0Var.f11895m = true;
            }
        }
    }

    public c0() {
        this(1, new ka.w(0L), new g(0, ImmutableList.of()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v8 */
    @Override // y8.h
    public final int b(y8.i iVar, y8.t tVar) throws ParserException {
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        y8.j jVar;
        y8.u bVar;
        long j10;
        int i12;
        long j11;
        boolean z13;
        long length = iVar.getLength();
        boolean z14 = this.f11895m;
        int i13 = this.f11884a;
        if (z14) {
            boolean z15 = (length == -1 || i13 == 2) ? false : true;
            i10 = i13;
            b0 b0Var = this.f11891i;
            if (z15 && !b0Var.d) {
                int i14 = this.f11900r;
                if (i14 <= 0) {
                    b0Var.a(iVar);
                    return 0;
                }
                boolean z16 = b0Var.f11877f;
                ka.q qVar = b0Var.f11875c;
                int i15 = b0Var.f11873a;
                if (z16) {
                    if (b0Var.f11879h != -9223372036854775807L) {
                        if (b0Var.f11876e) {
                            long j12 = b0Var.f11878g;
                            if (j12 != -9223372036854775807L) {
                                ka.w wVar = b0Var.f11874b;
                                long jB = wVar.b(b0Var.f11879h) - wVar.b(j12);
                                b0Var.f11880i = jB;
                                if (jB < 0) {
                                    StringBuilder sb2 = new StringBuilder(65);
                                    sb2.append("Invalid duration: ");
                                    sb2.append(jB);
                                    sb2.append(". Using TIME_UNSET instead.");
                                    Log.w("TsDurationReader", sb2.toString());
                                    b0Var.f11880i = -9223372036854775807L;
                                }
                            }
                        } else {
                            int iMin = (int) Math.min(i15, iVar.getLength());
                            long j13 = 0;
                            if (iVar.getPosition() != j13) {
                                tVar.f19022a = j13;
                                i12 = 1;
                            } else {
                                qVar.y(iMin);
                                iVar.i();
                                iVar.a(0, iMin, qVar.f13436a);
                                int i16 = qVar.f13437b;
                                int i17 = qVar.f13438c;
                                while (true) {
                                    if (i16 >= i17) {
                                        j10 = -9223372036854775807L;
                                        break;
                                    }
                                    if (qVar.f13436a[i16] == 71) {
                                        long jK = alldocumentreader.office.viewer.filereader.utils.o.k(qVar, i16, i14);
                                        if (jK != -9223372036854775807L) {
                                            j10 = jK;
                                            break;
                                        }
                                    }
                                    i16++;
                                }
                                b0Var.f11878g = j10;
                                b0Var.f11876e = true;
                                i12 = 0;
                            }
                        }
                    }
                    b0Var.a(iVar);
                    return 0;
                }
                long length2 = iVar.getLength();
                int iMin2 = (int) Math.min(i15, length2);
                long j14 = length2 - ((long) iMin2);
                if (iVar.getPosition() != j14) {
                    tVar.f19022a = j14;
                    i12 = 1;
                } else {
                    qVar.y(iMin2);
                    iVar.i();
                    iVar.a(0, iMin2, qVar.f13436a);
                    int i18 = qVar.f13437b;
                    int i19 = qVar.f13438c;
                    int i20 = i19 - 188;
                    while (true) {
                        if (i20 < i18) {
                            j11 = -9223372036854775807L;
                            break;
                        }
                        byte[] bArr = qVar.f13436a;
                        int i21 = -4;
                        int i22 = 0;
                        while (true) {
                            if (i21 > 4) {
                                z13 = false;
                                break;
                            }
                            int i23 = (i21 * 188) + i20;
                            if (i23 < i18 || i23 >= i19 || bArr[i23] != 71) {
                                i22 = 0;
                            } else {
                                i22++;
                                if (i22 == 5) {
                                    z13 = true;
                                    break;
                                }
                            }
                            i21++;
                        }
                        if (z13) {
                            long jK2 = alldocumentreader.office.viewer.filereader.utils.o.k(qVar, i20, i14);
                            if (jK2 != -9223372036854775807L) {
                                j11 = jK2;
                                break;
                            }
                        }
                        i20--;
                    }
                    b0Var.f11879h = j11;
                    b0Var.f11877f = true;
                    i12 = 0;
                }
                return i12;
            }
            if (this.f11896n) {
                i10 = i10;
                z10 = 0;
            } else {
                this.f11896n = true;
                long j15 = b0Var.f11880i;
                if (j15 != -9223372036854775807L) {
                    z12 = false;
                    a0 a0Var = new a0(b0Var.f11874b, j15, length, this.f11900r, 112800);
                    this.f11892j = a0Var;
                    jVar = this.f11893k;
                    bVar = a0Var.f18958a;
                } else {
                    z12 = false;
                    jVar = this.f11893k;
                    bVar = new y8.u.b(j15);
                }
                jVar.u(bVar);
                z10 = z12;
            }
            if (this.f11897o) {
                this.f11897o = z10;
                f(0L, 0L);
                if (iVar.getPosition() != 0) {
                    tVar.f19022a = 0L;
                    return 1;
                }
            }
            a0 a0Var2 = this.f11892j;
            if (a0Var2 != null) {
                if (a0Var2.f18960c != null) {
                    return a0Var2.a(iVar, tVar);
                }
            }
        } else {
            i10 = i13;
            z10 = 0;
        }
        ka.q qVar2 = this.f11886c;
        byte[] bArr2 = qVar2.f13436a;
        int i24 = qVar2.f13437b;
        if (9400 - i24 < 188) {
            int i25 = qVar2.f13438c - i24;
            if (i25 > 0) {
                System.arraycopy(bArr2, i24, bArr2, z10, i25);
            }
            qVar2.z(i25, bArr2);
        }
        while (true) {
            int i26 = qVar2.f13438c;
            if (i26 - qVar2.f13437b >= 188) {
                z11 = true;
                break;
            }
            int i27 = iVar.read(bArr2, i26, 9400 - i26);
            if (i27 == -1) {
                z11 = false;
                break;
            }
            qVar2.A(i26 + i27);
        }
        if (!z11) {
            return -1;
        }
        int i28 = qVar2.f13437b;
        int i29 = qVar2.f13438c;
        byte[] bArr3 = qVar2.f13436a;
        int i30 = i28;
        while (i30 < i29 && bArr3[i30] != 71) {
            i30++;
        }
        qVar2.B(i30);
        int i31 = i30 + 188;
        if (i31 > i29) {
            int i32 = (i30 - i28) + this.f11899q;
            this.f11899q = i32;
            i11 = i10;
            if (i11 == 2 && i32 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            i11 = i10;
            this.f11899q = z10;
        }
        int i33 = qVar2.f13438c;
        if (i31 > i33) {
            return z10;
        }
        int iC = qVar2.c();
        if ((8388608 & iC) != 0) {
            qVar2.B(i31);
            return z10;
        }
        int i34 = ((4194304 & iC) != 0 ? 1 : 0) | z10;
        int i35 = (2096896 & iC) >> 8;
        boolean z17 = (iC & 32) != 0;
        d0 d0Var = (iC & 16) != 0 ? this.f11888f.get(i35) : null;
        if (d0Var == null) {
            qVar2.B(i31);
            return z10;
        }
        if (i11 != 2) {
            int i36 = iC & 15;
            SparseIntArray sparseIntArray = this.d;
            int i37 = sparseIntArray.get(i35, i36 - 1);
            sparseIntArray.put(i35, i36);
            if (i37 == i36) {
                qVar2.B(i31);
                return z10;
            }
            if (i36 != ((i37 + 1) & 15)) {
                d0Var.a();
            }
        }
        if (z17) {
            int iR = qVar2.r();
            i34 |= (qVar2.r() & 64) != 0 ? 2 : 0;
            qVar2.C(iR - 1);
        }
        boolean z18 = this.f11895m;
        if (i11 == 2 || z18 || !this.f11890h.get(i35, z10)) {
            qVar2.A(i31);
            d0Var.c(i34, qVar2);
            qVar2.A(i33);
        }
        if (i11 != 2 && !z18 && this.f11895m && length != -1) {
            this.f11897o = true;
        }
        qVar2.B(i31);
        return z10;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) throws EOFException, InterruptedIOException {
        boolean z10;
        byte[] bArr = this.f11886c.f13436a;
        y8.e eVar = (y8.e) iVar;
        eVar.e(bArr, 0, 940, false);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    z10 = true;
                    break;
                }
                if (bArr[(i11 * 188) + i10] != 71) {
                    z10 = false;
                    break;
                }
                i11++;
            }
            if (z10) {
                eVar.j(i10);
                return true;
            }
        }
        return false;
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        a0 a0Var;
        ka.a.e(this.f11884a != 2);
        List<ka.w> list = this.f11885b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ka.w wVar = list.get(i10);
            boolean z10 = wVar.d() == -9223372036854775807L;
            if (!z10) {
                long jC = wVar.c();
                z10 = (jC == -9223372036854775807L || jC == 0 || jC == j11) ? false : true;
            }
            if (z10) {
                wVar.e(j11);
            }
        }
        if (j11 != 0 && (a0Var = this.f11892j) != null) {
            a0Var.c(j11);
        }
        this.f11886c.y(0);
        this.d.clear();
        int i11 = 0;
        while (true) {
            SparseArray<d0> sparseArray = this.f11888f;
            if (i11 >= sparseArray.size()) {
                this.f11899q = 0;
                return;
            } else {
                sparseArray.valueAt(i11).a();
                i11++;
            }
        }
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.f11893k = jVar;
    }

    @Override // y8.h
    public final void release() {
    }

    public c0(int i10, ka.w wVar, g gVar) {
        this.f11887e = gVar;
        this.f11884a = i10;
        if (i10 == 1 || i10 == 2) {
            this.f11885b = Collections.singletonList(wVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f11885b = arrayList;
            arrayList.add(wVar);
        }
        this.f11886c = new ka.q(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f11889g = sparseBooleanArray;
        this.f11890h = new SparseBooleanArray();
        SparseArray<d0> sparseArray = new SparseArray<>();
        this.f11888f = sparseArray;
        this.d = new SparseIntArray();
        this.f11891i = new b0();
        this.f11893k = y8.j.W;
        this.f11900r = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseArray.put(sparseArray2.keyAt(i11), (d0) sparseArray2.valueAt(i11));
        }
        sparseArray.put(0, new y(new a()));
        this.f11898p = null;
    }
}
