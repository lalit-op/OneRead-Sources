package a8;

import a8.a.InterfaceC0001a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class a<T extends InterfaceC0001a> extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<T> f174a;

    /* JADX INFO: renamed from: a8.a$a, reason: collision with other inner class name */
    public interface InterfaceC0001a {
        void w(Intent intent, String str);
    }

    public a(T t) {
        this.f174a = new WeakReference<>(t);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        T t = this.f174a.get();
        if (action == null || t == null) {
            return;
        }
        t.w(intent, action);
    }
}
