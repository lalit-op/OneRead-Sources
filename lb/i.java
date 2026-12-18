package lb;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.errorprone.annotations.RestrictedInheritance;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static i f13929c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f13931b;

    public i(Context context) {
        this.f13930a = context.getApplicationContext();
    }

    public static i a(Context context) {
        com.google.android.gms.common.internal.l.h(context);
        synchronized (i.class) {
            if (f13929c == null) {
                w.a(context);
                f13929c = new i(context);
            }
        }
        return f13929c;
    }

    @Nullable
    public static final s c(PackageInfo packageInfo, s... sVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        t tVar = new t(packageInfo.signatures[0].toByteArray());
        for (int i10 = 0; i10 < sVarArr.length; i10++) {
            if (sVarArr[i10].equals(tVar)) {
                return sVarArr[i10];
            }
        }
        return null;
    }

    public static final boolean d(PackageInfo packageInfo, boolean z10) {
        if (z10 && packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z10 ? c(packageInfo, v.f13943a) : c(packageInfo, v.f13943a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(int i10) {
        e0 e0Var;
        int length;
        boolean zZzi;
        String str;
        ApplicationInfo applicationInfo;
        String strConcat;
        Exception e4;
        String[] packagesForUid = this.f13930a.getPackageManager().getPackagesForUid(i10);
        boolean z10 = false;
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            e0Var = new e0(false, "no pkgs", null);
        } else {
            e0Var = null;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    com.google.android.gms.common.internal.l.h(e0Var);
                    break;
                }
                String str2 = packagesForUid[i11];
                if (str2 == null) {
                    e0Var = new e0(z10, "null pkg", null);
                } else if (str2.equals(this.f13931b)) {
                    e0Var = e0.d;
                } else {
                    q qVar = w.f13944a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            w.c();
                            zZzi = w.f13946c.zzi();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (RemoteException | DynamiteModule.LoadingException e10) {
                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            zZzi = false;
                        }
                        if (zZzi) {
                            boolean zA = h.a(this.f13930a);
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                            try {
                                com.google.android.gms.common.internal.l.h(w.f13947e);
                                try {
                                    w.c();
                                    try {
                                        z zVarB = w.f13946c.B(new x(str2, zA, false, new sb.b(w.f13947e), false));
                                        if (zVarB.f13952a) {
                                            alldocumentreader.office.viewer.filereader.utils.o.s(zVarB.d);
                                            e0Var = new e0(true, null, null);
                                        } else {
                                            String str3 = zVarB.f13953b;
                                            PackageManager.NameNotFoundException nameNotFoundException = rb.a.u0(zVarB.f13954c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                            if (str3 == null) {
                                                str3 = "error checking package certificate";
                                            }
                                            alldocumentreader.office.viewer.filereader.utils.o.s(zVarB.d);
                                            rb.a.u0(zVarB.f13954c);
                                            e0Var = new e0(false, str3, nameNotFoundException);
                                        }
                                    } catch (RemoteException e11) {
                                        e4 = e11;
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                                        strConcat = "module call";
                                        e0Var = new e0(false, strConcat, e4);
                                    }
                                } catch (DynamiteModule.LoadingException e12) {
                                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e12);
                                    strConcat = "module init: ".concat(String.valueOf(e12.getMessage()));
                                    e4 = e12;
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                throw th2;
                            }
                        } else {
                            try {
                                PackageInfo packageInfo = this.f13930a.getPackageManager().getPackageInfo(str2, 64);
                                boolean zA2 = h.a(this.f13930a);
                                if (packageInfo == null) {
                                    e0Var = new e0(false, "null pkg", null);
                                } else {
                                    Signature[] signatureArr = packageInfo.signatures;
                                    if (signatureArr != null && signatureArr.length == 1) {
                                        t tVar = new t(packageInfo.signatures[0].toByteArray());
                                        String str4 = packageInfo.packageName;
                                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                        try {
                                            e0 e0VarB = w.b(str4, tVar, zA2, false);
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                            if (e0VarB.f13920a && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0) {
                                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                try {
                                                    e0 e0VarB2 = w.b(str4, tVar, false, true);
                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                    str = e0VarB2.f13920a ? "debuggable release cert app rejected" : "single cert required";
                                                } catch (Throwable th3) {
                                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                    throw th3;
                                                }
                                            }
                                            e0Var = e0VarB;
                                        } catch (Throwable th4) {
                                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                            throw th4;
                                        }
                                    }
                                    e0Var = new e0(false, str, null);
                                }
                            } catch (PackageManager.NameNotFoundException e13) {
                                e0Var = new e0(false, "no pkg ".concat(str2), e13);
                            }
                        }
                        if (e0Var.f13920a) {
                            this.f13931b = str2;
                        }
                    } catch (Throwable th5) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th5;
                    }
                }
                if (e0Var.f13920a) {
                    break;
                }
                i11++;
                z10 = false;
            }
        }
        if (!e0Var.f13920a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th6 = e0Var.f13922c;
            if (th6 != null) {
                Log.d("GoogleCertificatesRslt", e0Var.a(), th6);
            } else {
                Log.d("GoogleCertificatesRslt", e0Var.a());
            }
        }
        return e0Var.f13920a;
    }
}
