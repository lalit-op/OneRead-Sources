package we;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f18644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final byte[] f18645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f18646o;

    public c(ve.e eVar, fd.e eVar2, Uri uri, byte[] bArr, long j10, int i10, boolean z10) {
        super(eVar, eVar2);
        if (bArr == null && i10 != -1) {
            this.f18636a = new IllegalArgumentException("contentType is null or empty");
        }
        if (j10 < 0) {
            this.f18636a = new IllegalArgumentException("offset cannot be negative");
        }
        this.f18646o = i10;
        this.f18644m = uri;
        this.f18645n = i10 <= 0 ? null : bArr;
        n("X-Goog-Upload-Protocol", "resumable");
        n("X-Goog-Upload-Command", (!z10 || i10 <= 0) ? z10 ? "finalize" : "upload" : "upload, finalize");
        n("X-Goog-Upload-Offset", Long.toString(j10));
    }

    @Override // we.a
    public final void c() {
    }

    @Override // we.a
    public final byte[] e() {
        return this.f18645n;
    }

    @Override // we.a
    public final int f() {
        int i10 = this.f18646o;
        if (i10 > 0) {
            return i10;
        }
        return 0;
    }

    @Override // we.a
    public final Uri j() {
        return this.f18644m;
    }
}
