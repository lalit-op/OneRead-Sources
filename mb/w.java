package mb;

import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f14551a;

    public w(d dVar) {
        this.f14551a = dVar;
    }

    @Override // mb.b.a
    public final void a(boolean z10) {
        zaq zaqVar = this.f14551a.f14496n;
        zaqVar.sendMessage(zaqVar.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
