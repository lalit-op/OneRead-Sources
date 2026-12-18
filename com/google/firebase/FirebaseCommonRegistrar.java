package com.google.firebase;

import a5.a;
import android.content.Context;
import android.os.Build;
import com.google.android.exoplayer2.a0;
import com.google.firebase.components.ComponentRegistrar;
import h8.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import le.e;
import le.f;
import le.h;
import qd.c;
import qd.m;
import qd.r;
import se.d;
import se.g;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<c<?>> getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        c.a aVarA = c.a(g.class);
        aVarA.a(new m(2, 0, d.class));
        aVarA.f15602f = new a(1);
        arrayList.add(aVarA.b());
        r rVar = new r(ld.a.class, Executor.class);
        c.a aVar = new c.a(e.class, new Class[]{le.g.class, h.class});
        aVar.a(m.a(Context.class));
        aVar.a(m.a(fd.e.class));
        aVar.a(new m(2, 0, f.class));
        aVar.a(new m(1, 1, g.class));
        aVar.a(new m((r<?>) rVar, 1, 0));
        aVar.f15602f = new le.d(rVar, 0);
        arrayList.add(aVar.b());
        arrayList.add(se.f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(se.f.a("fire-core", "20.3.2"));
        arrayList.add(se.f.a("device-name", a(Build.PRODUCT)));
        arrayList.add(se.f.a("device-model", a(Build.DEVICE)));
        arrayList.add(se.f.a("device-brand", a(Build.BRAND)));
        arrayList.add(se.f.b("android-target-sdk", new n4.m(19)));
        arrayList.add(se.f.b("android-min-sdk", new a5.c(8)));
        arrayList.add(se.f.b("android-platform", new b(13)));
        arrayList.add(se.f.b("android-installer", new a0(11)));
        try {
            string = eh.b.f10771e.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(se.f.a("kotlin", string));
        }
        return arrayList;
    }
}
