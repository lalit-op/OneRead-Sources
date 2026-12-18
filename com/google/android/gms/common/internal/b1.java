package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements ServiceConnection, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f7253a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7254b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7255c;
    public IBinder d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f7256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f7257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d1 f7258g;

    public b1(d1 d1Var, a1 a1Var) {
        this.f7258g = d1Var;
        this.f7256e = a1Var;
    }

    public final void a(String str, Executor executor) {
        this.f7254b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            d1 d1Var = this.f7258g;
            pb.a aVar = d1Var.f7281g;
            Context context = d1Var.f7279e;
            boolean zD = aVar.d(context, str, this.f7256e.a(context), this, this.f7256e.f7248c, executor);
            this.f7255c = zD;
            if (zD) {
                this.f7258g.f7280f.sendMessageDelayed(this.f7258g.f7280f.obtainMessage(1, this.f7256e), this.f7258g.f7283i);
            } else {
                this.f7254b = 2;
                try {
                    d1 d1Var2 = this.f7258g;
                    d1Var2.f7281g.c(d1Var2.f7279e, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f7258g.d) {
            this.f7258g.f7280f.removeMessages(1, this.f7256e);
            this.d = iBinder;
            this.f7257f = componentName;
            Iterator it = this.f7253a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.f7254b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f7258g.d) {
            this.f7258g.f7280f.removeMessages(1, this.f7256e);
            this.d = null;
            this.f7257f = componentName;
            Iterator it = this.f7253a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.f7254b = 2;
        }
    }
}
