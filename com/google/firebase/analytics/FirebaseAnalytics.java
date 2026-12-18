package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.measurement.zzef;
import id.a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import wb.n5;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile FirebaseAnalytics f8387b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzef f8388a;

    public FirebaseAnalytics(zzef zzefVar) {
        l.h(zzefVar);
        this.f8388a = zzefVar;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f8387b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f8387b == null) {
                    f8387b = new FirebaseAnalytics(zzef.zzg(context, null, null, null, null));
                }
            }
        }
        return f8387b;
    }

    @Keep
    public static n5 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        zzef zzefVarZzg = zzef.zzg(context, null, null, null, bundle);
        if (zzefVarZzg == null) {
            return null;
        }
        return new a(zzefVarZzg);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) j.b(com.google.firebase.installations.a.e().getId(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e4) {
            throw new IllegalStateException(e4);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f8388a.zzH(activity, str, str2);
    }
}
