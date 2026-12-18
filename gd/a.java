package gd;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f11627g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SimpleDateFormat f11628h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11631c;
    public final Date d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11633f;

    public a(String str, String str2, String str3, Date date, long j10, long j11) {
        this.f11629a = str;
        this.f11630b = str2;
        this.f11631c = str3;
        this.d = date;
        this.f11632e = j10;
        this.f11633f = j11;
    }

    public final jd.a.b a(String str) {
        jd.a.b bVar = new jd.a.b();
        bVar.f13152a = str;
        bVar.f13163m = this.d.getTime();
        bVar.f13153b = this.f11629a;
        bVar.f13154c = this.f11630b;
        String str2 = this.f11631c;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        bVar.d = str2;
        bVar.f13155e = this.f11632e;
        bVar.f13160j = this.f11633f;
        return bVar;
    }
}
