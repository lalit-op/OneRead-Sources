package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Arrays;
import java.util.List;
import qd.m;
import qd.s;

/* JADX INFO: loaded from: classes2.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    public static c a(CrashlyticsNdkRegistrar crashlyticsNdkRegistrar, s sVar) {
        crashlyticsNdkRegistrar.getClass();
        Context context = (Context) sVar.a(Context.class);
        return new c(new a(context, new JniNativeApi(context), new be.d(context)), !(CommonUtils.f(context, "com.google.firebase.crashlytics.unity_version", "string") != 0));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<qd.c<?>> getComponents() {
        qd.c.a aVarA = qd.c.a(td.a.class);
        aVarA.f15598a = "fire-cls-ndk";
        aVarA.a(m.a(Context.class));
        aVarA.f15602f = new qd.a(this, 2);
        aVarA.c();
        return Arrays.asList(aVarA.b(), se.f.a("fire-cls-ndk", "18.3.6"));
    }
}
