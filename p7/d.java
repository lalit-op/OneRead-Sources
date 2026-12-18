package p7;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f15225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15226c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f15227e = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            d dVar = d.this;
            boolean z10 = dVar.f15226c;
            dVar.f15226c = d.i(context);
            if (z10 != d.this.f15226c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + d.this.f15226c);
                }
                d dVar2 = d.this;
                com.bumptech.glide.j.b bVar = (com.bumptech.glide.j.b) dVar2.f15225b;
                if (!dVar2.f15226c) {
                    bVar.getClass();
                    return;
                }
                synchronized (com.bumptech.glide.j.this) {
                    bVar.f5373a.b();
                }
            }
        }
    }

    public d(Context context, com.bumptech.glide.j.b bVar) {
        this.f15224a = context.getApplicationContext();
        this.f15225b = bVar;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean i(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        a.m.q(connectivityManager);
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e4) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e4);
            }
            return true;
        }
    }

    @Override // p7.i
    public final void onDestroy() {
    }

    @Override // p7.i
    public final void onStart() {
        if (this.d) {
            return;
        }
        Context context = this.f15224a;
        this.f15226c = i(context);
        try {
            context.registerReceiver(this.f15227e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.d = true;
        } catch (SecurityException e4) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e4);
            }
        }
    }

    @Override // p7.i
    public final void onStop() {
        if (this.d) {
            this.f15224a.unregisterReceiver(this.f15227e);
            this.d = false;
        }
    }
}
