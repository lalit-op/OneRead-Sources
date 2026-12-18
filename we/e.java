package we;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f18648m;

    public e(ve.e eVar, fd.e eVar2, Uri uri) {
        super(eVar, eVar2);
        this.f18648m = uri;
        n("X-Goog-Upload-Protocol", "resumable");
        n("X-Goog-Upload-Command", "query");
    }

    @Override // we.a
    public final void c() {
    }

    @Override // we.a
    public final Uri j() {
        return this.f18648m;
    }
}
