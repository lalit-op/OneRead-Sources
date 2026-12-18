package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f4058b;

    public e(k kVar, ArrayList arrayList) {
        this.f4058b = kVar;
        this.f4057a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f4057a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.f4058b;
            if (!zHasNext) {
                arrayList.clear();
                kVar.f4081l.remove(arrayList);
                return;
            }
            RecyclerView.d0 d0Var = (RecyclerView.d0) it.next();
            kVar.getClass();
            View view = d0Var.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f4084o.add(d0Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(kVar.f3957c).setListener(new g(view, viewPropertyAnimatorAnimate, kVar, d0Var)).start();
        }
    }
}
