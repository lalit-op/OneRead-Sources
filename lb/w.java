package lb;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.l0;
import com.google.android.gms.common.internal.m0;
import com.google.android.gms.common.internal.n0;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f13944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f13945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile n0 f13946c;
    public static final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f13947e;

    static {
        new o(s.r("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new p(s.r("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f13944a = new q(s.r("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f13945b = new r(s.r("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        d = new Object();
    }

    public static synchronized void a(Context context) {
        if (f13947e != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f13947e = context.getApplicationContext();
        }
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [lb.n] */
    public static e0 b(final String str, final s sVar, final boolean z10, boolean z11) {
        try {
            c();
            com.google.android.gms.common.internal.l.h(f13947e);
            try {
                return f13946c.o(new b0(str, sVar, z10, z11), new sb.b(f13947e.getPackageManager())) ? e0.d : new d0(new Callable() { // from class: lb.n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        MessageDigest messageDigest;
                        boolean z12 = z10;
                        String str2 = str;
                        s sVar2 = sVar;
                        Object[] objArr = new Object[5];
                        objArr[0] = true != (!z12 && w.b(str2, sVar2, true, false).f13920a) ? "not allowed" : "debug cert rejected";
                        objArr[1] = str2;
                        for (int i10 = 0; i10 < 2; i10++) {
                            try {
                                messageDigest = MessageDigest.getInstance("SHA-256");
                                if (messageDigest != null) {
                                    com.google.android.gms.common.internal.l.h(messageDigest);
                                    objArr[2] = a0.a.k(messageDigest.digest(sVar2.I()));
                                    objArr[3] = Boolean.valueOf(z12);
                                    objArr[4] = "12451000.false";
                                    return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", objArr);
                                }
                            } catch (NoSuchAlgorithmException unused) {
                            }
                        }
                        messageDigest = null;
                        com.google.android.gms.common.internal.l.h(messageDigest);
                        objArr[2] = a0.a.k(messageDigest.digest(sVar2.I()));
                        objArr[3] = Boolean.valueOf(z12);
                        objArr[4] = "12451000.false";
                        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", objArr);
                    }
                });
            } catch (RemoteException e4) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                return new e0(false, "module call", e4);
            }
        } catch (DynamiteModule.LoadingException e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return new e0(false, "module init: ".concat(String.valueOf(e10.getMessage())), e10);
        }
    }

    public static void c() {
        n0 l0Var;
        if (f13946c != null) {
            return;
        }
        com.google.android.gms.common.internal.l.h(f13947e);
        synchronized (d) {
            if (f13946c == null) {
                IBinder iBinderB = DynamiteModule.c(f13947e, DynamiteModule.d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                int i10 = m0.f7328a;
                if (iBinderB == null) {
                    l0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                    l0Var = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(iBinderB);
                }
                f13946c = l0Var;
            }
        }
    }
}
