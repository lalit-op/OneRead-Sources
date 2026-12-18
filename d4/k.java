package d4;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10197a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f10200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f10201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f10202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10203h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f10205j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bundle f10207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f10208m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f10209n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Notification f10210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Deprecated
    public final ArrayList<String> f10211p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<i> f10198b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<p> f10199c = new ArrayList<>();
    public final ArrayList<i> d = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10204i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10206k = false;

    public k(Context context, String str) {
        Notification notification = new Notification();
        this.f10210o = notification;
        this.f10197a = context;
        this.f10208m = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f10203h = 0;
        this.f10211p = new ArrayList<>();
        this.f10209n = true;
    }

    public static CharSequence b(String str) {
        return (str != null && str.length() > 5120) ? str.subSequence(0, 5120) : str;
    }

    public final Notification a() {
        Bundle bundle;
        m mVar = new m(this);
        k kVar = mVar.f10214b;
        l lVar = kVar.f10205j;
        Notification.Builder builder = mVar.f10213a;
        if (lVar != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(((j) lVar).f10196b);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26 && i10 < 24) {
            builder.setExtras(mVar.f10215c);
        }
        Notification notificationBuild = builder.build();
        if (lVar != null) {
            kVar.f10205j.getClass();
        }
        if (lVar != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return notificationBuild;
    }

    public final void c(j jVar) {
        if (this.f10205j != jVar) {
            this.f10205j = jVar;
            if (jVar.f10212a != this) {
                jVar.f10212a = this;
                c(jVar);
            }
        }
    }
}
