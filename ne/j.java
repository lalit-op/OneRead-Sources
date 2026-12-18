package ne;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f14887b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f14888c = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static j d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rb.a f14889a;

    public j(rb.a aVar) {
        this.f14889a = aVar;
    }

    public final boolean a(com.google.firebase.installations.local.a aVar) {
        if (TextUtils.isEmpty(aVar.d)) {
            return true;
        }
        long j10 = aVar.f8501f + aVar.f8502g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f14889a.getClass();
        return j10 < timeUnit.toSeconds(System.currentTimeMillis()) + f14887b;
    }
}
