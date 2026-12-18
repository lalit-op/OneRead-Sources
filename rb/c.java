package rb;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f15851b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f15852a = null;

    public static b a(Context context) {
        b bVar;
        c cVar = f15851b;
        synchronized (cVar) {
            if (cVar.f15852a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cVar.f15852a = new b(context);
            }
            bVar = cVar.f15852a;
        }
        return bVar;
    }
}
