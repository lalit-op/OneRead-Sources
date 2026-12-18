package o0;

import android.os.FileObserver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.b f14938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<FileObserver> f14939b;

    public b(ArrayList arrayList, n0.b listener) {
        f.f(listener, "listener");
        this.f14938a = listener;
        this.f14939b = new ArrayList<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f14939b.add(new a((File) it.next(), this.f14938a));
        }
    }
}
