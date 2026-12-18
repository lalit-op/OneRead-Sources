package rh;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Iterable<Object>, mh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f15897a;

    public i(kotlin.text.b bVar) {
        this.f15897a = bVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return this.f15897a.iterator();
    }
}
