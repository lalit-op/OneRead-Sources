package okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static g f15113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f15114b;

    public static void a(g gVar) {
        if (gVar.f15111f != null || gVar.f15112g != null) {
            throw new IllegalArgumentException();
        }
        if (gVar.d) {
            return;
        }
        synchronized (h.class) {
            long j10 = f15114b + 8192;
            if (j10 > 65536) {
                return;
            }
            f15114b = j10;
            gVar.f15111f = f15113a;
            gVar.f15109c = 0;
            gVar.f15108b = 0;
            f15113a = gVar;
        }
    }

    public static g b() {
        synchronized (h.class) {
            g gVar = f15113a;
            if (gVar == null) {
                return new g();
            }
            f15113a = gVar.f15111f;
            gVar.f15111f = null;
            f15114b -= 8192;
            return gVar;
        }
    }
}
