package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3797a;

    public r(ArrayList arrayList) {
        this.f3797a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.i(this.f3797a, 4);
    }
}
