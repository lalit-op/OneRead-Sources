package ma;

import java.util.ArrayList;
import java.util.zip.Inflater;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    public static ArrayList<d.a> a(q qVar) {
        ArrayList<d.a> arrayList;
        int i10;
        d.a aVar;
        ArrayList<d.a> arrayList2;
        q qVar2 = qVar;
        d.a aVar2 = null;
        if (qVar.r() != 0) {
            return null;
        }
        qVar2.C(7);
        int iC = qVar.c();
        int i11 = 1;
        if (iC == 1684433976) {
            q qVar3 = new q();
            Inflater inflater = new Inflater(true);
            try {
                boolean zX = z.x(qVar2, qVar3, inflater);
                inflater.end();
                if (!zX) {
                    return null;
                }
                qVar2 = qVar3;
            } catch (Throwable th2) {
                inflater.end();
                throw th2;
            }
        } else if (iC != 1918990112) {
            return null;
        }
        ArrayList<d.a> arrayList3 = new ArrayList<>();
        int i12 = qVar2.f13437b;
        int i13 = qVar2.f13438c;
        while (i12 < i13) {
            int iC2 = qVar2.c() + i12;
            if (iC2 > i12 && iC2 <= i13) {
                if (qVar2.c() == 1835365224) {
                    int iC3 = qVar2.c();
                    if (iC3 > 10000) {
                        aVar = aVar2;
                        arrayList2 = arrayList3;
                        i10 = i13;
                    } else {
                        float[] fArr = new float[iC3];
                        for (int i14 = 0; i14 < iC3; i14++) {
                            fArr[i14] = Float.intBitsToFloat(qVar2.c());
                        }
                        int iC4 = qVar2.c();
                        if (iC4 > 32000) {
                            aVar = aVar2;
                            arrayList2 = arrayList3;
                            i10 = i13;
                        } else {
                            double dLog = Math.log(2.0d);
                            arrayList2 = arrayList3;
                            int iCeil = (int) Math.ceil(Math.log(((double) iC3) * 2.0d) / dLog);
                            i9.b bVar = new i9.b(qVar2.f13436a, i11, 0);
                            bVar.k(qVar2.f13437b * 8);
                            float[] fArr2 = new float[iC4 * 5];
                            int i15 = 5;
                            int[] iArr = new int[5];
                            int i16 = 0;
                            int i17 = 0;
                            while (true) {
                                if (i16 < iC4) {
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < i15) {
                                            int i19 = iArr[i18];
                                            int iG = bVar.g(iCeil);
                                            int i20 = ((-(iG & 1)) ^ (iG >> 1)) + i19;
                                            if (i20 < iC3 && i20 >= 0) {
                                                fArr2[i17] = fArr[i20];
                                                iArr[i18] = i20;
                                                i18++;
                                                i17++;
                                                i15 = 5;
                                            }
                                        } else {
                                            i16++;
                                            i15 = 5;
                                        }
                                    }
                                } else {
                                    bVar.k((bVar.e() + 7) & (-8));
                                    int i21 = 32;
                                    int iG2 = bVar.g(32);
                                    d.b[] bVarArr = new d.b[iG2];
                                    int i22 = 0;
                                    while (true) {
                                        if (i22 < iG2) {
                                            int iG3 = bVar.g(8);
                                            int iG4 = bVar.g(8);
                                            int iG5 = bVar.g(i21);
                                            if (iG5 <= 128000) {
                                                i10 = i13;
                                                int iCeil2 = (int) Math.ceil(Math.log(((double) iC4) * 2.0d) / dLog);
                                                float[] fArr3 = new float[iG5 * 3];
                                                float[] fArr4 = new float[iG5 * 2];
                                                int i23 = 0;
                                                int i24 = 0;
                                                while (true) {
                                                    if (i23 < iG5) {
                                                        int iG6 = bVar.g(iCeil2);
                                                        int i25 = iG6 >> 1;
                                                        i9.b bVar2 = bVar;
                                                        int i26 = iG6 & 1;
                                                        int i27 = iG2;
                                                        float[] fArr5 = fArr4;
                                                        int i28 = ((-i26) ^ i25) + i24;
                                                        if (i28 >= 0 && i28 < iC4) {
                                                            int i29 = i23 * 3;
                                                            int i30 = i28 * 5;
                                                            fArr3[i29] = fArr2[i30];
                                                            fArr3[i29 + 1] = fArr2[i30 + 1];
                                                            fArr3[i29 + 2] = fArr2[i30 + 2];
                                                            int i31 = i23 * 2;
                                                            fArr5[i31] = fArr2[i30 + 3];
                                                            fArr5[i31 + 1] = fArr2[i30 + 4];
                                                            i23++;
                                                            i24 = i28;
                                                            fArr4 = fArr5;
                                                            iG2 = i27;
                                                            bVar = bVar2;
                                                        }
                                                    } else {
                                                        bVarArr[i22] = new d.b(iG3, fArr3, fArr4, iG4);
                                                        i22++;
                                                        i13 = i10;
                                                        iG2 = iG2;
                                                        i21 = 32;
                                                    }
                                                }
                                            }
                                            aVar = null;
                                        } else {
                                            i10 = i13;
                                            aVar = new d.a(bVarArr);
                                        }
                                    }
                                }
                                i10 = i13;
                                aVar = null;
                            }
                        }
                    }
                    if (aVar != null) {
                        arrayList = arrayList2;
                        arrayList.add(aVar);
                    }
                } else {
                    arrayList = arrayList3;
                    i10 = i13;
                }
                qVar2.B(iC2);
                arrayList3 = arrayList;
                i12 = iC2;
                i13 = i10;
                aVar2 = null;
                i11 = 1;
            }
            return null;
        }
        return arrayList3;
    }
}
