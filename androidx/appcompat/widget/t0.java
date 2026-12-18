package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StarCheckView f2477a;

    public t0(StarCheckView starCheckView) {
        this.f2477a = starCheckView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        StarCheckView starCheckView = this.f2477a;
        StarCheckView.a aVar = starCheckView.f2152k;
        if (aVar != null) {
            ch.a.b bVar = (ch.a.b) aVar;
            ch.a aVar2 = ch.a.this;
            aVar2.getClass();
            if (bVar.f5136a && !aVar2.d) {
                aVar2.a();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bVar.f5137b, CellUtil.ROTATION, 20.0f, -20.0f, 20.0f, -20.0f, 0.0f);
                aVar2.f5134e = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(2000L);
                aVar2.f5134e.addListener(new ch.b(bVar));
                aVar2.f5134e.start();
            }
        }
        starCheckView.f2150i = null;
    }
}
