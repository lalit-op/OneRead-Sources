package wb;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class e5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17955c;
    public final /* synthetic */ Bundle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f17956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f17957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f17958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f17959h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m5 f17960i;

    public e5(m5 m5Var, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12) {
        this.f17960i = m5Var;
        this.f17953a = str;
        this.f17954b = str2;
        this.f17955c = j10;
        this.d = bundle;
        this.f17956e = z10;
        this.f17957f = z11;
        this.f17958g = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17960i.l(this.f17953a, this.f17954b, this.f17955c, this.d, this.f17956e, this.f17957f, this.f17958g, this.f17959h);
    }
}
