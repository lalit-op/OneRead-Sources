package fd;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.l;
import java.util.Arrays;
import qb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11364c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f11367g;

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i10 = k.f15536a;
        l.j("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.f11363b = str;
        this.f11362a = str2;
        this.f11364c = str3;
        this.d = str4;
        this.f11365e = str5;
        this.f11366f = str6;
        this.f11367g = str7;
    }

    public static f a(Context context) {
        h2.c cVar = new h2.c(context);
        String strE = cVar.e("google_app_id");
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        return new f(strE, cVar.e("google_api_key"), cVar.e("firebase_database_url"), cVar.e("ga_trackingId"), cVar.e("gcm_defaultSenderId"), cVar.e("google_storage_bucket"), cVar.e("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return com.google.android.gms.common.internal.k.a(this.f11363b, fVar.f11363b) && com.google.android.gms.common.internal.k.a(this.f11362a, fVar.f11362a) && com.google.android.gms.common.internal.k.a(this.f11364c, fVar.f11364c) && com.google.android.gms.common.internal.k.a(this.d, fVar.d) && com.google.android.gms.common.internal.k.a(this.f11365e, fVar.f11365e) && com.google.android.gms.common.internal.k.a(this.f11366f, fVar.f11366f) && com.google.android.gms.common.internal.k.a(this.f11367g, fVar.f11367g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11363b, this.f11362a, this.f11364c, this.d, this.f11365e, this.f11366f, this.f11367g});
    }

    public final String toString() {
        com.google.android.gms.common.internal.k.a aVar = new com.google.android.gms.common.internal.k.a(this);
        aVar.a(this.f11363b, "applicationId");
        aVar.a(this.f11362a, "apiKey");
        aVar.a(this.f11364c, "databaseUrl");
        aVar.a(this.f11365e, "gcmSenderId");
        aVar.a(this.f11366f, "storageBucket");
        aVar.a(this.f11367g, "projectId");
        return aVar.toString();
    }
}
