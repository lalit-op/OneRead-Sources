package x4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f18704f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f18705g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f18707b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, ArrayList<c>> f18708c = new HashMap<>();
    public final ArrayList<b> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0216a f18709e;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    public class HandlerC0216a extends Handler {
        public HandlerC0216a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int size;
            b[] bVarArr;
            if (message.what != 1) {
                super.handleMessage(message);
                return;
            }
            a aVar = a.this;
            while (true) {
                synchronized (aVar.f18707b) {
                    size = aVar.d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    aVar.d.toArray(bVarArr);
                    aVar.d.clear();
                }
                for (int i10 = 0; i10 < size; i10++) {
                    b bVar = bVarArr[i10];
                    int size2 = bVar.f18712b.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        c cVar = bVar.f18712b.get(i11);
                        if (!cVar.d) {
                            cVar.f18714b.onReceive(aVar.f18706a, bVar.f18711a);
                        }
                    }
                }
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f18711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f18712b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f18711a = intent;
            this.f18712b = arrayList;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IntentFilter f18713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BroadcastReceiver f18714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f18715c;
        public boolean d;

        public c(a8.a aVar, IntentFilter intentFilter) {
            this.f18713a = intentFilter;
            this.f18714b = aVar;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f18714b);
            sb2.append(" filter=");
            sb2.append(this.f18713a);
            if (this.d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public a(Context context) {
        this.f18706a = context;
        this.f18709e = new HandlerC0216a(context.getMainLooper());
    }

    public static a a(Context context) {
        a aVar;
        synchronized (f18704f) {
            if (f18705g == null) {
                f18705g = new a(context.getApplicationContext());
            }
            aVar = f18705g;
        }
        return aVar;
    }
}
