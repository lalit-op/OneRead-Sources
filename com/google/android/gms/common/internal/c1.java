package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d1 f7269a;

    public /* synthetic */ c1(d1 d1Var) {
        this.f7269a = d1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            synchronized (this.f7269a.d) {
                try {
                    a1 a1Var = (a1) message.obj;
                    b1 b1Var = (b1) this.f7269a.d.get(a1Var);
                    if (b1Var != null && b1Var.f7253a.isEmpty()) {
                        if (b1Var.f7255c) {
                            b1Var.f7258g.f7280f.removeMessages(1, b1Var.f7256e);
                            d1 d1Var = b1Var.f7258g;
                            d1Var.f7281g.c(d1Var.f7279e, b1Var);
                            b1Var.f7255c = false;
                            b1Var.f7254b = 2;
                        }
                        this.f7269a.d.remove(a1Var);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        synchronized (this.f7269a.d) {
            a1 a1Var2 = (a1) message.obj;
            b1 b1Var2 = (b1) this.f7269a.d.get(a1Var2);
            if (b1Var2 != null && b1Var2.f7254b == 3) {
                String strValueOf = String.valueOf(a1Var2);
                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(strValueOf), new Exception());
                ComponentName componentName = b1Var2.f7257f;
                if (componentName == null) {
                    a1Var2.getClass();
                    componentName = null;
                }
                if (componentName == null) {
                    String str = a1Var2.f7247b;
                    l.h(str);
                    componentName = new ComponentName(str, "unknown");
                }
                b1Var2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }
}
