package x8;

import android.media.DeniedByServerException;
import android.media.NotProvisionedException;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean a(Throwable th2) {
        return th2 instanceof DeniedByServerException;
    }

    public static boolean b(Throwable th2) {
        return th2 instanceof NotProvisionedException;
    }
}
