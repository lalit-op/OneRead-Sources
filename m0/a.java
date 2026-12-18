package m0;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends f8.a implements e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f14253g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14254c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f14255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a.d f14256f;

    public a() {
        new LinkedHashMap();
        this.f14255e = new Handler(Looper.getMainLooper());
        this.f14256f = new a.d(this, 10);
    }

    @Override // m0.e
    public final Handler C() {
        return this.f14255e;
    }

    @Override // m0.e
    public final boolean D() {
        return this.f14254c;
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
        this.d = j10;
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e.a.d(this, this);
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onDestroy() {
        super.onDestroy();
        e.a.e(this, this);
        fd.b.f11340n = false;
    }

    @Override // f8.a, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onResume() {
        super.onResume();
        e.a.f(this, this);
    }

    @Override // m0.e
    public final Runnable p() {
        return this.f14256f;
    }

    @Override // m0.e
    public final void t(boolean z10) {
        this.f14254c = z10;
    }

    @Override // m0.e
    public final boolean u() {
        return this.f11107b;
    }

    @Override // m0.e
    public final long y() {
        return this.d;
    }

    @Override // m0.d
    public final void z() {
        e.a.c(this);
    }
}
