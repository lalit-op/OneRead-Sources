package qc;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j5.o;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends j5.h {

    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f15578a;

        public a(TextView textView) {
            this.f15578a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TextView textView = this.f15578a;
            textView.setScaleX(fFloatValue);
            textView.setScaleY(fFloatValue);
        }
    }

    @Override // j5.h
    public final void d(o oVar) {
        View view = oVar.f12825b;
        if (view instanceof TextView) {
            oVar.f12824a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // j5.h
    public final void g(o oVar) {
        View view = oVar.f12825b;
        if (view instanceof TextView) {
            oVar.f12824a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // j5.h
    public final Animator k(ViewGroup viewGroup, o oVar, o oVar2) {
        if (oVar == null || oVar2 == null || !(oVar.f12825b instanceof TextView)) {
            return null;
        }
        View view = oVar2.f12825b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = oVar.f12824a;
        HashMap map2 = oVar2.f12824a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
