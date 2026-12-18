package la;

import android.view.Surface;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o.a f13889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f13891c;

    public /* synthetic */ l(o.a aVar, Surface surface, long j10) {
        this.f13889a = aVar;
        this.f13890b = surface;
        this.f13891c = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.a aVar = this.f13889a;
        aVar.getClass();
        int i10 = z.f13456a;
        aVar.f13899b.p(this.f13891c, this.f13890b);
    }
}
