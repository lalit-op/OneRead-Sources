package td;

import android.content.Context;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f16304b = null;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f16305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f16306b;

        public a(c cVar) {
            boolean z10;
            String strD;
            int iF = CommonUtils.f(cVar.f16303a, "com.google.firebase.crashlytics.unity_version", "string");
            Context context = cVar.f16303a;
            if (iF != 0) {
                this.f16305a = "Unity";
                String string = context.getResources().getString(iF);
                this.f16306b = string;
                strD = a.a.d("Unity Editor version is: ", string);
                if (!Log.isLoggable("FirebaseCrashlytics", 2)) {
                    return;
                }
            } else {
                if (context.getAssets() == null) {
                    z10 = false;
                } else {
                    try {
                        InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        z10 = true;
                    } catch (IOException unused) {
                        z10 = false;
                    }
                }
                if (!z10) {
                    this.f16305a = null;
                    this.f16306b = null;
                    return;
                } else {
                    this.f16305a = "Flutter";
                    this.f16306b = null;
                    if (!Log.isLoggable("FirebaseCrashlytics", 2)) {
                        return;
                    } else {
                        strD = "Development platform is: Flutter";
                    }
                }
            }
            Log.v("FirebaseCrashlytics", strD, null);
        }
    }

    public c(Context context) {
        this.f16303a = context;
    }
}
