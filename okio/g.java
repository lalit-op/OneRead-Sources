package okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f15107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15109c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f15111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f15112g;

    public g() {
        this.f15107a = new byte[8192];
        this.f15110e = true;
        this.d = false;
    }

    public g(byte[] bArr, int i10, int i11) {
        this.f15107a = bArr;
        this.f15108b = i10;
        this.f15109c = i11;
        this.d = true;
        this.f15110e = false;
    }

    @Nullable
    public final g a() {
        g gVar = this.f15111f;
        g gVar2 = gVar != this ? gVar : null;
        g gVar3 = this.f15112g;
        gVar3.f15111f = gVar;
        this.f15111f.f15112g = gVar3;
        this.f15111f = null;
        this.f15112g = null;
        return gVar2;
    }

    public final void b(g gVar) {
        gVar.f15112g = this;
        gVar.f15111f = this.f15111f;
        this.f15111f.f15112g = gVar;
        this.f15111f = gVar;
    }

    public final g c() {
        this.d = true;
        return new g(this.f15107a, this.f15108b, this.f15109c);
    }

    public final void d(g gVar, int i10) {
        if (!gVar.f15110e) {
            throw new IllegalArgumentException();
        }
        int i11 = gVar.f15109c;
        int i12 = i11 + i10;
        byte[] bArr = gVar.f15107a;
        if (i12 > 8192) {
            if (gVar.d) {
                throw new IllegalArgumentException();
            }
            int i13 = gVar.f15108b;
            if ((i11 + i10) - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(bArr, i13, bArr, 0, i11 - i13);
            gVar.f15109c -= gVar.f15108b;
            gVar.f15108b = 0;
        }
        System.arraycopy(this.f15107a, this.f15108b, bArr, gVar.f15109c, i10);
        gVar.f15109c += i10;
        this.f15108b += i10;
    }
}
