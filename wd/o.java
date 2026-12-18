package wd;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements zb.f<Boolean, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zb.g f18594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.common.b f18595b;

    public o(com.google.firebase.crashlytics.internal.common.b bVar, zb.x xVar) {
        this.f18595b = bVar;
        this.f18594a = xVar;
    }

    @Override // zb.f
    public final zb.g<Void> h(Boolean bool) {
        return this.f18595b.f8416e.b(new n(this, bool));
    }
}
