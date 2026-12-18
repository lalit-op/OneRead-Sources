package d4;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f10217a;

    static {
        new HashSet();
    }

    public o(Context context) {
        this.f10217a = (NotificationManager) context.getSystemService("notification");
    }
}
