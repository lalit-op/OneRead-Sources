package sg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements cd.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f16086a;

    public c(Context context, r6.b bVar) {
        this.f16086a = bVar;
    }

    public final void a(cd.e eVar) {
        String str = "ConsentManager FormError:" + eVar.f5104a;
        fd.b.C().getClass();
        fd.b.O(str);
        a aVar = this.f16086a;
        if (aVar != null) {
            aVar.c();
        }
    }
}
