package kotlin.random;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class XorWowRandom extends Random implements Serializable {

    @Deprecated
    private static final long serialVersionUID = 0;
    private int addend;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f13518v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f13519w;
    private int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f13520y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f13521z;

    public XorWowRandom(int i10, int i11) {
        this(i10, i11, 0, 0, ~i10, (i10 << 10) ^ (i11 >>> 4));
    }

    public XorWowRandom(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.x = i10;
        this.f13520y = i11;
        this.f13521z = i12;
        this.f13519w = i13;
        this.f13518v = i14;
        this.addend = i15;
        int i16 = i10 | i11 | i12 | i13 | i14;
        if (!(i16 != 0)) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
        }
        for (int i17 = 0; i17 < 64; i17++) {
            nextInt();
        }
    }

    @Override // kotlin.random.Random
    public int nextBits(int i10) {
        return ((-i10) >> 31) & (nextInt() >>> (32 - i10));
    }

    @Override // kotlin.random.Random
    public int nextInt() {
        int i10 = this.x;
        int i11 = i10 ^ (i10 >>> 2);
        this.x = this.f13520y;
        this.f13520y = this.f13521z;
        this.f13521z = this.f13519w;
        int i12 = this.f13518v;
        this.f13519w = i12;
        int i13 = ((i11 ^ (i11 << 1)) ^ i12) ^ (i12 << 4);
        this.f13518v = i13;
        int i14 = this.addend + 362437;
        this.addend = i14;
        return i13 + i14;
    }
}
