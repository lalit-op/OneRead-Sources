package alldocumentreader.office.viewer.filereader.viewer.common;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import eh.d;
import kotlin.jvm.internal.f;
import r.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(int i10, View view) {
        f.f(view, fd.b.t("BGkLdw==", "qv8l15Cg"));
        HeightAnimation$hide$1 heightAnimation$hide$1 = new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.common.HeightAnimation$hide$1
            @Override // lh.a
            public /* bridge */ /* synthetic */ d invoke() {
                invoke2();
                return d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        };
        fd.b.t("BGkLdw==", "W0tNo1Ql");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.addUpdateListener(new r.d(view, i10, layoutParams));
        valueAnimatorOfFloat.addListener(new r.f(view, heightAnimation$hide$1));
        valueAnimatorOfFloat.start();
    }

    public static void b(final int i10, final View view) {
        f.f(view, fd.b.t("BGkLdw==", "jCUfEPB0"));
        HeightAnimation$show$1 heightAnimation$show$1 = new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.common.HeightAnimation$show$1
            @Override // lh.a
            public /* bridge */ /* synthetic */ d invoke() {
                invoke2();
                return d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        };
        fd.b.t("Amk8dw==", "9jtY9dbp");
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                String strT = fd.b.t("QHYkZXc=", "PfdwgOid");
                View view2 = view;
                kotlin.jvm.internal.f.f(view2, strT);
                kotlin.jvm.internal.f.f(valueAnimator, fd.b.t("BW4kbQV0JG9u", "AOfsxQiP"));
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uGG5+bgRsLiAGeR5lRWs1dDxpFi4VbAdhdA==", "wSqBZpAk"));
                }
                float fFloatValue = ((Float) animatedValue).floatValue();
                int i11 = (int) (i10 * fFloatValue);
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                layoutParams2.height = i11;
                view2.setLayoutParams(layoutParams2);
                view2.setAlpha(fFloatValue);
            }
        });
        valueAnimatorOfFloat.addListener(new g(view, heightAnimation$show$1));
        valueAnimatorOfFloat.start();
    }
}
