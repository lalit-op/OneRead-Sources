package v6;

import a.m;
import android.content.Context;
import android.os.Bundle;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import com.google.firebase.analytics.FirebaseAnalytics;
import fd.b;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17008b = b.t("B28jdAFuOV9EeT1l", "ZwuzgXKE");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f17009c = b.t("BXQfbQVpZA==", "7rlzZ1l6");
    public static Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static FirebaseAnalytics f17010e;

    static {
        b.t("DXQobTtjLHRVZyJyeQ==", "CDncFtoy");
        b.t("EmEhdWU=", "JcsXzwII");
        f17007a = new a();
    }

    public static void a(String str, String str2, String str3) {
        StringBuilder sb2;
        String str4;
        String str5;
        b.t("EW8AdABuLlQpcGU=", "0bPQn6Hm");
        f.f(str2, b.t("DXQobS1k", "oEjkgnoM"));
        f.f(str3, b.t("MHQUbTZhRmVXbzh5", "ibYqu2m2"));
        if (f17010e == null || m.x) {
            Context context = d;
            if (context != null) {
                LogFileHelper.e(context, str + ' ' + str2);
            }
            sb2 = new StringBuilder();
            str4 = "Km85TAtnCHZVbjkgaSA=";
            str5 = "KknnwxUo";
        } else {
            Bundle bundle = new Bundle();
            bundle.putString(f17008b, str);
            bundle.putString(f17009c, str2);
            FirebaseAnalytics firebaseAnalytics = f17010e;
            if (firebaseAnalytics != null) {
                firebaseAnalytics.f8388a.zzy(b.t("AWUCZQZ0BWM/bgxlPXQ=", "w0yjxxUd"), bundle);
            }
            sb2 = new StringBuilder();
            str4 = "KG8qRRJlI3QQPSA=";
            str5 = "RVPvu26Q";
        }
        sb2.append(b.t(str4, str5));
        sb2.append(str);
        sb2.append(' ');
        sb2.append(str2);
        a0.a.v(sb2.toString());
    }
}
