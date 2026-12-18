package mb;

import android.os.Looper;
import com.google.android.gms.internal.common.zzi;

/* JADX INFO: loaded from: classes.dex */
public final class g<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile L f14506a;

    public static final class a<L> {
        public a() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            System.identityHashCode(null);
            throw null;
        }
    }

    public g(Looper looper, L l10, String str) {
        new zzi(looper);
        if (l10 == null) {
            throw new NullPointerException("Listener must not be null");
        }
        this.f14506a = l10;
        com.google.android.gms.common.internal.l.e(str);
    }
}
