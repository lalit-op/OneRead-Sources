package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class h<E> extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f3703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f3705c;
    public final j d;

    public h(e eVar) {
        Handler handler = new Handler();
        this.d = new j();
        this.f3703a = eVar;
        if (eVar == null) {
            throw new NullPointerException("context == null");
        }
        this.f3704b = eVar;
        this.f3705c = handler;
    }

    public abstract void G(Fragment fragment);

    public abstract void H(PrintWriter printWriter, String[] strArr);

    public abstract e I();

    public abstract LayoutInflater J();

    public abstract void K();

    public abstract boolean L();

    public abstract boolean M();

    public abstract void N(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10);

    public abstract void O();
}
