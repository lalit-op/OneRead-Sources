package va;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.internal.ads.zzbza;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TreeMap f17147c = new TreeMap();
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17149f;

    public o(Context context, String str) {
        String strConcat;
        this.f17145a = context.getApplicationContext();
        this.f17146b = str;
        String packageName = context.getPackageName();
        try {
            strConcat = packageName + "-" + rb.c.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e4) {
            zzbza.zzh("Unable to get package version name for reporting", e4);
            strConcat = String.valueOf(packageName).concat("-missing");
        }
        this.f17149f = strConcat;
    }
}
