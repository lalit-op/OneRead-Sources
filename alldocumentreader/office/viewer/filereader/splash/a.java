package alldocumentreader.office.viewer.filereader.splash;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.Animation;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f954c;

    public a(SplashActivity splashActivity, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
        this.f952a = splashActivity;
        this.f953b = objectAnimator;
        this.f954c = objectAnimator2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AnimatorSet.Builder builderPlay;
        SplashActivity splashActivity = this.f952a;
        AppCompatTextView appCompatTextView = splashActivity.d;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        AppCompatTextView appCompatTextView2 = splashActivity.f930e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility(0);
        }
        splashActivity.f935j = new AnimatorSet();
        AnimatorSet animatorSet = splashActivity.f935j;
        if (animatorSet != null && (builderPlay = animatorSet.play(this.f953b)) != null) {
            builderPlay.with(this.f954c);
        }
        AnimatorSet animatorSet2 = splashActivity.f935j;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(splashActivity.f938m);
        }
        AnimatorSet animatorSet3 = splashActivity.f935j;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
