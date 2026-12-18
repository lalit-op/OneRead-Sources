package lb;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.fragment.app.c {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Dialog f13932k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f13933l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public AlertDialog f13934m0;

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f13933l0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.c
    public final Dialog s0() {
        Dialog dialog = this.f13932k0;
        if (dialog != null) {
            return dialog;
        }
        this.f3691e0 = false;
        if (this.f13934m0 == null) {
            Context contextK = K();
            com.google.android.gms.common.internal.l.h(contextK);
            this.f13934m0 = new AlertDialog.Builder(contextK).create();
        }
        return this.f13934m0;
    }

    public final void u0(androidx.fragment.app.i iVar, String str) {
        this.f3695i0 = false;
        this.f3696j0 = true;
        androidx.fragment.app.a aVarA = iVar.a();
        aVarA.f(0, this, str);
        aVarA.e(false);
    }
}
