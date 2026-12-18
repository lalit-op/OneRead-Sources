package c9;

import y8.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5068b;

    public c(i iVar, long j10) {
        this.f5067a = iVar;
        ka.a.c(iVar.getPosition() >= j10);
        this.f5068b = j10;
    }

    @Override // y8.i
    public final void a(int i10, int i11, byte[] bArr) {
        this.f5067a.a(i10, i11, bArr);
    }

    @Override // y8.i
    public final boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f5067a.c(bArr, i10, i11, z10);
    }

    @Override // y8.i
    public final int d(int i10, int i11, byte[] bArr) {
        return this.f5067a.d(i10, i11, bArr);
    }

    @Override // y8.i
    public final boolean e(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f5067a.e(bArr, i10, i11, z10);
    }

    @Override // y8.i
    public final long f() {
        return this.f5067a.f() - this.f5068b;
    }

    @Override // y8.i
    public final void g(int i10) {
        this.f5067a.g(i10);
    }

    @Override // y8.i
    public final long getLength() {
        return this.f5067a.getLength() - this.f5068b;
    }

    @Override // y8.i
    public final long getPosition() {
        return this.f5067a.getPosition() - this.f5068b;
    }

    @Override // y8.i
    public final void i() {
        this.f5067a.i();
    }

    @Override // y8.i
    public final void j(int i10) {
        this.f5067a.j(i10);
    }

    @Override // y8.i
    public final boolean k(int i10, boolean z10) {
        return this.f5067a.k(i10, z10);
    }

    @Override // y8.i
    public final int n() {
        return this.f5067a.n();
    }

    @Override // y8.i, ja.f
    public final int read(byte[] bArr, int i10, int i11) {
        return this.f5067a.read(bArr, i10, i11);
    }

    @Override // y8.i
    public final void readFully(byte[] bArr, int i10, int i11) {
        this.f5067a.readFully(bArr, i10, i11);
    }
}
