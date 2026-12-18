package w5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p5.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> extends d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f17503h = h.e("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f17504g;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.g(intent);
            }
        }
    }

    public c(Context context, a6.a aVar) {
        super(context, aVar);
        this.f17504g = new a();
    }

    @Override // w5.d
    public final void d() {
        h.c().a(f17503h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f17508b.registerReceiver(this.f17504g, f());
    }

    @Override // w5.d
    public final void e() {
        h.c().a(f17503h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f17508b.unregisterReceiver(this.f17504g);
    }

    public abstract IntentFilter f();

    public abstract void g(Intent intent);
}
