package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import fd.e;
import java.util.Arrays;
import java.util.List;
import ne.d;
import qd.c;
import qd.m;
import se.f;
import td.a;

/* JADX INFO: loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<c<?>> getComponents() {
        c.a aVarA = c.a(FirebaseCrashlytics.class);
        aVarA.f15598a = "fire-cls";
        aVarA.a(m.a(e.class));
        aVarA.a(m.a(d.class));
        aVarA.a(new m(0, 2, a.class));
        aVarA.a(new m(0, 2, jd.a.class));
        aVarA.f15602f = new qd.a(this, 1);
        aVarA.c();
        return Arrays.asList(aVarA.b(), f.a("fire-cls", "18.3.6"));
    }
}
