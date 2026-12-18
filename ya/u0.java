package ya;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import java.util.WeakHashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f19229e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19228c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final WeakHashMap f19227b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final t0 f19226a = new t0(this);

    @SuppressLint({"UnprotectedReceiver"})
    public final synchronized void a(Context context) {
        if (this.f19228c) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f19229e = applicationContext;
        if (applicationContext == null) {
            this.f19229e = context;
        }
        zzbar.zzc(this.f19229e);
        zzbaj zzbajVar = zzbar.zzdr;
        wa.u uVar = wa.u.d;
        this.d = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (!((Boolean) uVar.f17802c.zzb(zzbar.zzjn)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            this.f19229e.registerReceiver(this.f19226a, intentFilter);
        } else {
            this.f19229e.registerReceiver(this.f19226a, intentFilter, 4);
        }
        this.f19228c = true;
    }

    public final synchronized void b(Context context, BroadcastReceiver broadcastReceiver) {
        if (this.d) {
            this.f19227b.remove(broadcastReceiver);
        } else {
            context.unregisterReceiver(broadcastReceiver);
        }
    }
}
