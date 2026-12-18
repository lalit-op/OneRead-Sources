package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f4054b;

    public c(k kVar, ArrayList arrayList) {
        this.f4054b = kVar;
        this.f4053a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f4053a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f4054b;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f4082m.remove(arrayList);
                return;
            }
            k.b bVar = (k.b) it.next();
            RecyclerView.d0 d0Var = bVar.f4093a;
            kVar.getClass();
            View view = d0Var.itemView;
            int i10 = bVar.d - bVar.f4094b;
            int i11 = bVar.f4096e - bVar.f4095c;
            if (i10 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i11 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f4085p.add(d0Var);
            viewPropertyAnimatorAnimate.setDuration(kVar.f3958e).setListener(new h(kVar, d0Var, i10, view, i11, viewPropertyAnimatorAnimate)).start();
        }
    }
}
