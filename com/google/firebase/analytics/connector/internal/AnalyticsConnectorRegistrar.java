package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.measurement.zzef;
import com.google.firebase.components.ComponentRegistrar;
import fd.e;
import java.util.Arrays;
import java.util.List;
import jd.a;
import jd.c;
import qd.d;
import qd.m;
import se.f;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static a lambda$getComponents$0(d dVar) {
        e eVar = (e) dVar.a(e.class);
        Context context = (Context) dVar.a(Context.class);
        ke.d dVar2 = (ke.d) dVar.a(ke.d.class);
        l.h(eVar);
        l.h(context);
        l.h(dVar2);
        l.h(context.getApplicationContext());
        if (c.f13166c == null) {
            synchronized (c.class) {
                if (c.f13166c == null) {
                    Bundle bundle = new Bundle(1);
                    eVar.a();
                    if ("[DEFAULT]".equals(eVar.f11352b)) {
                        dVar2.a();
                        bundle.putBoolean("dataCollectionDefaultEnabled", eVar.g());
                    }
                    c.f13166c = new c(zzef.zzg(context, null, null, null, bundle).zzd());
                }
            }
        }
        return c.f13166c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<qd.c<?>> getComponents() {
        qd.c.a aVarA = qd.c.a(a.class);
        aVarA.a(m.a(e.class));
        aVarA.a(m.a(Context.class));
        aVarA.a(m.a(ke.d.class));
        aVarA.f15602f = a.m.f30m;
        aVarA.c();
        return Arrays.asList(aVarA.b(), f.a("fire-analytics", "21.2.2"));
    }
}
