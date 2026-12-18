package com.google.android.gms.measurement;

import a0.a;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ub.b;
import ub.c;
import wb.l4;
import wb.n5;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile AppMeasurement f7382b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f7383a;

    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @Keep
        public String mExpiredEventName;

        @Keep
        public Bundle mExpiredEventParams;

        @Keep
        public String mName;

        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @Keep
        public String mTimedOutEventName;

        @Keep
        public Bundle mTimedOutEventParams;

        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @Keep
        public String mTriggeredEventName;

        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(Bundle bundle) {
            l.h(bundle);
            this.mAppId = (String) a.S(bundle, "app_id", String.class, null);
            this.mOrigin = (String) a.S(bundle, "origin", String.class, null);
            this.mName = (String) a.S(bundle, "name", String.class, null);
            this.mValue = a.S(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) a.S(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) a.S(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) a.S(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) a.S(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) a.S(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) a.S(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) a.S(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) a.S(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) a.S(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) a.S(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) a.S(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) a.S(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(l4 l4Var) {
        this.f7383a = new ub.a(l4Var);
    }

    public AppMeasurement(n5 n5Var) {
        this.f7383a = new b(n5Var);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f7382b == null) {
            synchronized (AppMeasurement.class) {
                if (f7382b == null) {
                    n5 n5Var = (n5) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (n5Var != null) {
                        f7382b = new AppMeasurement(n5Var);
                    } else {
                        f7382b = new AppMeasurement(l4.o(context, new zzcl(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return f7382b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.f7383a.zzp(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f7383a.b(bundle, str, str2);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.f7383a.zzr(str);
    }

    @Keep
    public long generateEventId() {
        return this.f7383a.zzb();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f7383a.zzh();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listA = this.f7383a.a(str, str2);
        ArrayList arrayList = new ArrayList(listA == null ? 0 : listA.size());
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.f7383a.zzi();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.f7383a.zzj();
    }

    @Keep
    public String getGmpAppId() {
        return this.f7383a.zzk();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.f7383a.zza(str);
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z10) {
        return this.f7383a.c(str, str2, z10);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f7383a.e(bundle, str, str2);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        l.h(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            a.U(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        this.f7383a.d(bundle);
    }
}
