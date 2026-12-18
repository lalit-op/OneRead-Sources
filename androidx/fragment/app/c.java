package androidx.fragment.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.j.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final a f3688a0 = new a();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f3689b0 = 0;
    public int c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f3690d0 = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f3691e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3692f0 = -1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Dialog f3693g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f3694h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f3695i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f3696j0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            Dialog dialog = cVar.f3693g0;
            if (dialog != null) {
                cVar.onDismiss(dialog);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N(Bundle bundle) {
        Bundle bundle2;
        this.B = true;
        if (this.f3691e0) {
            View view = this.D;
            if (view != null) {
                if (view.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                this.f3693g0.setContentView(view);
            }
            e eVarA = A();
            if (eVarA != null) {
                this.f3693g0.setOwnerActivity(eVarA);
            }
            this.f3693g0.setCancelable(this.f3690d0);
            this.f3693g0.setOnCancelListener(this);
            this.f3693g0.setOnDismissListener(this);
            if (bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
                return;
            }
            this.f3693g0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void P(Context context) {
        super.P(context);
        if (this.f3696j0) {
            return;
        }
        this.f3695i0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void Q(Bundle bundle) {
        super.Q(bundle);
        this.Z = new Handler();
        this.f3691e0 = this.f3651v == 0;
        if (bundle != null) {
            this.f3689b0 = bundle.getInt("android:style", 0);
            this.c0 = bundle.getInt("android:theme", 0);
            this.f3690d0 = bundle.getBoolean("android:cancelable", true);
            this.f3691e0 = bundle.getBoolean("android:showsDialog", this.f3691e0);
            this.f3692f0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void T() {
        this.B = true;
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            this.f3694h0 = true;
            dialog.setOnDismissListener(null);
            this.f3693g0.dismiss();
            if (!this.f3695i0) {
                onDismiss(this.f3693g0);
            }
            this.f3693g0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void U() {
        this.B = true;
        if (this.f3696j0 || this.f3695i0) {
            return;
        }
        this.f3695i0 = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater V(Bundle bundle) {
        Context context;
        if (!this.f3691e0) {
            return super.V(bundle);
        }
        Dialog dialogS0 = s0();
        this.f3693g0 = dialogS0;
        if (dialogS0 != null) {
            int i10 = this.f3689b0;
            if (i10 == 1 || i10 == 2) {
                dialogS0.requestWindowFeature(1);
            } else if (i10 == 3) {
                dialogS0.getWindow().addFlags(24);
                dialogS0.requestWindowFeature(1);
            }
            context = this.f3693g0.getContext();
        } else {
            context = this.f3648r.f3704b;
        }
        return (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.fragment.app.Fragment
    public void Z(Bundle bundle) {
        Bundle bundleOnSaveInstanceState;
        Dialog dialog = this.f3693g0;
        if (dialog != null && (bundleOnSaveInstanceState = dialog.onSaveInstanceState()) != null) {
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f3689b0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.c0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f3690d0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f3691e0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f3692f0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void a0() {
        this.B = true;
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            this.f3694h0 = false;
            dialog.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void b0() {
        this.B = true;
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f3694h0) {
            return;
        }
        r0(true, true);
    }

    public final void r0(boolean z10, boolean z11) {
        if (this.f3695i0) {
            return;
        }
        this.f3695i0 = true;
        this.f3696j0 = false;
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f3693g0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.Z.getLooper()) {
                    onDismiss(this.f3693g0);
                } else {
                    this.Z.post(this.f3688a0);
                }
            }
        }
        this.f3694h0 = true;
        if (this.f3692f0 >= 0) {
            j jVarN0 = n0();
            int i10 = this.f3692f0;
            if (i10 < 0) {
                throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Bad id: ", i10));
            }
            jVarN0.H(jVarN0.new i(i10), false);
            this.f3692f0 = -1;
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(n0());
        aVar.m(this);
        if (z10) {
            aVar.d();
        } else {
            aVar.e(false);
        }
    }

    public Dialog s0() {
        return new Dialog(m0(), this.c0);
    }

    public final void t0(boolean z10) {
        this.f3690d0 = z10;
        Dialog dialog = this.f3693g0;
        if (dialog != null) {
            dialog.setCancelable(z10);
        }
    }
}
