package tg;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements zb.e<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f16342a;

    public b(d dVar) {
        this.f16342a = dVar;
    }

    @Override // zb.e
    public final void onSuccess(Boolean bool) {
        Log.e("ad_log", bool + "  x ");
        d.d = System.currentTimeMillis();
        this.f16342a.f16346b = false;
    }
}
