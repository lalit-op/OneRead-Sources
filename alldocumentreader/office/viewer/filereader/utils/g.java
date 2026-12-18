package alldocumentreader.office.viewer.filereader.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animator[] f1040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Queue f1041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Animator f1042c;
    public final /* synthetic */ h d;

    public g(h hVar, Animator[] animatorArr, LinkedBlockingQueue linkedBlockingQueue, Animator animator) {
        this.d = hVar;
        this.f1040a = animatorArr;
        this.f1041b = linkedBlockingQueue;
        this.f1042c = animator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.d.getClass();
        Animator[] animatorArr = this.f1040a;
        if (animatorArr != null && animatorArr.length > 0) {
            for (Animator animator2 : animatorArr) {
                animator2.setTarget(null);
            }
            Queue queue = this.f1041b;
            if (!queue.offer(animatorArr)) {
                Log.i("ListAnimPool", "recycle fail size " + queue.size());
            }
        }
        this.f1042c.removeAllListeners();
    }
}
