package com.google.common.collect;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends AbstractIterator<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterator f8369c;
    public final /* synthetic */ com.google.common.base.g d;

    public n(Iterator it, com.google.common.base.g gVar) {
        this.f8369c = it;
        this.d = gVar;
    }

    @Override // com.google.common.collect.AbstractIterator
    @CheckForNull
    public final Object a() {
        Object next;
        do {
            Iterator it = this.f8369c;
            if (!it.hasNext()) {
                this.f8177a = AbstractIterator.State.DONE;
                return null;
            }
            next = it.next();
        } while (!this.d.apply(next));
        return next;
    }
}
