package pa;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends za.a {
    public static void load(Context context, String str, a aVar, c cVar) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null.");
        }
        if (str == null) {
            throw new NullPointerException("AdUnitId cannot be null.");
        }
        throw new NullPointerException("AdManagerAdRequest cannot be null.");
    }

    public abstract d getAppEventListener();

    public abstract void setAppEventListener(d dVar);
}
