package m0;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import h.j;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends BaseSdPermissionActivity2 implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f14257l = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f14259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f14260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f14261k;

    public b() {
        new LinkedHashMap();
        this.f14260j = new Handler(Looper.getMainLooper());
        this.f14261k = new j(this, 9);
    }

    @Override // m0.e
    public final Handler C() {
        return this.f14260j;
    }

    @Override // m0.e
    public final boolean D() {
        return this.f14258h;
    }

    @Override // m0.d
    public final void H() {
        if (u()) {
            G();
        } else {
            t(true);
        }
    }

    @Override // m0.e
    public final void k(long j10) {
        this.f14259i = j10;
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e.a.d(this, this);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e.a.e(this, this);
        fd.b.f11340n = false;
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    public void onResume() {
        super.onResume();
        e.a.f(this, this);
    }

    @Override // m0.e
    public final Runnable p() {
        return this.f14261k;
    }

    @Override // m0.e
    public final void t(boolean z10) {
        this.f14258h = z10;
    }

    @Override // m0.e
    public final boolean u() {
        return this.f11107b;
    }

    @Override // m0.e
    public final long y() {
        return this.f14259i;
    }

    @Override // m0.d
    public final void z() {
        e.a.c(this);
    }
}
