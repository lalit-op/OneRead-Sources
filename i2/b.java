package i2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12267a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[] f12268b = new short[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f12269c = new int[10];

    public static int c(l lVar, short s10) {
        try {
            int iB = lVar.f12280c.b(s10, false);
            if (iB != Integer.MIN_VALUE) {
                return iB;
            }
            int i10 = lVar.f12279b;
            if (i10 >= 0) {
                return c(m.f12281b.a(i10), s10);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        b bVar = new b();
        bVar.f12267a = this.f12267a;
        int i10 = this.f12267a;
        short[] sArr = new short[i10];
        System.arraycopy(this.f12268b, 0, sArr, 0, i10);
        bVar.f12268b = sArr;
        int i11 = this.f12267a;
        int[] iArr = new int[i11];
        System.arraycopy(this.f12269c, 0, iArr, 0, i11);
        bVar.f12269c = iArr;
        return bVar;
    }

    public final int b(short s10, boolean z10) {
        int iD;
        int iD2;
        l lVarA;
        int iD3 = d(s10);
        if (iD3 >= 0) {
            return this.f12269c[iD3];
        }
        if (!z10) {
            return Integer.MIN_VALUE;
        }
        int iC = (s10 >= 4095 || (iD2 = d(0)) < 0 || (lVarA = m.f12281b.a(this.f12269c[iD2])) == null) ? Integer.MIN_VALUE : c(lVarA, s10);
        return (iC == Integer.MIN_VALUE && (iD = d(4096)) >= 0) ? c(m.f12281b.a(this.f12269c[iD]), s10) : iC;
    }

    public final int d(int i10) {
        for (int i11 = 0; i11 < this.f12267a; i11++) {
            if (this.f12268b[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public final void e(short s10, int i10) {
        int i11 = this.f12267a;
        short[] sArr = this.f12268b;
        if (i11 >= sArr.length) {
            int i12 = i11 + 5;
            short[] sArr2 = new short[i12];
            System.arraycopy(sArr, 0, sArr2, 0, i11);
            this.f12268b = sArr2;
            int[] iArr = new int[i12];
            System.arraycopy(this.f12269c, 0, iArr, 0, this.f12267a);
            this.f12269c = iArr;
        }
        int iD = d(s10);
        if (iD >= 0) {
            this.f12269c[iD] = i10;
            return;
        }
        short[] sArr3 = this.f12268b;
        int i13 = this.f12267a;
        sArr3[i13] = s10;
        this.f12269c[i13] = i10;
        this.f12267a = i13 + 1;
    }
}
