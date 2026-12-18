package alldocumentreader.office.viewer.filereader.pages.list;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f794i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f792g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f793h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0009a f795j = new C0009a();

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.list.a$a, reason: collision with other inner class name */
    public static final class C0009a extends RecyclerView.t {
        public C0009a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            kotlin.jvm.internal.f.f(recyclerView, fd.b.t("AGUNeQZsP3IGaR13", "xNkw40oN"));
            a.this.f792g = i11 <= 0;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void b() {
        this.f792g = true;
        notifyDataSetChanged();
        this.f793h.post(new defpackage.a(this, 3));
    }

    public final void c(int i10) {
        this.f792g = true;
        notifyItemChanged(i10);
        this.f793h.post(new h.j(this, 1));
    }

    public final void d(RecyclerView recyclerView) {
        kotlin.jvm.internal.f.f(recyclerView, fd.b.t("HmVbeS1sN3JmaS93", "VWl8NRUH"));
        this.f794i = recyclerView;
        recyclerView.addOnScrollListener(this.f795j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onViewAttachedToWindow(RecyclerView.d0 d0Var) {
        StringBuilder sb2;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "VcwcsNJ5"));
        super.onViewAttachedToWindow(d0Var);
        if (this.f792g) {
            return;
        }
        alldocumentreader.office.viewer.filereader.utils.h hVar = alldocumentreader.office.viewer.filereader.utils.h.b.f1045a;
        View view = d0Var.itemView;
        LinkedBlockingQueue<Animator[]> linkedBlockingQueue = hVar.f1043a;
        Animator[] animatorArrPoll = linkedBlockingQueue.poll();
        if (animatorArrPoll == null) {
            hVar.f1044b.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, fd.b.t("NWwHaGE=", "tiTwv9LX"), 0.6f, 1.0f);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, fd.b.t("AWMPbABY", "JlVukatc"), 0.9f, 1.0f);
            objectAnimatorOfFloat2.setDuration(200L);
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, fd.b.t("F2MsbAFZ", "kVecC18A"), 0.9f, 1.0f);
            objectAnimatorOfFloat3.setDuration(200L);
            objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
            animatorArrPoll = new Animator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3};
            sb2 = new StringBuilder("new default size ");
        } else {
            for (Animator animator : animatorArrPoll) {
                animator.setTarget(view);
            }
            sb2 = new StringBuilder("use cache size ");
        }
        sb2.append(linkedBlockingQueue.size());
        Log.i("ListAnimPool", sb2.toString());
        Animator animator2 = null;
        for (Animator animator3 : animatorArrPoll) {
            if ((animator2 == null ? 0L : animator2.getDuration()) < animator3.getDuration()) {
                animator2 = animator3;
            }
        }
        if (animator2 != null) {
            animator2.addListener(new alldocumentreader.office.viewer.filereader.utils.g(hVar, animatorArrPoll, linkedBlockingQueue, animator2));
        }
        fd.b.t("FWUaSQtzLmE+Yx0oei4PZUdEV2YidSF0c244bTh0WnIBKAZvCWQ/cn5pDGU+VgFlRCk=", "2QY50t97");
        for (Animator animator4 : animatorArrPoll) {
            animator4.start();
        }
    }
}
