package com.google.android.exoplayer2;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements h {
    public static final j0 G = new j0(new a());
    public static final n4.m H = new n4.m(4);
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6175c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k9.a f6181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f6182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f6183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6184m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<byte[]> f6185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.b f6186o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f6187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f6188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f6189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f6190s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f6191u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f6192v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6193w;
    public final la.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f6194y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f6195z;

    public static final class a {
        public int A;
        public int B;
        public int C;
        public int D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f6197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f6198c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6199e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6200f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6201g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f6202h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public k9.a f6203i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f6204j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f6205k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f6206l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<byte[]> f6207m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public com.google.android.exoplayer2.drm.b f6208n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f6209o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f6210p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f6211q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f6212r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f6213s;
        public float t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public byte[] f6214u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f6215v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public la.b f6216w;
        public int x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f6217y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f6218z;

        public a() {
            this.f6200f = -1;
            this.f6201g = -1;
            this.f6206l = -1;
            this.f6209o = Long.MAX_VALUE;
            this.f6210p = -1;
            this.f6211q = -1;
            this.f6212r = -1.0f;
            this.t = 1.0f;
            this.f6215v = -1;
            this.x = -1;
            this.f6217y = -1;
            this.f6218z = -1;
            this.C = -1;
            this.D = 0;
        }

        public a(j0 j0Var) {
            this.f6196a = j0Var.f6173a;
            this.f6197b = j0Var.f6174b;
            this.f6198c = j0Var.f6175c;
            this.d = j0Var.d;
            this.f6199e = j0Var.f6176e;
            this.f6200f = j0Var.f6177f;
            this.f6201g = j0Var.f6178g;
            this.f6202h = j0Var.f6180i;
            this.f6203i = j0Var.f6181j;
            this.f6204j = j0Var.f6182k;
            this.f6205k = j0Var.f6183l;
            this.f6206l = j0Var.f6184m;
            this.f6207m = j0Var.f6185n;
            this.f6208n = j0Var.f6186o;
            this.f6209o = j0Var.f6187p;
            this.f6210p = j0Var.f6188q;
            this.f6211q = j0Var.f6189r;
            this.f6212r = j0Var.f6190s;
            this.f6213s = j0Var.t;
            this.t = j0Var.f6191u;
            this.f6214u = j0Var.f6192v;
            this.f6215v = j0Var.f6193w;
            this.f6216w = j0Var.x;
            this.x = j0Var.f6194y;
            this.f6217y = j0Var.f6195z;
            this.f6218z = j0Var.A;
            this.A = j0Var.B;
            this.B = j0Var.C;
            this.C = j0Var.D;
            this.D = j0Var.E;
        }

        public final j0 a() {
            return new j0(this);
        }

        public final void b(int i10) {
            this.f6196a = Integer.toString(i10);
        }
    }

    public j0(a aVar) {
        this.f6173a = aVar.f6196a;
        this.f6174b = aVar.f6197b;
        this.f6175c = ka.z.B(aVar.f6198c);
        this.d = aVar.d;
        this.f6176e = aVar.f6199e;
        int i10 = aVar.f6200f;
        this.f6177f = i10;
        int i11 = aVar.f6201g;
        this.f6178g = i11;
        this.f6179h = i11 != -1 ? i11 : i10;
        this.f6180i = aVar.f6202h;
        this.f6181j = aVar.f6203i;
        this.f6182k = aVar.f6204j;
        this.f6183l = aVar.f6205k;
        this.f6184m = aVar.f6206l;
        List<byte[]> list = aVar.f6207m;
        this.f6185n = list == null ? Collections.emptyList() : list;
        com.google.android.exoplayer2.drm.b bVar = aVar.f6208n;
        this.f6186o = bVar;
        this.f6187p = aVar.f6209o;
        this.f6188q = aVar.f6210p;
        this.f6189r = aVar.f6211q;
        this.f6190s = aVar.f6212r;
        int i12 = aVar.f6213s;
        this.t = i12 == -1 ? 0 : i12;
        float f10 = aVar.t;
        this.f6191u = f10 == -1.0f ? 1.0f : f10;
        this.f6192v = aVar.f6214u;
        this.f6193w = aVar.f6215v;
        this.x = aVar.f6216w;
        this.f6194y = aVar.x;
        this.f6195z = aVar.f6217y;
        this.A = aVar.f6218z;
        int i13 = aVar.A;
        this.B = i13 == -1 ? 0 : i13;
        int i14 = aVar.B;
        this.C = i14 != -1 ? i14 : 0;
        this.D = aVar.C;
        int i15 = aVar.D;
        if (i15 == 0 && bVar != null) {
            i15 = 1;
        }
        this.E = i15;
    }

    public static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    public static String d(int i10) {
        String strC = c(12);
        String string = Integer.toString(i10, 36);
        return a.i.f(a.j.f(string, a.j.f(strC, 1)), strC, "_", string);
    }

    public final a a() {
        return new a(this);
    }

    public final boolean b(j0 j0Var) {
        List<byte[]> list = this.f6185n;
        if (list.size() != j0Var.f6185n.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), j0Var.f6185n.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final j0 e(j0 j0Var) {
        String str;
        String str2;
        float f10;
        int i10;
        float f11;
        boolean z10;
        if (this == j0Var) {
            return this;
        }
        int iH = ka.n.h(this.f6183l);
        String str3 = j0Var.f6173a;
        String str4 = j0Var.f6174b;
        if (str4 == null) {
            str4 = this.f6174b;
        }
        if ((iH != 3 && iH != 1) || (str = j0Var.f6175c) == null) {
            str = this.f6175c;
        }
        int i11 = this.f6177f;
        if (i11 == -1) {
            i11 = j0Var.f6177f;
        }
        int i12 = this.f6178g;
        if (i12 == -1) {
            i12 = j0Var.f6178g;
        }
        String str5 = this.f6180i;
        if (str5 == null) {
            String strP = ka.z.p(iH, j0Var.f6180i);
            if (ka.z.G(strP).length == 1) {
                str5 = strP;
            }
        }
        int i13 = 0;
        k9.a aVar = j0Var.f6181j;
        k9.a aVar2 = this.f6181j;
        if (aVar2 != null) {
            if (aVar != null) {
                k9.a.b[] bVarArr = aVar.f13366a;
                if (bVarArr.length != 0) {
                    int i14 = ka.z.f13456a;
                    k9.a.b[] bVarArr2 = aVar2.f13366a;
                    Object[] objArrCopyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, objArrCopyOf, bVarArr2.length, bVarArr.length);
                    aVar2 = new k9.a((k9.a.b[]) objArrCopyOf);
                }
            }
            aVar = aVar2;
        }
        float f12 = this.f6190s;
        if (f12 == -1.0f && iH == 2) {
            f12 = j0Var.f6190s;
        }
        int i15 = this.d | j0Var.d;
        int i16 = this.f6176e | j0Var.f6176e;
        ArrayList arrayList = new ArrayList();
        com.google.android.exoplayer2.drm.b bVar = j0Var.f6186o;
        if (bVar != null) {
            com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr = bVar.f6055a;
            int length = c0058bArr.length;
            while (i13 < length) {
                int i17 = length;
                com.google.android.exoplayer2.drm.b.C0058b c0058b = c0058bArr[i13];
                com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr2 = c0058bArr;
                if (c0058b.f6061e != null) {
                    arrayList.add(c0058b);
                }
                i13++;
                length = i17;
                c0058bArr = c0058bArr2;
            }
            str2 = bVar.f6057c;
        } else {
            str2 = null;
        }
        com.google.android.exoplayer2.drm.b bVar2 = this.f6186o;
        if (bVar2 != null) {
            if (str2 == null) {
                str2 = bVar2.f6057c;
            }
            int size = arrayList.size();
            com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr3 = bVar2.f6055a;
            int length2 = c0058bArr3.length;
            String str6 = str2;
            int i18 = 0;
            while (i18 < length2) {
                int i19 = length2;
                com.google.android.exoplayer2.drm.b.C0058b c0058b2 = c0058bArr3[i18];
                com.google.android.exoplayer2.drm.b.C0058b[] c0058bArr4 = c0058bArr3;
                if (c0058b2.f6061e != null) {
                    int i20 = 0;
                    while (true) {
                        if (i20 >= size) {
                            i10 = size;
                            f11 = f12;
                            z10 = false;
                            break;
                        }
                        i10 = size;
                        f11 = f12;
                        if (((com.google.android.exoplayer2.drm.b.C0058b) arrayList.get(i20)).f6059b.equals(c0058b2.f6059b)) {
                            z10 = true;
                            break;
                        }
                        i20++;
                        f12 = f11;
                        size = i10;
                    }
                    if (!z10) {
                        arrayList.add(c0058b2);
                    }
                } else {
                    i10 = size;
                    f11 = f12;
                }
                i18++;
                length2 = i19;
                c0058bArr3 = c0058bArr4;
                f12 = f11;
                size = i10;
            }
            f10 = f12;
            str2 = str6;
        } else {
            f10 = f12;
        }
        com.google.android.exoplayer2.drm.b bVar3 = arrayList.isEmpty() ? null : new com.google.android.exoplayer2.drm.b(str2, false, (com.google.android.exoplayer2.drm.b.C0058b[]) arrayList.toArray(new com.google.android.exoplayer2.drm.b.C0058b[0]));
        a aVar3 = new a(this);
        aVar3.f6196a = str3;
        aVar3.f6197b = str4;
        aVar3.f6198c = str;
        aVar3.d = i15;
        aVar3.f6199e = i16;
        aVar3.f6200f = i11;
        aVar3.f6201g = i12;
        aVar3.f6202h = str5;
        aVar3.f6203i = aVar;
        aVar3.f6208n = bVar3;
        aVar3.f6212r = f10;
        return new j0(aVar3);
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        int i11 = this.F;
        return (i11 == 0 || (i10 = j0Var.F) == 0 || i11 == i10) && this.d == j0Var.d && this.f6176e == j0Var.f6176e && this.f6177f == j0Var.f6177f && this.f6178g == j0Var.f6178g && this.f6184m == j0Var.f6184m && this.f6187p == j0Var.f6187p && this.f6188q == j0Var.f6188q && this.f6189r == j0Var.f6189r && this.t == j0Var.t && this.f6193w == j0Var.f6193w && this.f6194y == j0Var.f6194y && this.f6195z == j0Var.f6195z && this.A == j0Var.A && this.B == j0Var.B && this.C == j0Var.C && this.D == j0Var.D && this.E == j0Var.E && Float.compare(this.f6190s, j0Var.f6190s) == 0 && Float.compare(this.f6191u, j0Var.f6191u) == 0 && ka.z.a(this.f6173a, j0Var.f6173a) && ka.z.a(this.f6174b, j0Var.f6174b) && ka.z.a(this.f6180i, j0Var.f6180i) && ka.z.a(this.f6182k, j0Var.f6182k) && ka.z.a(this.f6183l, j0Var.f6183l) && ka.z.a(this.f6175c, j0Var.f6175c) && Arrays.equals(this.f6192v, j0Var.f6192v) && ka.z.a(this.f6181j, j0Var.f6181j) && ka.z.a(this.x, j0Var.x) && ka.z.a(this.f6186o, j0Var.f6186o) && b(j0Var);
    }

    public final int hashCode() {
        if (this.F == 0) {
            String str = this.f6173a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f6174b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f6175c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.f6176e) * 31) + this.f6177f) * 31) + this.f6178g) * 31;
            String str4 = this.f6180i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            k9.a aVar = this.f6181j;
            int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
            String str5 = this.f6182k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f6183l;
            this.F = ((((((((((((((((Float.floatToIntBits(this.f6191u) + ((((Float.floatToIntBits(this.f6190s) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f6184m) * 31) + ((int) this.f6187p)) * 31) + this.f6188q) * 31) + this.f6189r) * 31)) * 31) + this.t) * 31)) * 31) + this.f6193w) * 31) + this.f6194y) * 31) + this.f6195z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E;
        }
        return this.F;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i10 = 0;
        bundle.putString(c(0), this.f6173a);
        bundle.putString(c(1), this.f6174b);
        bundle.putString(c(2), this.f6175c);
        bundle.putInt(c(3), this.d);
        bundle.putInt(c(4), this.f6176e);
        bundle.putInt(c(5), this.f6177f);
        bundle.putInt(c(6), this.f6178g);
        bundle.putString(c(7), this.f6180i);
        bundle.putParcelable(c(8), this.f6181j);
        bundle.putString(c(9), this.f6182k);
        bundle.putString(c(10), this.f6183l);
        bundle.putInt(c(11), this.f6184m);
        while (true) {
            List<byte[]> list = this.f6185n;
            if (i10 >= list.size()) {
                bundle.putParcelable(c(13), this.f6186o);
                bundle.putLong(c(14), this.f6187p);
                bundle.putInt(c(15), this.f6188q);
                bundle.putInt(c(16), this.f6189r);
                bundle.putFloat(c(17), this.f6190s);
                bundle.putInt(c(18), this.t);
                bundle.putFloat(c(19), this.f6191u);
                bundle.putByteArray(c(20), this.f6192v);
                bundle.putInt(c(21), this.f6193w);
                bundle.putBundle(c(22), ka.b.e(this.x));
                bundle.putInt(c(23), this.f6194y);
                bundle.putInt(c(24), this.f6195z);
                bundle.putInt(c(25), this.A);
                bundle.putInt(c(26), this.B);
                bundle.putInt(c(27), this.C);
                bundle.putInt(c(28), this.D);
                bundle.putInt(c(29), this.E);
                return bundle;
            }
            bundle.putByteArray(d(i10), list.get(i10));
            i10++;
        }
    }

    public final String toString() {
        String str = this.f6173a;
        int iF = a.j.f(str, 104);
        String str2 = this.f6174b;
        int iF2 = a.j.f(str2, iF);
        String str3 = this.f6182k;
        int iF3 = a.j.f(str3, iF2);
        String str4 = this.f6183l;
        int iF4 = a.j.f(str4, iF3);
        String str5 = this.f6180i;
        int iF5 = a.j.f(str5, iF4);
        String str6 = this.f6175c;
        StringBuilder sbF = a.a.f(a.j.f(str6, iF5), "Format(", str, ", ", str2);
        sbF.append(", ");
        sbF.append(str3);
        sbF.append(", ");
        sbF.append(str4);
        sbF.append(", ");
        sbF.append(str5);
        sbF.append(", ");
        sbF.append(this.f6179h);
        sbF.append(", ");
        sbF.append(str6);
        sbF.append(", [");
        sbF.append(this.f6188q);
        sbF.append(", ");
        sbF.append(this.f6189r);
        sbF.append(", ");
        sbF.append(this.f6190s);
        sbF.append("], [");
        sbF.append(this.f6194y);
        sbF.append(", ");
        return a.j.j(sbF, this.f6195z, "])");
    }
}
