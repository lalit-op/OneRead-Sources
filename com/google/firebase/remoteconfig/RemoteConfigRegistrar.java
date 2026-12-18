package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import fd.e;
import gd.b;
import hd.a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import qd.c;
import qd.d;
import qd.m;
import qd.r;
import se.f;
import te.i;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static i lambda$getComponents$0(r rVar, d dVar) {
        b bVar;
        Context context = (Context) dVar.a(Context.class);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) dVar.b(rVar);
        e eVar = (e) dVar.a(e.class);
        ne.d dVar2 = (ne.d) dVar.a(ne.d.class);
        a aVar = (a) dVar.a(a.class);
        synchronized (aVar) {
            if (!aVar.f12240a.containsKey("frc")) {
                aVar.f12240a.put("frc", new b(aVar.f12241b));
            }
            bVar = (b) aVar.f12240a.get("frc");
        }
        return new i(context, scheduledExecutorService, eVar, dVar2, bVar, dVar.d(jd.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        r rVar = new r(ld.b.class, ScheduledExecutorService.class);
        c.a aVarA = c.a(i.class);
        aVarA.f15598a = LIBRARY_NAME;
        aVarA.a(m.a(Context.class));
        aVarA.a(new m((r<?>) rVar, 1, 0));
        aVarA.a(m.a(e.class));
        aVarA.a(m.a(ne.d.class));
        aVarA.a(m.a(a.class));
        aVarA.a(new m(0, 1, jd.a.class));
        aVarA.f15602f = new le.d(rVar, 1);
        aVarA.c();
        return Arrays.asList(aVarA.b(), f.a(LIBRARY_NAME, "21.3.0"));
    }
}
