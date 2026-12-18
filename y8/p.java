package y8;

import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import java.util.Collections;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19004c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f19010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f19011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k9.a f19012l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f19013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f19014b;

        public a(long[] jArr, long[] jArr2) {
            this.f19013a = jArr;
            this.f19014b = jArr2;
        }
    }

    public p(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, k9.a aVar2) {
        this.f19002a = i10;
        this.f19003b = i11;
        this.f19004c = i12;
        this.d = i13;
        this.f19005e = i14;
        this.f19006f = d(i14);
        this.f19007g = i15;
        this.f19008h = i16;
        this.f19009i = a(i16);
        this.f19010j = j10;
        this.f19011k = aVar;
        this.f19012l = aVar2;
    }

    public p(byte[] bArr, int i10) {
        i9.b bVar = new i9.b(bArr, 1, 0);
        bVar.k(i10 * 8);
        this.f19002a = bVar.g(16);
        this.f19003b = bVar.g(16);
        this.f19004c = bVar.g(24);
        this.d = bVar.g(24);
        int iG = bVar.g(20);
        this.f19005e = iG;
        this.f19006f = d(iG);
        this.f19007g = bVar.g(3) + 1;
        int iG2 = bVar.g(5) + 1;
        this.f19008h = iG2;
        this.f19009i = a(iG2);
        int iG3 = bVar.g(4);
        int iG4 = bVar.g(32);
        int i11 = z.f13456a;
        this.f19010j = ((((long) iG3) & 4294967295L) << 32) | (((long) iG4) & 4294967295L);
        this.f19011k = null;
        this.f19012l = null;
    }

    public static int a(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int d(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j10 = this.f19010j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f19005e);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    public final j0 c(byte[] bArr, k9.a aVar) {
        bArr[4] = -128;
        int i10 = this.d;
        if (i10 <= 0) {
            i10 = -1;
        }
        k9.a aVar2 = this.f19012l;
        if (aVar2 != null) {
            if (aVar == null) {
                aVar = aVar2;
            } else {
                k9.a.b[] bVarArr = aVar.f13366a;
                if (bVarArr.length == 0) {
                    aVar = aVar2;
                } else {
                    int i11 = z.f13456a;
                    k9.a.b[] bVarArr2 = aVar2.f13366a;
                    Object[] objArrCopyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, objArrCopyOf, bVarArr2.length, bVarArr.length);
                    aVar = new k9.a((k9.a.b[]) objArrCopyOf);
                }
            }
        }
        j0.a aVar3 = new j0.a();
        aVar3.f6205k = "audio/flac";
        aVar3.f6206l = i10;
        aVar3.x = this.f19007g;
        aVar3.f6217y = this.f19005e;
        aVar3.f6207m = Collections.singletonList(bArr);
        aVar3.f6203i = aVar;
        return new j0(aVar3);
    }
}
