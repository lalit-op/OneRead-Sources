package pc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtendedFloatingActionButton f15336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Animator.AnimatorListener> f15337c = new ArrayList<>();
    public final k2.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bc.g f15338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bc.g f15339f;

    public a(ExtendedFloatingActionButton extendedFloatingActionButton, k2.c cVar) {
        this.f15336b = extendedFloatingActionButton;
        this.f15335a = extendedFloatingActionButton.getContext();
        this.d = cVar;
    }

    @Override // pc.g
    public void b() {
        this.d.f13208a = null;
    }

    @Override // pc.g
    public AnimatorSet g() {
        bc.g gVar = this.f15339f;
        if (gVar == null) {
            if (this.f15338e == null) {
                this.f15338e = bc.g.b(this.f15335a, c());
            }
            gVar = this.f15338e;
            gVar.getClass();
        }
        return h(gVar);
    }

    public final AnimatorSet h(bc.g gVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = gVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f15336b;
        if (zG) {
            arrayList.add(gVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (gVar.g("scale")) {
            arrayList.add(gVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(gVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (gVar.g("width")) {
            arrayList.add(gVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.x));
        }
        if (gVar.g("height")) {
            arrayList.add(gVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.f7755y));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        fd.b.S(animatorSet, arrayList);
        return animatorSet;
    }
}
