package rh;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f15896a;

    public h(Iterator it) {
        this.f15896a = it;
    }

    @Override // rh.c
    public final Iterator<Object> iterator() {
        return this.f15896a;
    }
}
