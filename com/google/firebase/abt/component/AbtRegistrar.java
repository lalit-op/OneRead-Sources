package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import hd.a;
import java.util.Arrays;
import java.util.List;
import qd.c;
import qd.d;
import qd.m;
import se.f;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a lambda$getComponents$0(d dVar) {
        return new a((Context) dVar.a(Context.class), dVar.d(jd.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        c.a aVarA = c.a(a.class);
        aVarA.f15598a = LIBRARY_NAME;
        aVarA.a(m.a(Context.class));
        aVarA.a(new m(0, 1, jd.a.class));
        aVarA.f15602f = new a5.a(0);
        return Arrays.asList(aVarA.b(), f.a(LIBRARY_NAME, "21.1.1"));
    }
}
