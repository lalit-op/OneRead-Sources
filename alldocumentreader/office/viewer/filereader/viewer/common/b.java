package alldocumentreader.office.viewer.filereader.viewer.common;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import eh.d;
import r.h;
import r.i;
import r.j;
import r.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(ViewGroup viewGroup, int i10, lh.a aVar, int i11) {
        if ((i11 & 2) != 0) {
            i10 = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.actionBarSize);
        }
        ToolbarAnimation$hide$1 toolbarAnimation$hide$1 = (i11 & 4) != 0 ? new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.common.ToolbarAnimation$hide$1
            @Override // lh.a
            public /* bridge */ /* synthetic */ d invoke() {
                invoke2();
                return d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        } : null;
        if ((i11 & 8) != 0) {
            aVar = new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.common.ToolbarAnimation$hide$2
                @Override // lh.a
                public /* bridge */ /* synthetic */ d invoke() {
                    invoke2();
                    return d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }
            };
        }
        fd.b.t("BGkLdw==", "nJhpuz95");
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.addUpdateListener(new h(layoutParams, i10, viewGroup));
        valueAnimatorOfFloat.addListener(new j(viewGroup, toolbarAnimation$hide$1, aVar));
        valueAnimatorOfFloat.start();
    }

    public static void b(ViewGroup viewGroup, int i10, lh.a aVar, int i11) {
        if ((i11 & 2) != 0) {
            i10 = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.actionBarSize);
        }
        ToolbarAnimation$show$1 toolbarAnimation$show$1 = (i11 & 4) != 0 ? new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.common.ToolbarAnimation$show$1
            @Override // lh.a
            public /* bridge */ /* synthetic */ d invoke() {
                invoke2();
                return d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        } : null;
        if ((i11 & 8) != 0) {
            aVar = new lh.a<d>() { // from class: alldocumentreader.office.viewer.filereader.viewer.common.ToolbarAnimation$show$2
                @Override // lh.a
                public /* bridge */ /* synthetic */ d invoke() {
                    invoke2();
                    return d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }
            };
        }
        fd.b.t("BGkLdw==", "1zkE5Lgt");
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.addUpdateListener(new i(layoutParams, i10, viewGroup));
        valueAnimatorOfFloat.addListener(new k(viewGroup, toolbarAnimation$show$1, aVar));
        valueAnimatorOfFloat.start();
    }
}
