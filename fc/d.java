package fc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f11320a;

    public d(BottomAppBar bottomAppBar) {
        this.f11320a = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.f11320a;
        bottomAppBar.f7478o0.onAnimationStart(animator);
        FloatingActionButton floatingActionButtonV = bottomAppBar.v();
        if (floatingActionButtonV != null) {
            floatingActionButtonV.setTranslationX(bottomAppBar.getFabTranslationX());
        }
    }
}
