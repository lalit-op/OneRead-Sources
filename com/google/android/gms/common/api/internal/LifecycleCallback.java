package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.l;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import mb.a1;
import mb.b1;
import mb.e;
import mb.f;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f7243a;

    public LifecycleCallback(f fVar) {
        this.f7243a = fVar;
    }

    public static f b(e eVar) {
        a1 a1Var;
        b1 b1Var;
        Activity activity = eVar.f14503a;
        if (!(activity instanceof androidx.fragment.app.e)) {
            if (!(activity instanceof Activity)) {
                throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
            }
            WeakHashMap weakHashMap = a1.d;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference == null || (a1Var = (a1) weakReference.get()) == null) {
                try {
                    a1Var = (a1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (a1Var == null || a1Var.isRemoving()) {
                        a1Var = new a1();
                        activity.getFragmentManager().beginTransaction().add(a1Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    weakHashMap.put(activity, new WeakReference(a1Var));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e4);
                }
            }
            return a1Var;
        }
        androidx.fragment.app.e eVar2 = (androidx.fragment.app.e) activity;
        WeakHashMap weakHashMap2 = b1.c0;
        WeakReference weakReference2 = (WeakReference) weakHashMap2.get(eVar2);
        if (weakReference2 == null || (b1Var = (b1) weakReference2.get()) == null) {
            try {
                b1Var = (b1) eVar2.getSupportFragmentManager().b("SupportLifecycleFragmentImpl");
                if (b1Var == null || b1Var.f3641k) {
                    b1Var = new b1();
                    androidx.fragment.app.a aVarA = eVar2.getSupportFragmentManager().a();
                    aVarA.f(0, b1Var, "SupportLifecycleFragmentImpl");
                    aVarA.d();
                }
                weakHashMap2.put(eVar2, new WeakReference(b1Var));
            } catch (ClassCastException e10) {
                throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
            }
        }
        return b1Var;
    }

    @Keep
    private static f getChimeraLifecycleFragmentImpl(e eVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public final Activity a() {
        Activity activityN = this.f7243a.n();
        l.h(activityN);
        return activityN;
    }

    public void c(int i10, int i11, Intent intent) {
    }

    public void d(Bundle bundle) {
    }

    public void e() {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }
}
