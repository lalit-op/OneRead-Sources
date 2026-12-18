package wa;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Set;
import wb.i6;
import wb.j6;
import wb.m7;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17805c;

    public /* synthetic */ u2(int i10, Object obj, Object obj2) {
        this.f17803a = i10;
        this.f17805c = obj;
        this.f17804b = obj2;
    }

    private final void a() {
        synchronized (((i6) this.f17805c)) {
            try {
                ((i6) this.f17805c).f18052a = false;
                if (!((i6) this.f17805c).f18054c.i()) {
                    wb.i3 i3Var = ((i6) this.f17805c).f18054c.f18367a.f18131i;
                    wb.l4.g(i3Var);
                    i3Var.f18042m.a("Connected to remote service");
                    j6 j6Var = ((i6) this.f17805c).f18054c;
                    wb.z2 z2Var = (wb.z2) this.f17804b;
                    j6Var.b();
                    com.google.android.gms.common.internal.l.h(z2Var);
                    j6Var.d = z2Var;
                    j6Var.n();
                    j6Var.m();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.internal.h h1Var;
        Set<Scope> set;
        switch (this.f17803a) {
            case 0:
                w2 w2Var = (w2) this.f17804b;
                Context context = (Context) this.f17805c;
                synchronized (w2Var.f17813e) {
                    w2Var.d(context);
                    break;
                }
                return;
            case 1:
                ((xa.i) this.f17804b).f18757a.f7059a.getWindow().setBackgroundDrawable((Drawable) this.f17805c);
                return;
            case 2:
                mb.n0 n0Var = (mb.n0) this.f17805c;
                yb.l lVar = (yb.l) this.f17804b;
                xb.b bVar = mb.n0.f14526h;
                lb.b bVar2 = lVar.f19258b;
                if (bVar2.f13907b == 0) {
                    com.google.android.gms.common.internal.d0 d0Var = lVar.f19259c;
                    com.google.android.gms.common.internal.l.h(d0Var);
                    bVar2 = d0Var.f7277c;
                    if (bVar2.f13907b == 0) {
                        mb.m0 m0Var = n0Var.f14532g;
                        IBinder iBinder = d0Var.f7276b;
                        if (iBinder == null) {
                            h1Var = null;
                        } else {
                            int i10 = com.google.android.gms.common.internal.h.a.f7309a;
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            h1Var = iInterfaceQueryLocalInterface instanceof com.google.android.gms.common.internal.h ? (com.google.android.gms.common.internal.h) iInterfaceQueryLocalInterface : new com.google.android.gms.common.internal.h1(iBinder);
                        }
                        mb.d0 d0Var2 = (mb.d0) m0Var;
                        d0Var2.getClass();
                        if (h1Var == null || (set = n0Var.d) == null) {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            d0Var2.b(new lb.b(4));
                        } else {
                            d0Var2.f14500c = h1Var;
                            d0Var2.d = set;
                            if (d0Var2.f14501e) {
                                d0Var2.f14498a.getRemoteService(h1Var, set);
                            }
                        }
                    } else {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bVar2)), new Exception());
                        ((mb.d0) n0Var.f14532g).b(bVar2);
                    }
                } else {
                    ((mb.d0) n0Var.f14532g).b(bVar2);
                }
                n0Var.f14531f.disconnect();
                return;
            case 3:
                j6 j6VarP = ((AppMeasurementDynamiteService) this.f17805c).f7387a.p();
                zzcf zzcfVar = (zzcf) this.f17804b;
                j6VarP.b();
                j6VarP.c();
                j6VarP.o(new ya.a1(j6VarP, j6VarP.l(false), zzcfVar));
                return;
            case 4:
                Object obj = this.f17804b;
                j6 j6Var = (j6) this.f17805c;
                wb.z2 z2Var = j6Var.d;
                if (z2Var == null) {
                    wb.i3 i3Var = j6Var.f18367a.f18131i;
                    wb.l4.g(i3Var);
                    i3Var.f18035f.a("Failed to reset data on the service: not connected to service");
                    return;
                }
                try {
                    com.google.android.gms.common.internal.l.h((m7) obj);
                    z2Var.h((m7) obj);
                    break;
                } catch (RemoteException e4) {
                    wb.i3 i3Var2 = j6Var.f18367a.f18131i;
                    wb.l4.g(i3Var2);
                    i3Var2.f18035f.b(e4, "Failed to reset data on the service: remote exception");
                }
                j6Var.n();
                return;
            default:
                a();
                return;
        }
    }

    public /* synthetic */ u2(w2 w2Var, Context context) {
        this.f17803a = 0;
        this.f17804b = w2Var;
        this.f17805c = context;
    }

    public /* synthetic */ u2(xa.i iVar, BitmapDrawable bitmapDrawable) {
        this.f17803a = 1;
        this.f17804b = iVar;
        this.f17805c = bitmapDrawable;
    }
}
