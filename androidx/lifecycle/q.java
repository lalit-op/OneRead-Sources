package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, o> f3892a = new HashMap<>();

    public final void a() {
        for (o oVar : this.f3892a.values()) {
            HashMap map = oVar.f3891a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : oVar.f3891a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e4) {
                                throw new RuntimeException(e4);
                            }
                        }
                    }
                }
            }
            oVar.a();
        }
        this.f3892a.clear();
    }
}
