package y8;

import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class c implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f18978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f18979c;
    public final long[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f18980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18981f;

    public c(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f18978b = iArr;
        this.f18979c = jArr;
        this.d = jArr2;
        this.f18980e = jArr3;
        int length = iArr.length;
        this.f18977a = length;
        if (length > 0) {
            this.f18981f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f18981f = 0L;
        }
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // y8.u
    public final u.a h(long j10) {
        long[] jArr = this.f18980e;
        int iF = z.f(jArr, j10, true);
        long j11 = jArr[iF];
        long[] jArr2 = this.f18979c;
        v vVar = new v(j11, jArr2[iF]);
        if (j11 >= j10 || iF == this.f18977a - 1) {
            return new u.a(vVar, vVar);
        }
        int i10 = iF + 1;
        return new u.a(vVar, new v(jArr[i10], jArr2[i10]));
    }

    @Override // y8.u
    public final long i() {
        return this.f18981f;
    }

    public final String toString() {
        String string = Arrays.toString(this.f18978b);
        String string2 = Arrays.toString(this.f18979c);
        String string3 = Arrays.toString(this.f18980e);
        String string4 = Arrays.toString(this.d);
        StringBuilder sb2 = new StringBuilder(a.j.f(string4, a.j.f(string3, a.j.f(string2, a.j.f(string, 71)))));
        sb2.append("ChunkIndex(length=");
        sb2.append(this.f18977a);
        sb2.append(", sizes=");
        sb2.append(string);
        sb2.append(", offsets=");
        sb2.append(string2);
        sb2.append(", timeUs=");
        sb2.append(string3);
        sb2.append(", durationsUs=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, string4, ")");
    }
}
