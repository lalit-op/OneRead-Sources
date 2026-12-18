package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.SequentialExecutor;
import fd.e;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import ld.b;
import le.f;
import le.g;
import ne.d;
import qd.c;
import qd.m;
import qd.r;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static d lambda$getComponents$0(qd.d dVar) {
        return new a((e) dVar.a(e.class), dVar.d(g.class), (ExecutorService) dVar.b(new r(ld.a.class, ExecutorService.class)), new SequentialExecutor((Executor) dVar.b(new r(b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        c.a aVarA = c.a(d.class);
        aVarA.f15598a = LIBRARY_NAME;
        aVarA.a(m.a(e.class));
        aVarA.a(new m(0, 1, g.class));
        aVarA.a(new m((r<?>) new r(ld.a.class, ExecutorService.class), 1, 0));
        aVarA.a(new m((r<?>) new r(b.class, Executor.class), 1, 0));
        aVarA.f15602f = new h8.b(1);
        fd.b bVar = new fd.b();
        c.a aVarA2 = c.a(f.class);
        aVarA2.f15601e = 1;
        aVarA2.f15602f = new qd.a(bVar, 0);
        return Arrays.asList(aVarA.b(), aVarA2.b(), se.f.a(LIBRARY_NAME, "17.1.3"));
    }
}
