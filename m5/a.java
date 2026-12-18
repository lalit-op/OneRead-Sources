package m5;

import android.database.DataSetObservable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataSetObservable f14368a = new DataSetObservable();

    public abstract int a();

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
        }
    }
}
