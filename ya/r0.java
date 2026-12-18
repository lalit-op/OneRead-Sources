package ya;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.google.android.gms.internal.measurement.zzn;
import java.util.concurrent.Callable;
import wb.f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19213c;

    public /* synthetic */ r0(int i10, Object obj, Object obj2) {
        this.f19211a = i10;
        this.f19212b = obj;
        this.f19213c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        SharedPreferences sharedPreferences;
        int i10 = this.f19211a;
        Object obj = this.f19213c;
        Object obj2 = this.f19212b;
        switch (i10) {
            case 0:
                Context context = (Context) obj2;
                Context context2 = (Context) obj;
                boolean z10 = false;
                if (context != null) {
                    x0.a("Attempting to read user agent from Google Play Services.");
                    sharedPreferences = context.getSharedPreferences("admob_user_agent", 0);
                } else {
                    x0.a("Attempting to read user agent from local cache.");
                    sharedPreferences = context2.getSharedPreferences("admob_user_agent", 0);
                    z10 = true;
                }
                String string = sharedPreferences.getString("user_agent", "");
                if (TextUtils.isEmpty(string)) {
                    x0.a("Reading user agent from WebSettings");
                    string = WebSettings.getDefaultUserAgent(context2);
                    if (z10) {
                        sharedPreferences.edit().putString("user_agent", string).apply();
                        x0.a("Persisting user agent.");
                    }
                }
                return string;
            default:
                return new zzn("internal.remoteConfig", new a5.l((f4) obj2, (String) obj));
        }
    }
}
