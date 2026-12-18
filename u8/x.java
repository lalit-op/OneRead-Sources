package u8;

import android.media.metrics.LogSessionId;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16519a;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f16520b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f16521a;

        static {
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
        }

        public a(LogSessionId logSessionId) {
            this.f16521a = logSessionId;
        }
    }

    static {
        if (z.f13456a < 31) {
            new x();
        } else {
            int i10 = a.f16520b;
        }
    }

    public x() {
        this(null);
        ka.a.e(z.f13456a < 31);
    }

    public x(a aVar) {
        this.f16519a = aVar;
    }
}
