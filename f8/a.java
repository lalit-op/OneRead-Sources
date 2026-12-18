package f8;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import b0.g;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends g implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.internal.b f11106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11107b;

    public a() {
        a1 a1Var = new a1(null);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        this.f11106a = new kotlinx.coroutines.internal.b(a1Var.plus(i.f13595a));
    }

    public static void L(a aVar, int i10) {
        if (Build.VERSION.SDK_INT < 23) {
            aVar.getClass();
            return;
        }
        Window window = aVar.getWindow();
        if (window == null) {
            return;
        }
        window.setStatusBarColor(i10);
    }

    public abstract int I();

    public abstract void J();

    public abstract void K();

    @Override // b0.g, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        f.f(newBase, "newBase");
        super.attachBaseContext(a0.b.v(newBase));
        a0.b.v(this);
    }

    @Override // b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(I());
        J();
        K();
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CoroutineContext coroutineContextV = v();
        int i10 = n0.U;
        n0 n0Var = (n0) coroutineContextV.get(n0.b.f13614a);
        if (n0Var != null) {
            n0Var.N(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + this).toString());
        }
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public void onPause() {
        this.f11107b = false;
        super.onPause();
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    public void onResume() {
        this.f11107b = true;
        super.onResume();
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // kotlinx.coroutines.t
    public final CoroutineContext v() {
        return this.f11106a.f13578a;
    }
}
