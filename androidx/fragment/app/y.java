package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3841c;
    public final /* synthetic */ ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3842e;

    public y(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f3839a = i10;
        this.f3840b = arrayList;
        this.f3841c = arrayList2;
        this.d = arrayList3;
        this.f3842e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 0; i10 < this.f3839a; i10++) {
            View view = (View) this.f3840b.get(i10);
            String str = (String) this.f3841c.get(i10);
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.h.v(view, str);
            n4.n.h.v((View) this.d.get(i10), (String) this.f3842e.get(i10));
        }
    }
}
