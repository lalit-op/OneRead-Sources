package ja;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class o implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.a f13093b;

    public o(Context context, String str) {
        p.a aVar = new p.a();
        aVar.f13110b = str;
        this.f13092a = context.getApplicationContext();
        this.f13093b = aVar;
    }

    @Override // ja.h.a
    public final h a() {
        return new n(this.f13092a, this.f13093b.a());
    }
}
