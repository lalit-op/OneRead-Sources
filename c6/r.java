package c6;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f5003a;

    public r(s sVar) {
        this.f5003a = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f5003a.d == null) {
            return;
        }
        q<T> qVar = this.f5003a.d;
        V v10 = qVar.f5001a;
        if (v10 != 0) {
            s.a(this.f5003a, v10);
            return;
        }
        s sVar = this.f5003a;
        Throwable th2 = qVar.f5002b;
        synchronized (sVar) {
            ArrayList arrayList = new ArrayList(sVar.f5006b);
            if (arrayList.isEmpty()) {
                m6.c.f14372a.getClass();
                HashSet hashSet = m6.b.f14371a;
                if (!hashSet.contains("Lottie encountered an error but no failure listener was added:")) {
                    Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added:", th2);
                    hashSet.add("Lottie encountered an error but no failure listener was added:");
                }
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).onResult(th2);
                }
            }
        }
    }
}
