package yb;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.b0;
import com.google.android.gms.internal.base.zac;
import java.util.concurrent.locks.ReentrantLock;
import mb.n0;
import org.json.JSONException;
import wa.u2;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.google.android.gms.common.internal.f<g> implements xb.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f19246e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.internal.c f19248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f19249c;
    public final Integer d;

    public a(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, Bundle bundle, com.google.android.gms.common.api.d.a aVar, com.google.android.gms.common.api.d.b bVar) {
        super(context, looper, 44, cVar, aVar, bVar);
        this.f19247a = true;
        this.f19248b = cVar;
        this.f19249c = bundle;
        this.d = cVar.f7265h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xb.f
    public final void a(f fVar) {
        GoogleSignInAccount googleSignInAccountT;
        if (fVar == null) {
            throw new NullPointerException("Expecting a valid ISignInCallbacks");
        }
        int i10 = 2;
        try {
            Account account = this.f19248b.f7259a;
            if (account == null) {
                account = new Account(com.google.android.gms.common.internal.b.DEFAULT_ACCOUNT, "com.google");
            }
            if (com.google.android.gms.common.internal.b.DEFAULT_ACCOUNT.equals(account.name)) {
                jb.a aVarA = jb.a.a(getContext());
                ReentrantLock reentrantLock = aVarA.f13132a;
                reentrantLock.lock();
                try {
                    String string = aVarA.f13133b.getString("defaultGoogleSignInAccount", null);
                    reentrantLock.unlock();
                    if (!TextUtils.isEmpty(string)) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 20);
                        sb2.append("googleSignInAccount:");
                        sb2.append(string);
                        String string2 = sb2.toString();
                        ReentrantLock reentrantLock2 = aVarA.f13132a;
                        reentrantLock2.lock();
                        try {
                            String string3 = aVarA.f13133b.getString(string2, null);
                            reentrantLock2.unlock();
                            if (string3 != null) {
                                try {
                                    googleSignInAccountT = GoogleSignInAccount.t(string3);
                                } catch (JSONException unused) {
                                    googleSignInAccountT = null;
                                }
                            }
                        } catch (Throwable th2) {
                            reentrantLock2.unlock();
                            throw th2;
                        }
                    }
                    googleSignInAccountT = null;
                } catch (Throwable th3) {
                    reentrantLock.unlock();
                    throw th3;
                }
            } else {
                googleSignInAccountT = null;
            }
            Integer num = this.d;
            com.google.android.gms.common.internal.l.h(num);
            b0 b0Var = new b0(2, account, num.intValue(), googleSignInAccountT);
            g gVar = (g) getService();
            j jVar = new j(1, b0Var);
            Parcel parcelZaa = gVar.zaa();
            zac.zac(parcelZaa, jVar);
            zac.zad(parcelZaa, fVar);
            gVar.zac(12, parcelZaa);
        } catch (RemoteException e4) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                n0 n0Var = (n0) fVar;
                n0Var.f14528b.post(new u2(i10, n0Var, new l(1, new lb.b(8, null), null)));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e4);
            }
        }
    }

    @Override // xb.f
    public final void b() {
        connect(new com.google.android.gms.common.internal.b.d());
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Bundle getGetServiceRequestExtraArgs() {
        com.google.android.gms.common.internal.c cVar = this.f19248b;
        boolean zEquals = getContext().getPackageName().equals(cVar.f7262e);
        Bundle bundle = this.f19249c;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", cVar.f7262e);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.a.e
    public final boolean requiresSignIn() {
        return this.f19247a;
    }
}
