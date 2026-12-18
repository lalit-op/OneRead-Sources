package com.google.common.collect;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends AbstractIterator<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator<Object> f8351c;
    public final /* synthetic */ d0 d;

    public c0(d0 d0Var) {
        this.d = d0Var;
        this.f8351c = d0Var.f8356a.iterator();
    }

    @Override // com.google.common.collect.AbstractIterator
    @CheckForNull
    public final Object a() {
        Object next;
        do {
            Iterator<Object> it = this.f8351c;
            if (!it.hasNext()) {
                this.f8177a = AbstractIterator.State.DONE;
                return null;
            }
            next = it.next();
        } while (!this.d.f8357b.contains(next));
        return next;
    }
}
