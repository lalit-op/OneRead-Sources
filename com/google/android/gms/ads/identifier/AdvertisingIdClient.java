package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import lb.f;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public class AdvertisingIdClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public lb.a f7021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public zzf f7022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f7023c;
    public final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("mAutoDisconnectTaskLock")
    public ta.a f7024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    public final Context f7025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7026g;

    public static final class Info {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f7028b;

        @Deprecated
        public Info(String str, boolean z10) {
            this.f7027a = str;
            this.f7028b = z10;
        }

        public String getId() {
            return this.f7027a;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.f7028b;
        }

        public final String toString() {
            String str = this.f7027a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(this.f7028b);
            return sb2.toString();
        }
    }

    public AdvertisingIdClient(Context context, long j10, boolean z10) {
        Context applicationContext;
        l.h(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f7025f = context;
        this.f7023c = false;
        this.f7026g = j10;
    }

    public static boolean a(Context context) {
        boolean zZzd;
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, false);
        try {
            advertisingIdClient.c(false);
            l.g("Calling this from your main thread can lead to deadlock");
            synchronized (advertisingIdClient) {
                if (advertisingIdClient.f7023c) {
                    l.h(advertisingIdClient.f7021a);
                    l.h(advertisingIdClient.f7022b);
                    zZzd = advertisingIdClient.f7022b.zzd();
                } else {
                    synchronized (advertisingIdClient.d) {
                        ta.a aVar = advertisingIdClient.f7024e;
                        if (aVar == null || !aVar.d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        advertisingIdClient.c(false);
                        if (!advertisingIdClient.f7023c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                        l.h(advertisingIdClient.f7021a);
                        l.h(advertisingIdClient.f7022b);
                        try {
                            zZzd = advertisingIdClient.f7022b.zzd();
                        } catch (RemoteException e4) {
                            Log.i("AdvertisingIdClient", "GMS remote exception ", e4);
                            throw new IOException("Remote exception");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                throw th;
            }
            advertisingIdClient.f();
            advertisingIdClient.b();
            return zZzd;
        } catch (Throwable th2) {
            advertisingIdClient.b();
            throw th2;
        }
    }

    public static void d(Info info, long j10, Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (info != null) {
                map.put("limit_ad_tracking", true != info.isLimitAdTrackingEnabled() ? "0" : "1");
                String id2 = info.getId();
                if (id2 != null) {
                    map.put("ad_id_size", Integer.toString(id2.length()));
                }
            }
            if (th2 != null) {
                map.put("error", th2.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j10));
            new a(map).start();
        }
    }

    public static Info getAdvertisingIdInfo(Context context) {
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, true);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            advertisingIdClient.c(false);
            Info infoE = advertisingIdClient.e();
            d(infoE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            advertisingIdClient.b();
            return infoE;
        } catch (Throwable th2) {
            try {
                d(null, -1L, th2);
                throw th2;
            } catch (Throwable th3) {
                advertisingIdClient.b();
                throw th3;
            }
        }
    }

    public final void b() {
        l.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f7025f == null || this.f7021a == null) {
                return;
            }
            try {
                if (this.f7023c) {
                    pb.a.b().c(this.f7025f, this.f7021a);
                }
            } catch (Throwable th2) {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th2);
            }
            this.f7023c = false;
            this.f7022b = null;
            this.f7021a = null;
        }
    }

    public final void c(boolean z10) {
        l.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f7023c) {
                b();
            }
            Context context = this.f7025f;
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                int iC = f.f13924b.c(context, 12451000);
                if (iC != 0 && iC != 2) {
                    throw new IOException("Google Play services not available");
                }
                lb.a aVar = new lb.a();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    if (!pb.a.b().a(context, intent, aVar, 1)) {
                        throw new IOException("Connection failure");
                    }
                    this.f7021a = aVar;
                    try {
                        this.f7022b = zze.zza(aVar.a(TimeUnit.MILLISECONDS));
                        this.f7023c = true;
                        if (z10) {
                            f();
                        }
                    } catch (InterruptedException unused) {
                        throw new IOException("Interrupted exception");
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (Throwable th3) {
                    throw new IOException(th3);
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new GooglePlayServicesNotAvailableException(9);
            }
        }
    }

    public final Info e() {
        Info info;
        l.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f7023c) {
                l.h(this.f7021a);
                l.h(this.f7022b);
                info = new Info(this.f7022b.zzc(), this.f7022b.zze(true));
            } else {
                synchronized (this.d) {
                    ta.a aVar = this.f7024e;
                    if (aVar == null || !aVar.d) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    c(false);
                    if (!this.f7023c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    l.h(this.f7021a);
                    l.h(this.f7022b);
                    try {
                        info = new Info(this.f7022b.zzc(), this.f7022b.zze(true));
                    } catch (RemoteException e4) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e4);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e10) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                }
            }
            throw th;
        }
        f();
        return info;
    }

    public final void f() {
        synchronized (this.d) {
            ta.a aVar = this.f7024e;
            if (aVar != null) {
                aVar.f16292c.countDown();
                try {
                    this.f7024e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f7026g;
            if (j10 > 0) {
                this.f7024e = new ta.a(this, j10);
            }
        }
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
