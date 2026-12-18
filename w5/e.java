package w5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import p5.h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d<u5.b> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f17513j = h.e("NetworkStateTracker");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConnectivityManager f17514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f17515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f17516i;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            h.c().a(e.f17513j, "Network broadcast received", new Throwable[0]);
            e eVar = e.this;
            eVar.c(eVar.f());
        }
    }

    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            h.c().a(e.f17513j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.c(eVar.f());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            h.c().a(e.f17513j, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.c(eVar.f());
        }
    }

    public e(Context context, a6.a aVar) {
        super(context, aVar);
        this.f17514g = (ConnectivityManager) this.f17508b.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 24) {
            this.f17515h = new b();
        } else {
            this.f17516i = new a();
        }
    }

    @Override // w5.d
    public final u5.b a() {
        return f();
    }

    @Override // w5.d
    public final void d() {
        boolean z10 = Build.VERSION.SDK_INT >= 24;
        String str = f17513j;
        if (!z10) {
            h.c().a(str, "Registering broadcast receiver", new Throwable[0]);
            this.f17508b.registerReceiver(this.f17516i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            h.c().a(str, "Registering network callback", new Throwable[0]);
            this.f17514g.registerDefaultNetworkCallback(this.f17515h);
        } catch (IllegalArgumentException | SecurityException e4) {
            h.c().b(str, "Received exception while registering network callback", e4);
        }
    }

    @Override // w5.d
    public final void e() {
        boolean z10 = Build.VERSION.SDK_INT >= 24;
        String str = f17513j;
        if (!z10) {
            h.c().a(str, "Unregistering broadcast receiver", new Throwable[0]);
            this.f17508b.unregisterReceiver(this.f17516i);
            return;
        }
        try {
            h.c().a(str, "Unregistering network callback", new Throwable[0]);
            this.f17514g.unregisterNetworkCallback(this.f17515h);
        } catch (IllegalArgumentException | SecurityException e4) {
            h.c().b(str, "Received exception while unregistering network callback", e4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    public final u5.b f() {
        boolean z10;
        ConnectivityManager connectivityManager = this.f17514g;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z11 = false;
        boolean z12 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        if (Build.VERSION.SDK_INT < 23) {
            z10 = false;
        } else {
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities == null || !networkCapabilities.hasCapability(16)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (SecurityException e4) {
                h.c().b(f17513j, "Unable to validate active network", e4);
            }
        }
        boolean zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z11 = true;
        }
        return new u5.b(z12, z10, zIsActiveNetworkMetered, z11);
    }
}
