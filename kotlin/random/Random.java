package kotlin.random;

import a.a;
import a.i;
import hh.b;
import java.io.Serializable;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.f;
import ph.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Random {
    public static final Default Default = new Default(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f13517a = b.f12245a.b();

    public static final class Default extends Random implements Serializable {

        public static final class Serialized implements Serializable {
            public static final Serialized INSTANCE = new Serialized();
            private static final long serialVersionUID = 0;

            private Serialized() {
            }

            private final Object readResolve() {
                return Random.Default;
            }
        }

        private Default() {
        }

        public /* synthetic */ Default(d dVar) {
            this();
        }

        private final Object writeReplace() {
            return Serialized.INSTANCE;
        }

        @Override // kotlin.random.Random
        public int nextBits(int i10) {
            return Random.f13517a.nextBits(i10);
        }

        @Override // kotlin.random.Random
        public boolean nextBoolean() {
            return Random.f13517a.nextBoolean();
        }

        @Override // kotlin.random.Random
        public byte[] nextBytes(int i10) {
            return Random.f13517a.nextBytes(i10);
        }

        @Override // kotlin.random.Random
        public byte[] nextBytes(byte[] array) {
            f.f(array, "array");
            return Random.f13517a.nextBytes(array);
        }

        @Override // kotlin.random.Random
        public byte[] nextBytes(byte[] array, int i10, int i11) {
            f.f(array, "array");
            return Random.f13517a.nextBytes(array, i10, i11);
        }

        @Override // kotlin.random.Random
        public double nextDouble() {
            return Random.f13517a.nextDouble();
        }

        @Override // kotlin.random.Random
        public double nextDouble(double d) {
            return Random.f13517a.nextDouble(d);
        }

        @Override // kotlin.random.Random
        public double nextDouble(double d, double d10) {
            return Random.f13517a.nextDouble(d, d10);
        }

        @Override // kotlin.random.Random
        public float nextFloat() {
            return Random.f13517a.nextFloat();
        }

        @Override // kotlin.random.Random
        public int nextInt() {
            return Random.f13517a.nextInt();
        }

        @Override // kotlin.random.Random
        public int nextInt(int i10) {
            return Random.f13517a.nextInt(i10);
        }

        @Override // kotlin.random.Random
        public int nextInt(int i10, int i11) {
            return Random.f13517a.nextInt(i10, i11);
        }

        @Override // kotlin.random.Random
        public long nextLong() {
            return Random.f13517a.nextLong();
        }

        @Override // kotlin.random.Random
        public long nextLong(long j10) {
            return Random.f13517a.nextLong(j10);
        }

        @Override // kotlin.random.Random
        public long nextLong(long j10, long j11) {
            return Random.f13517a.nextLong(j10, j11);
        }
    }

    public static /* synthetic */ byte[] nextBytes$default(Random random, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return random.nextBytes(bArr, i10, i11);
    }

    public abstract int nextBits(int i10);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    public byte[] nextBytes(int i10) {
        return nextBytes(new byte[i10]);
    }

    public byte[] nextBytes(byte[] array) {
        f.f(array, "array");
        return nextBytes(array, 0, array.length);
    }

    public byte[] nextBytes(byte[] array, int i10, int i11) {
        f.f(array, "array");
        if (!(new c(0, array.length).a(i10) && new c(0, array.length).a(i11))) {
            StringBuilder sbJ = a.j("fromIndex (", i10, ") or toIndex (", i11, ") are out of range: 0..");
            sbJ.append(array.length);
            sbJ.append('.');
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
        if (!(i10 <= i11)) {
            throw new IllegalArgumentException(i.h("fromIndex (", i10, ") must be not greater than toIndex (", i11, ").").toString());
        }
        int i12 = (i11 - i10) / 4;
        for (int i13 = 0; i13 < i12; i13++) {
            int iNextInt = nextInt();
            array[i10] = (byte) iNextInt;
            array[i10 + 1] = (byte) (iNextInt >>> 8);
            array[i10 + 2] = (byte) (iNextInt >>> 16);
            array[i10 + 3] = (byte) (iNextInt >>> 24);
            i10 += 4;
        }
        int i14 = i11 - i10;
        int iNextBits = nextBits(i14 * 8);
        for (int i15 = 0; i15 < i14; i15++) {
            array[i10 + i15] = (byte) (iNextBits >>> (i15 * 8));
        }
        return array;
    }

    public double nextDouble() {
        return ((((long) nextBits(26)) << 27) + ((long) nextBits(27))) / 9.007199254740992E15d;
    }

    public double nextDouble(double d) {
        return nextDouble(0.0d, d);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public double nextDouble(double d, double d10) {
        double dNextDouble;
        boolean z10 = false;
        if (!(d10 > d)) {
            throw new IllegalArgumentException(rb.a.h(Double.valueOf(d), Double.valueOf(d10)).toString());
        }
        double d11 = d10 - d;
        if (Double.isInfinite(d11)) {
            if ((Double.isInfinite(d) || Double.isNaN(d)) ? false : true) {
                if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
                    z10 = true;
                }
                if (z10) {
                    double d12 = 2;
                    double dNextDouble2 = ((d10 / d12) - (d / d12)) * nextDouble();
                    dNextDouble = d + dNextDouble2 + dNextDouble2;
                } else {
                    dNextDouble = d + (nextDouble() * d11);
                }
            } else {
                dNextDouble = d + (nextDouble() * d11);
            }
        } else {
            dNextDouble = d + (nextDouble() * d11);
        }
        return dNextDouble >= d10 ? Math.nextAfter(d10, Double.NEGATIVE_INFINITY) : dNextDouble;
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public int nextInt() {
        return nextBits(32);
    }

    public int nextInt(int i10) {
        return nextInt(0, i10);
    }

    public int nextInt(int i10, int i11) {
        int iNextInt;
        int i12;
        int iNextBits;
        int iNextInt2;
        if (!(i11 > i10)) {
            throw new IllegalArgumentException(rb.a.h(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
        }
        int i13 = i11 - i10;
        if (i13 <= 0 && i13 != Integer.MIN_VALUE) {
            do {
                iNextInt2 = nextInt();
            } while (!(i10 <= iNextInt2 && iNextInt2 < i11));
            return iNextInt2;
        }
        if (((-i13) & i13) == i13) {
            iNextBits = nextBits(31 - Integer.numberOfLeadingZeros(i13));
        } else {
            do {
                iNextInt = nextInt() >>> 1;
                i12 = iNextInt % i13;
            } while ((i13 - 1) + (iNextInt - i12) < 0);
            iNextBits = i12;
        }
        return i10 + iNextBits;
    }

    public long nextLong() {
        return (((long) nextInt()) << 32) + ((long) nextInt());
    }

    public long nextLong(long j10) {
        return nextLong(0L, j10);
    }

    public long nextLong(long j10, long j11) {
        long jNextLong;
        long jNextLong2;
        long j12;
        long jNextBits;
        int iNextInt;
        if (!(j11 > j10)) {
            throw new IllegalArgumentException(rb.a.h(Long.valueOf(j10), Long.valueOf(j11)).toString());
        }
        long j13 = j11 - j10;
        if (j13 <= 0) {
            do {
                jNextLong = nextLong();
            } while (!(j10 <= jNextLong && jNextLong < j11));
            return jNextLong;
        }
        if (((-j13) & j13) == j13) {
            int i10 = (int) j13;
            int i11 = (int) (j13 >>> 32);
            if (i10 != 0) {
                iNextInt = nextBits(31 - Integer.numberOfLeadingZeros(i10));
            } else if (i11 == 1) {
                iNextInt = nextInt();
            } else {
                jNextBits = (((long) nextBits(31 - Integer.numberOfLeadingZeros(i11))) << 32) + (((long) nextInt()) & 4294967295L);
            }
            jNextBits = ((long) iNextInt) & 4294967295L;
        } else {
            do {
                jNextLong2 = nextLong() >>> 1;
                j12 = jNextLong2 % j13;
            } while ((j13 - 1) + (jNextLong2 - j12) < 0);
            jNextBits = j12;
        }
        return j10 + jNextBits;
    }
}
