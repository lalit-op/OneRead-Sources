package f8;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.c;
import androidx.fragment.app.e;
import androidx.fragment.app.i;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends c {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f11108k0 = true;

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void Q(Bundle bundle) {
        super.Q(bundle);
        if (this.f11108k0) {
            if (f.a(bundle == null ? null : Boolean.valueOf(bundle.getBoolean("kb_csism", false)), Boolean.TRUE)) {
                u0();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View R(LayoutInflater inflater, ViewGroup viewGroup) {
        f.f(inflater, "inflater");
        View root = inflater.inflate(w0(), viewGroup);
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        e eVarA = A();
        if (eVarA != null) {
            f.e(root, "root");
            x0(eVarA, root);
        }
        return root;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void Z(Bundle outState) {
        f.f(outState, "outState");
        super.Z(outState);
        outState.putBoolean("kb_csism", true);
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public final void a0() {
        e eVarA;
        try {
            super.a0();
            Dialog dialog = this.f3693g0;
            if (dialog != null && (eVarA = A()) != null) {
                float fV0 = ((int) (((double) (eVarA.getResources().getDisplayMetrics().widthPixels / eVarA.getResources().getDisplayMetrics().density)) + 0.5d)) * v0();
                if (fV0 > 480.0f) {
                    fV0 = 480.0f;
                }
                Window window = dialog.getWindow();
                if (window == null) {
                    return;
                }
                window.setLayout((int) (((double) (fV0 * eVarA.getResources().getDisplayMetrics().density)) + 0.5d), -2);
                window.setBackgroundDrawableResource(R.color.transparent);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        f.f(newConfig, "newConfig");
        this.B = true;
        a0();
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        f.f(dialog, "dialog");
        super.onDismiss(dialog);
    }

    public final void u0() {
        try {
            r0(true, false);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public float v0() {
        return 0.9147f;
    }

    public abstract int w0();

    public abstract void x0(e eVar, View view);

    public void y0(i fragmentManager) {
        f.f(fragmentManager, "fragmentManager");
        try {
            androidx.fragment.app.a aVarA = fragmentManager.a();
            aVarA.m(this);
            aVarA.d();
            String simpleName = getClass().getSimpleName();
            this.f3695i0 = false;
            this.f3696j0 = true;
            androidx.fragment.app.a aVarA2 = fragmentManager.a();
            aVarA2.f(0, this, simpleName);
            aVarA2.e(false);
        } catch (Exception e4) {
            e4.printStackTrace();
            try {
                androidx.fragment.app.a aVarA3 = fragmentManager.a();
                f.e(aVarA3, "fragmentManager.beginTransaction()");
                aVarA3.f(0, this, getClass().getSimpleName());
                aVarA3.d();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }
}
