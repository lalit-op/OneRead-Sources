package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends IInterface> {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private volatile String zzA;
    private lb.b zzB;
    private boolean zzC;
    private volatile w0 zzD;
    g1 zza;
    final Handler zzb;
    protected c zzc;
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final g zzn;
    private final lb.f zzo;
    private final Object zzp;
    private final Object zzq;

    @GuardedBy("mServiceBrokerLock")
    private i zzr;

    @GuardedBy("mLock")
    private IInterface zzs;
    private final ArrayList zzt;

    @GuardedBy("mLock")
    private t0 zzu;

    @GuardedBy("mLock")
    private int zzv;
    private final a zzw;
    private final InterfaceC0072b zzx;
    private final int zzy;
    private final String zzz;
    private static final lb.d[] zze = new lb.d[0];
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    public interface a {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    public interface InterfaceC0072b {
        void onConnectionFailed(lb.b bVar);
    }

    public interface c {
        void a(lb.b bVar);
    }

    public class d implements c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.b.c
        public final void a(lb.b bVar) {
            boolean z10 = bVar.f13907b == 0;
            b bVar2 = b.this;
            if (z10) {
                bVar2.getRemoteService(null, bVar2.getScopes());
            } else if (bVar2.zzx != null) {
                bVar2.zzx.onConnectionFailed(bVar);
            }
        }
    }

    public interface e {
    }

    public b(Context context, Handler handler, g gVar, lb.f fVar, int i10, a aVar, InterfaceC0072b interfaceC0072b) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        if (context == null) {
            throw new NullPointerException("Context must not be null");
        }
        this.zzl = context;
        if (handler == null) {
            throw new NullPointerException("Handler must not be null");
        }
        this.zzb = handler;
        this.zzm = handler.getLooper();
        if (gVar == null) {
            throw new NullPointerException("Supervisor must not be null");
        }
        this.zzn = gVar;
        if (fVar == null) {
            throw new NullPointerException("API availability must not be null");
        }
        this.zzo = fVar;
        this.zzy = i10;
        this.zzw = aVar;
        this.zzx = interfaceC0072b;
        this.zzz = null;
    }

    public static void zzj(b bVar, w0 w0Var) {
        bVar.zzD = w0Var;
        if (bVar.usesClientTelemetry()) {
            com.google.android.gms.common.internal.d dVar = w0Var.d;
            m mVarA = m.a();
            n nVar = dVar == null ? null : dVar.f7270a;
            synchronized (mVarA) {
                try {
                    if (nVar == null) {
                        nVar = m.f7326c;
                    } else {
                        n nVar2 = mVarA.f7327a;
                        if (nVar2 == null || nVar2.f7329a < nVar.f7329a) {
                        }
                    }
                    mVarA.f7327a = nVar;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ void zzk(b bVar, int i10) {
        int i11;
        int i12;
        synchronized (bVar.zzp) {
            i11 = bVar.zzv;
        }
        if (i11 == 3) {
            bVar.zzC = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = bVar.zzb;
        handler.sendMessage(handler.obtainMessage(i12, bVar.zzd.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean zzn(b bVar, int i10, int i11, IInterface iInterface) {
        synchronized (bVar.zzp) {
            if (bVar.zzv != i10) {
                return false;
            }
            bVar.zzp(i11, iInterface);
            return true;
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzo(b bVar) {
        if (bVar.zzC || TextUtils.isEmpty(bVar.getServiceDescriptor()) || TextUtils.isEmpty(bVar.getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(bVar.getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp(int i10, IInterface iInterface) {
        g1 g1Var;
        g1 g1Var2;
        l.b((i10 == 4) == (iInterface != null));
        synchronized (this.zzp) {
            try {
                this.zzv = i10;
                this.zzs = iInterface;
                if (i10 == 1) {
                    t0 t0Var = this.zzu;
                    if (t0Var != null) {
                        g gVar = this.zzn;
                        String str = this.zza.f7306a;
                        l.h(str);
                        String str2 = this.zza.f7307b;
                        zze();
                        gVar.c(str, str2, 4225, t0Var, this.zza.f7308c);
                        this.zzu = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    t0 t0Var2 = this.zzu;
                    if (t0Var2 != null && (g1Var2 = this.zza) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + g1Var2.f7306a + " on " + g1Var2.f7307b);
                        g gVar2 = this.zzn;
                        String str3 = this.zza.f7306a;
                        l.h(str3);
                        String str4 = this.zza.f7307b;
                        zze();
                        gVar2.c(str3, str4, 4225, t0Var2, this.zza.f7308c);
                        this.zzd.incrementAndGet();
                    }
                    t0 t0Var3 = new t0(this, this.zzd.get());
                    this.zzu = t0Var3;
                    if (this.zzv != 3 || getLocalStartServiceAction() == null) {
                        String startServicePackage = getStartServicePackage();
                        String startServiceAction = getStartServiceAction();
                        Object obj = g.f7303a;
                        g1Var = new g1(startServicePackage, startServiceAction, getUseDynamicLookup());
                    } else {
                        String packageName = getContext().getPackageName();
                        String localStartServiceAction = getLocalStartServiceAction();
                        Object obj2 = g.f7303a;
                        g1Var = new g1(packageName, localStartServiceAction, false);
                    }
                    this.zza = g1Var;
                    if (g1Var.f7308c && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.f7306a)));
                    }
                    g gVar3 = this.zzn;
                    String str5 = this.zza.f7306a;
                    l.h(str5);
                    if (!gVar3.d(new a1(str5, 4225, this.zza.f7307b, this.zza.f7308c), t0Var3, zze(), getBindServiceExecutor())) {
                        g1 g1Var3 = this.zza;
                        Log.w("GmsClient", "unable to connect to service: " + g1Var3.f7306a + " on " + g1Var3.f7307b);
                        zzl(16, null, this.zzd.get());
                    }
                } else if (i10 == 4) {
                    l.h(iInterface);
                    onConnectedLocked(iInterface);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int iC = this.zzo.c(this.zzl, getMinApkVersion());
        if (iC == 0) {
            connect(new d());
        } else {
            zzp(1, null);
            triggerNotAvailable(new d(), iC, null);
        }
    }

    public final void checkConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(c cVar) {
        if (cVar == null) {
            throw new NullPointerException("Connection progress callbacks cannot be null.");
        }
        this.zzc = cVar;
        zzp(2, null);
    }

    public abstract T createServiceInterface(IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        synchronized (this.zzt) {
            int size = this.zzt.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((r0) this.zzt.get(i10)).c();
            }
            this.zzt.clear();
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        zzp(1, null);
    }

    public void disconnect(String str) {
        this.zzk = str;
        disconnect();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i10;
        IInterface iInterface;
        i iVar;
        String str2;
        String strValueOf;
        synchronized (this.zzp) {
            i10 = this.zzv;
            iInterface = this.zzs;
        }
        synchronized (this.zzq) {
            iVar = this.zzr;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i10 == 1) {
            str2 = "DISCONNECTED";
        } else if (i10 == 2) {
            str2 = "REMOTE_CONNECTING";
        } else if (i10 == 3) {
            str2 = "LOCAL_CONNECTING";
        } else if (i10 != 4) {
            str2 = i10 != 5 ? "UNKNOWN" : "DISCONNECTING";
        } else {
            str2 = "CONNECTED";
        }
        printWriter.print(str2);
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (iVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(iVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j10 = this.zzh;
            printWriterAppend.println(j10 + " " + simpleDateFormat.format(new Date(j10)));
        }
        if (this.zzg > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i11 = this.zzf;
            if (i11 == 1) {
                strValueOf = "CAUSE_SERVICE_DISCONNECTED";
            } else if (i11 != 2) {
                strValueOf = i11 != 3 ? String.valueOf(i11) : "CAUSE_DEAD_OBJECT_EXCEPTION";
            } else {
                strValueOf = "CAUSE_NETWORK_LOST";
            }
            printWriter.append((CharSequence) strValueOf);
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j11 = this.zzg;
            printWriterAppend2.println(j11 + " " + simpleDateFormat.format(new Date(j11)));
        }
        if (this.zzj > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) com.google.android.gms.common.api.b.a(this.zzi));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j12 = this.zzj;
            printWriterAppend3.println(j12 + " " + simpleDateFormat.format(new Date(j12)));
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    public lb.d[] getApiFeatures() {
        return zze;
    }

    public final lb.d[] getAvailableFeatures() {
        w0 w0Var = this.zzD;
        if (w0Var == null) {
            return null;
        }
        return w0Var.f7360b;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.zzl;
    }

    public String getEndpointPackageName() {
        g1 g1Var;
        if (!isConnected() || (g1Var = this.zza) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return g1Var.f7307b;
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public final Looper getLooper() {
        return this.zzm;
    }

    public int getMinApkVersion() {
        return lb.f.f13923a;
    }

    public void getRemoteService(h hVar, Set<Scope> set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        int i10 = this.zzy;
        String str = this.zzA;
        int i11 = lb.f.f13923a;
        Scope[] scopeArr = com.google.android.gms.common.internal.e.f7284o;
        Bundle bundle = new Bundle();
        lb.d[] dVarArr = com.google.android.gms.common.internal.e.f7285p;
        com.google.android.gms.common.internal.e eVar = new com.google.android.gms.common.internal.e(6, i10, i11, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        eVar.d = this.zzl.getPackageName();
        eVar.f7291g = getServiceRequestExtraArgs;
        if (set != null) {
            eVar.f7290f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account(DEFAULT_ACCOUNT, "com.google");
            }
            eVar.f7292h = account;
            if (hVar != null) {
                eVar.f7289e = hVar.asBinder();
            }
        } else if (requiresAccount()) {
            eVar.f7292h = getAccount();
        }
        eVar.f7293i = zze;
        eVar.f7294j = getApiFeatures();
        if (usesClientTelemetry()) {
            eVar.f7297m = true;
        }
        try {
            synchronized (this.zzq) {
                i iVar = this.zzr;
                if (iVar != null) {
                    iVar.c(new s0(this, this.zzd.get()), eVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e4) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e4);
            triggerConnectionSuspended(3);
        } catch (RemoteException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            e = e12;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    public Set<Scope> getScopes() {
        return Collections.emptySet();
    }

    public final T getService() {
        T t;
        synchronized (this.zzp) {
            if (this.zzv == 5) {
                throw new DeadObjectException();
            }
            checkConnected();
            t = (T) this.zzs;
            l.i(t, "Client is connected but service is null");
        }
        return t;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.zzq) {
            i iVar = this.zzr;
            if (iVar == null) {
                return null;
            }
            return iVar.asBinder();
        }
    }

    public abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public com.google.android.gms.common.internal.d getTelemetryConfiguration() {
        w0 w0Var = this.zzD;
        if (w0Var == null) {
            return null;
        }
        return w0Var.d;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.zzD != null;
    }

    public boolean isConnected() {
        boolean z10;
        synchronized (this.zzp) {
            z10 = this.zzv == 4;
        }
        return z10;
    }

    public boolean isConnecting() {
        boolean z10;
        synchronized (this.zzp) {
            int i10 = this.zzv;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public void onConnectedLocked(T t) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(lb.b bVar) {
        this.zzi = bVar.f13907b;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i10) {
        this.zzf = i10;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i10, IBinder iBinder, Bundle bundle, int i11) {
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(1, i11, -1, new u0(this, i10, iBinder, bundle)));
    }

    public void onUserSignOut(e eVar) {
        mb.z zVar = (mb.z) eVar;
        zVar.f14560a.f14466m.f14496n.post(new mb.y(zVar));
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i10) {
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(6, this.zzd.get(), i10));
    }

    public void triggerNotAvailable(c cVar, int i10, PendingIntent pendingIntent) {
        if (cVar == null) {
            throw new NullPointerException("Connection progress callbacks cannot be null.");
        }
        this.zzc = cVar;
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(3, this.zzd.get(), i10, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    public final String zze() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    public final void zzl(int i10, Bundle bundle, int i11) {
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(7, i11, -1, new v0(this, i10)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, Looper looper, int i10, a aVar, InterfaceC0072b interfaceC0072b, String str) {
        d1 d1VarA = g.a(context);
        lb.f fVar = lb.f.f13924b;
        l.h(aVar);
        l.h(interfaceC0072b);
        this(context, looper, d1VarA, fVar, i10, aVar, interfaceC0072b, str);
    }

    public b(Context context, Looper looper, g gVar, lb.f fVar, int i10, a aVar, InterfaceC0072b interfaceC0072b, String str) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        if (context == null) {
            throw new NullPointerException("Context must not be null");
        }
        this.zzl = context;
        if (looper == null) {
            throw new NullPointerException("Looper must not be null");
        }
        this.zzm = looper;
        if (gVar == null) {
            throw new NullPointerException("Supervisor must not be null");
        }
        this.zzn = gVar;
        if (fVar == null) {
            throw new NullPointerException("API availability must not be null");
        }
        this.zzo = fVar;
        this.zzb = new q0(this, looper);
        this.zzy = i10;
        this.zzw = aVar;
        this.zzx = interfaceC0072b;
        this.zzz = str;
    }
}
