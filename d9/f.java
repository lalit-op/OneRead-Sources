package d9;

import y8.i;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f10320a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10322c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public final long b(i iVar, boolean z10, boolean z11, int i10) {
        long j10;
        int i11 = this.f10321b;
        byte[] bArr = this.f10320a;
        if (i11 == 0) {
            if (!iVar.c(bArr, 0, 1, z10)) {
                return -1L;
            }
            int i12 = bArr[0] & 255;
            int i13 = 0;
            do {
                if (i13 >= 8) {
                    i13 = -1;
                    break;
                }
                j10 = d[i13] & ((long) i12);
                i13++;
            } while (j10 == 0);
            this.f10322c = i13;
            if (i13 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f10321b = 1;
        }
        int i14 = this.f10322c;
        if (i14 > i10) {
            this.f10321b = 0;
            return -2L;
        }
        if (i14 != 1) {
            iVar.readFully(bArr, 1, i14 - 1);
        }
        this.f10321b = 0;
        return a(bArr, this.f10322c, z11);
    }
}
