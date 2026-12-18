package rh;

import java.util.Iterator;
import lh.p;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f15895a;

    public g(p pVar) {
        this.f15895a = pVar;
    }

    @Override // rh.c
    public final Iterator<Object> iterator() {
        p block = this.f15895a;
        kotlin.jvm.internal.f.f(block, "block");
        d dVar = new d();
        dVar.f15894c = a0.a.r(block, dVar, dVar);
        return dVar;
    }
}
