package ia;

import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.google.android.exoplayer2.e1;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.m1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.collect.p;
import com.google.common.collect.t;
import com.google.common.collect.u;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import ka.z;
import u9.e0;
import u9.f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends n {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f12543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f0[] f12544c;
        public final int[][][] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final f0 f12545e;

        public a(int[] iArr, f0[] f0VarArr, int[][][] iArr2, f0 f0Var) {
            this.f12543b = iArr;
            this.f12544c = f0VarArr;
            this.d = iArr2;
            this.f12545e = f0Var;
            this.f12542a = iArr.length;
        }
    }

    @Override // ia.n
    public final void a(Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:259:0x058e  */
    /* JADX WARN: Code duplicated, block: B:294:0x05ea  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ia.n
    public final o b(e1[] e1VarArr, f0 f0Var) {
        int i10;
        int[] iArr;
        f0[] f0VarArr;
        boolean z10;
        int i11;
        String str;
        f0 f0Var2;
        int i12;
        boolean z11;
        boolean z12;
        f aVar;
        int[][][] iArr2;
        int[] iArr3;
        f0[] f0VarArr2;
        ImmutableList.a aVarBuilder;
        SparseArray sparseArray;
        int i13;
        k.a aVar2;
        e0 e0Var;
        j0[] j0VarArr;
        int i14;
        int[] iArr4;
        int i15;
        f0 f0Var3 = f0Var;
        int[] iArr5 = new int[e1VarArr.length + 1];
        int length = e1VarArr.length + 1;
        e0[][] e0VarArr = new e0[length][];
        int[][][] iArr6 = new int[e1VarArr.length + 1][][];
        char c4 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = f0Var3.f16571a;
            e0VarArr[i16] = new e0[i17];
            iArr6[i16] = new int[i17][];
        }
        int length2 = e1VarArr.length;
        int[] iArr7 = new int[length2];
        for (int i18 = 0; i18 < length2; i18++) {
            iArr7[i18] = e1VarArr[i18].p();
        }
        int i19 = 0;
        while (true) {
            i10 = 5;
            if (i19 >= f0Var3.f16571a) {
                break;
            }
            e0 e0VarA = f0Var3.a(i19);
            boolean z13 = ka.n.h(e0VarA.f16569c[c4].f6183l) == 5;
            int length3 = e1VarArr.length;
            int i20 = 0;
            int i21 = 0;
            boolean z14 = true;
            while (true) {
                int length4 = e1VarArr.length;
                j0VarArr = e0VarA.f16569c;
                i14 = e0VarA.f16567a;
                if (i20 >= length4) {
                    break;
                }
                e1 e1Var = e1VarArr[i20];
                int[] iArr8 = iArr7;
                int i22 = 0;
                int iMax = 0;
                while (true) {
                    i15 = i19;
                    if (i22 >= i14) {
                        break;
                    }
                    iMax = Math.max(iMax, e1Var.b(j0VarArr[i22]) & 7);
                    i22++;
                    i19 = i15;
                }
                boolean z15 = iArr5[i20] == 0;
                if (iMax > i21 || (iMax == i21 && z13 && !z14 && z15)) {
                    z14 = z15;
                    i21 = iMax;
                    length3 = i20;
                }
                i20++;
                iArr7 = iArr8;
                i19 = i15;
            }
            int i23 = i19;
            int[] iArr9 = iArr7;
            if (length3 == e1VarArr.length) {
                iArr4 = new int[i14];
            } else {
                e1 e1Var2 = e1VarArr[length3];
                int[] iArr10 = new int[i14];
                for (int i24 = 0; i24 < i14; i24++) {
                    iArr10[i24] = e1Var2.b(j0VarArr[i24]);
                }
                iArr4 = iArr10;
            }
            int i25 = iArr5[length3];
            e0VarArr[length3][i25] = e0VarA;
            iArr6[length3][i25] = iArr4;
            iArr5[length3] = i25 + 1;
            i19 = i23 + 1;
            f0Var3 = f0Var;
            iArr7 = iArr9;
            c4 = 0;
        }
        int[] iArr11 = iArr7;
        f0[] f0VarArr3 = new f0[e1VarArr.length];
        String[] strArr = new String[e1VarArr.length];
        int[] iArr12 = new int[e1VarArr.length];
        for (int i26 = 0; i26 < e1VarArr.length; i26++) {
            int i27 = iArr5[i26];
            f0VarArr3[i26] = new f0((e0[]) z.C(i27, e0VarArr[i26]));
            iArr6[i26] = (int[][]) z.C(i27, iArr6[i26]);
            strArr[i26] = e1VarArr[i26].getName();
            iArr12[i26] = ((com.google.android.exoplayer2.f) e1VarArr[i26]).f6091a;
        }
        a aVar3 = new a(iArr12, f0VarArr3, iArr6, new f0((e0[]) z.C(iArr5[e1VarArr.length], e0VarArr[e1VarArr.length])));
        d dVar = (d) this;
        d.c cVar = dVar.f12488c.get();
        int i28 = aVar3.f12542a;
        f.a[] aVarArr = new f.a[i28];
        int i29 = 2;
        Pair pairG = d.g(2, aVar3, iArr6, new u8.c(i10, cVar, iArr11), new z9.b(i29));
        if (pairG != null) {
            aVarArr[((Integer) pairG.second).intValue()] = (f.a) pairG.first;
        }
        int i30 = 0;
        while (true) {
            iArr = aVar3.f12543b;
            f0VarArr = aVar3.f12544c;
            if (i30 >= i28) {
                z10 = false;
                break;
            }
            if (2 == iArr[i30] && f0VarArr[i30].f16571a > 0) {
                z10 = true;
                break;
            }
            i30++;
        }
        Pair pairG2 = d.g(1, aVar3, iArr6, new u8.e(i29, cVar, z10), new c(1));
        if (pairG2 != null) {
            aVarArr[((Integer) pairG2.second).intValue()] = (f.a) pairG2.first;
        }
        if (pairG2 == null) {
            str = null;
            i11 = 0;
        } else {
            f.a aVar4 = (f.a) pairG2.first;
            i11 = 0;
            str = aVar4.f12539a.f16569c[aVar4.f12540b[0]].f6175c;
        }
        int i31 = 3;
        Pair pairG3 = d.g(3, aVar3, iArr6, new a5.g(i10, cVar, str), new c(i11));
        if (pairG3 != null) {
            aVarArr[((Integer) pairG3.second).intValue()] = (f.a) pairG3.first;
        }
        int i32 = 0;
        while (i32 < i28) {
            int i33 = iArr[i32];
            if (i33 != i29 && i33 != 1 && i33 != i31) {
                f0 f0Var4 = f0VarArr[i32];
                int[][] iArr13 = iArr6[i32];
                e0 e0Var2 = null;
                int i34 = 0;
                int i35 = 0;
                d.b bVar = null;
                while (i34 < f0Var4.f16571a) {
                    e0 e0VarA2 = f0Var4.a(i34);
                    int[] iArr14 = iArr13[i34];
                    e0 e0Var3 = e0Var2;
                    f0 f0Var5 = f0Var4;
                    d.b bVar2 = bVar;
                    int i36 = 0;
                    while (i36 < e0VarA2.f16567a) {
                        int[][] iArr15 = iArr13;
                        if (d.d(iArr14[i36], cVar.K)) {
                            e0Var = e0VarA2;
                            d.b bVar3 = new d.b(e0VarA2.f16569c[i36], iArr14[i36]);
                            if (bVar2 == null || com.google.common.collect.h.f8364a.c(bVar3.f12507b, bVar2.f12507b).c(bVar3.f12506a, bVar2.f12506a).e() > 0) {
                                i35 = i36;
                                bVar2 = bVar3;
                                e0Var3 = e0Var;
                            }
                            i36++;
                            iArr13 = iArr15;
                            e0VarA2 = e0Var;
                        } else {
                            e0Var = e0VarA2;
                        }
                        i35 = i35;
                        i36++;
                        iArr13 = iArr15;
                        e0VarA2 = e0Var;
                    }
                    i34++;
                    bVar = bVar2;
                    e0Var2 = e0Var3;
                    f0Var4 = f0Var5;
                }
                aVarArr[i32] = e0Var2 == null ? null : new f.a(0, e0Var2, new int[]{i35});
            }
            i32++;
            i29 = 2;
            i31 = 3;
        }
        SparseArray sparseArray2 = new SparseArray();
        for (int i37 = 0; i37 < i28; i37++) {
            f0 f0Var6 = f0VarArr[i37];
            for (int i38 = 0; i38 < f0Var6.f16571a; i38++) {
                d.e(sparseArray2, cVar.x.f12550a.get(f0Var6.a(i38)), i37);
            }
        }
        int i39 = 0;
        while (true) {
            f0Var2 = aVar3.f12545e;
            if (i39 >= f0Var2.f16571a) {
                break;
            }
            d.e(sparseArray2, cVar.x.f12550a.get(f0Var2.a(i39)), -1);
            i39++;
        }
        for (int i40 = 0; i40 < sparseArray2.size(); i40++) {
            Pair pair = (Pair) sparseArray2.valueAt(i40);
            int iKeyAt = sparseArray2.keyAt(i40);
            k.a aVar5 = (k.a) pair.first;
            int iIntValue = ((Integer) pair.second).intValue();
            int i41 = 0;
            while (i41 < i28) {
                if (iIntValue == i41) {
                    sparseArray = sparseArray2;
                    i13 = iIntValue;
                    aVar2 = aVar5;
                    aVarArr[i41] = new f.a(0, aVar5.f12552a, Ints.K(aVar5.f12553b));
                } else {
                    sparseArray = sparseArray2;
                    i13 = iIntValue;
                    aVar2 = aVar5;
                    if (iArr[i41] == iKeyAt) {
                        aVarArr[i41] = null;
                    }
                }
                i41++;
                sparseArray2 = sparseArray;
                iIntValue = i13;
                aVar5 = aVar2;
            }
        }
        for (int i42 = 0; i42 < i28; i42++) {
            f0 f0Var7 = f0VarArr[i42];
            Map<f0, d.e> map = cVar.N.get(i42);
            if (map != null && map.containsKey(f0Var7)) {
                f0 f0Var8 = f0VarArr[i42];
                Map<f0, d.e> map2 = cVar.N.get(i42);
                d.e eVar = map2 != null ? map2.get(f0Var8) : null;
                aVarArr[i42] = eVar == null ? null : new f.a(eVar.f12511c, f0Var8.a(eVar.f12509a), eVar.f12510b);
            }
        }
        for (int i43 = 0; i43 < i28; i43++) {
            if (cVar.O.get(i43) || cVar.f12576y.contains(Integer.valueOf(iArr[i43]))) {
                aVarArr[i43] = null;
            }
        }
        ja.d dVar2 = dVar.f12599a;
        dVar2.getClass();
        ((ia.a.b) dVar.f12487b).getClass();
        ArrayList arrayList = new ArrayList();
        for (int i44 = 0; i44 < i28; i44++) {
            f.a aVar6 = aVarArr[i44];
            if (aVar6 == null || aVar6.f12540b.length <= 1) {
                aVarBuilder = null;
            } else {
                aVarBuilder = ImmutableList.builder();
                aVarBuilder.c(new ia.a.C0132a(0L, 0L));
            }
            arrayList.add(aVarBuilder);
        }
        long[][] jArr = new long[i28][];
        int i45 = 0;
        while (i45 < i28) {
            f.a aVar7 = aVarArr[i45];
            if (aVar7 == null) {
                jArr[i45] = new long[0];
                f0VarArr2 = f0VarArr;
            } else {
                int[] iArr16 = aVar7.f12540b;
                jArr[i45] = new long[iArr16.length];
                int i46 = 0;
                while (i46 < iArr16.length) {
                    jArr[i45][i46] = aVar7.f12539a.f16569c[iArr16[i46]].f6179h;
                    i46++;
                    iArr16 = iArr16;
                    f0VarArr = f0VarArr;
                }
                f0VarArr2 = f0VarArr;
                Arrays.sort(jArr[i45]);
            }
            i45++;
            f0VarArr = f0VarArr2;
        }
        f0[] f0VarArr4 = f0VarArr;
        int[] iArr17 = new int[i28];
        long[] jArr2 = new long[i28];
        for (int i47 = 0; i47 < i28; i47++) {
            long[] jArr3 = jArr[i47];
            jArr2[i47] = jArr3.length == 0 ? 0L : jArr3[0];
        }
        ia.a.u(arrayList, jArr2);
        Ordering orderingNatural = Ordering.natural();
        orderingNatural.getClass();
        t tVar = new t(orderingNatural);
        rb.a.j(2, "expectedValuesPerKey");
        p pVarA = new u(tVar).a();
        int i48 = 0;
        while (i48 < i28) {
            long[] jArr4 = jArr[i48];
            f0 f0Var9 = f0Var2;
            if (jArr4.length <= 1) {
                iArr2 = iArr6;
                iArr3 = iArr;
            } else {
                int length5 = jArr4.length;
                double[] dArr = new double[length5];
                int i49 = 0;
                while (true) {
                    long[] jArr5 = jArr[i48];
                    iArr2 = iArr6;
                    double dLog = 0.0d;
                    iArr3 = iArr;
                    if (i49 >= jArr5.length) {
                        break;
                    }
                    long j10 = jArr5[i49];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i49] = dLog;
                    i49++;
                    iArr6 = iArr2;
                    iArr = iArr3;
                }
                int i50 = length5 - 1;
                double d = dArr[i50] - dArr[0];
                int i51 = 0;
                while (i51 < i50) {
                    double d10 = dArr[i51];
                    int i52 = i51 + 1;
                    pVarA.put(Double.valueOf(d == 0.0d ? 1.0d : (((d10 + dArr[i52]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i48));
                    i51 = i52;
                }
            }
            i48++;
            f0Var2 = f0Var9;
            aVar3 = aVar3;
            iArr6 = iArr2;
            iArr = iArr3;
        }
        a aVar8 = aVar3;
        int[][][] iArr18 = iArr6;
        int[] iArr19 = iArr;
        f0 f0Var10 = f0Var2;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) pVarA.values());
        for (int i53 = 0; i53 < immutableListCopyOf.size(); i53++) {
            int iIntValue2 = ((Integer) immutableListCopyOf.get(i53)).intValue();
            int i54 = iArr17[iIntValue2] + 1;
            iArr17[iIntValue2] = i54;
            jArr2[iIntValue2] = jArr[iIntValue2][i54];
            ia.a.u(arrayList, jArr2);
        }
        for (int i55 = 0; i55 < i28; i55++) {
            if (arrayList.get(i55) != null) {
                jArr2[i55] = jArr2[i55] * 2;
            }
        }
        ia.a.u(arrayList, jArr2);
        ImmutableList.a aVarBuilder2 = ImmutableList.builder();
        for (int i56 = 0; i56 < arrayList.size(); i56++) {
            ImmutableList.a aVar9 = (ImmutableList.a) arrayList.get(i56);
            aVarBuilder2.c(aVar9 == null ? ImmutableList.of() : aVar9.f());
        }
        ImmutableList immutableListF = aVarBuilder2.f();
        f[] fVarArr = new f[i28];
        for (int i57 = 0; i57 < i28; i57++) {
            f.a aVar10 = aVarArr[i57];
            if (aVar10 != null) {
                int[] iArr20 = aVar10.f12540b;
                if (iArr20.length != 0) {
                    if (iArr20.length == 1) {
                        aVar = new g(iArr20[0], aVar10.f12541c, aVar10.f12539a);
                    } else {
                        long j11 = 25000;
                        aVar = new ia.a(aVar10.f12539a, iArr20, aVar10.f12541c, dVar2, Constants.CP_MAC_ROMAN, j11, j11, 1279, 719, 0.7f, 0.75f, (ImmutableList) immutableListF.get(i57), ka.c.f13378a);
                    }
                    fVarArr[i57] = aVar;
                }
            }
        }
        f1[] f1VarArr = new f1[i28];
        for (int i58 = 0; i58 < i28; i58++) {
            f1VarArr[i58] = !(cVar.O.get(i58) || cVar.f12576y.contains(Integer.valueOf(iArr19[i58]))) && (iArr19[i58] == -2 || fVarArr[i58] != null) ? f1.f6103b : null;
        }
        if (cVar.L) {
            int i59 = -1;
            int i60 = -1;
            int i61 = 0;
            while (true) {
                if (i61 >= i28) {
                    i12 = -1;
                    z11 = true;
                    break;
                }
                int i62 = iArr19[i61];
                f fVar = fVarArr[i61];
                if (i62 == 1 || i62 == 2) {
                    if (fVar != null) {
                        int[][] iArr21 = iArr18[i61];
                        int iIndexOf = f0VarArr4[i61].f16572b.indexOf(fVar.c());
                        if (iIndexOf < 0) {
                            iIndexOf = -1;
                        }
                        int i63 = 0;
                        while (true) {
                            if (i63 >= fVar.length()) {
                                z12 = true;
                                break;
                            }
                            if ((iArr21[iIndexOf][fVar.j(i63)] & 32) != 32) {
                                z12 = false;
                                break;
                            }
                            i63++;
                        }
                        if (z12) {
                            if (i62 == 1) {
                                i12 = -1;
                                if (i60 != -1) {
                                    z11 = false;
                                    break;
                                }
                                i60 = i61;
                            } else {
                                i12 = -1;
                                if (i59 != -1) {
                                    z11 = false;
                                    break;
                                }
                                i59 = i61;
                            }
                        }
                    }
                }
                i61++;
            }
            if (((i60 == i12 || i59 == i12) ? false : true) & z11) {
                f1 f1Var = new f1(true);
                f1VarArr[i60] = f1Var;
                f1VarArr[i59] = f1Var;
            }
        }
        Pair pairCreate = Pair.create(f1VarArr, fVarArr);
        i[] iVarArr = (i[]) pairCreate.second;
        ImmutableList.a aVar11 = new ImmutableList.a();
        for (int i64 = 0; i64 < i28; i64++) {
            f0 f0Var11 = f0VarArr4[i64];
            i iVar = iVarArr[i64];
            for (int i65 = 0; i65 < f0Var11.f16571a; i65++) {
                e0 e0VarA3 = f0Var11.a(i65);
                int i66 = e0VarA3.f16567a;
                int[] iArr22 = new int[i66];
                boolean[] zArr = new boolean[i66];
                int i67 = 0;
                while (i67 < e0VarA3.f16567a) {
                    a aVar12 = aVar8;
                    iArr22[i67] = aVar12.d[i64][i65][i67] & 7;
                    if (iVar != null && iVar.c().equals(e0VarA3)) {
                        boolean z16 = iVar.t(i67) != -1;
                        zArr[i67] = z16;
                        i67++;
                        aVar8 = aVar12;
                    }
                    zArr[i67] = z16;
                    i67++;
                    aVar8 = aVar12;
                }
                aVar11.c(new m1.a(e0VarA3, iArr22, iArr19[i64], zArr));
            }
        }
        a aVar13 = aVar8;
        for (int i68 = 0; i68 < f0Var10.f16571a; i68++) {
            e0 e0VarA4 = f0Var10.a(i68);
            int[] iArr23 = new int[e0VarA4.f16567a];
            Arrays.fill(iArr23, 0);
            aVar11.c(new m1.a(e0VarA4, iArr23, ka.n.h(e0VarA4.f16569c[0].f6183l), new boolean[e0VarA4.f16567a]));
        }
        return new o((f1[]) pairCreate.first, (f[]) pairCreate.second, new m1(aVar11.f()), aVar13);
    }
}
