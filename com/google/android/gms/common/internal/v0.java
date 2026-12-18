package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f7357g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(b bVar, int i10) {
        super(bVar, i10, null);
        this.f7357g = bVar;
    }

    @Override // com.google.android.gms.common.internal.i0
    public final void e(lb.b bVar) {
        b bVar2 = this.f7357g;
        if (bVar2.enableLocalFallback() && b.zzo(bVar2)) {
            b.zzk(bVar2, 16);
        } else {
            bVar2.zzc.a(bVar);
            bVar2.onConnectionFailed(bVar);
        }
    }

    @Override // com.google.android.gms.common.internal.i0
    public final boolean f() {
        this.f7357g.zzc.a(lb.b.f13905e);
        return true;
    }
}
