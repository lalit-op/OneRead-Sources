package y8;

import com.google.android.exoplayer2.j0;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18998a = new byte[4096];

    @Override // y8.w
    public final int a(ja.f fVar, int i10, boolean z10) {
        return f(fVar, i10, z10);
    }

    @Override // y8.w
    public final void b(int i10, ka.q qVar) {
        qVar.C(i10);
    }

    @Override // y8.w
    public final void c(long j10, int i10, int i11, int i12, w.a aVar) {
    }

    @Override // y8.w
    public final void d(j0 j0Var) {
    }

    @Override // y8.w
    public final void e(ka.q qVar, int i10) {
        qVar.C(i10);
    }

    public final int f(ja.f fVar, int i10, boolean z10) throws EOFException {
        byte[] bArr = this.f18998a;
        int i11 = fVar.read(bArr, 0, Math.min(bArr.length, i10));
        if (i11 != -1) {
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }
}
