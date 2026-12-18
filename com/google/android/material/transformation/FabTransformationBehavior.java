package com.google.android.material.transformation;

import a.i;
import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bc.d;
import bc.g;
import bc.h;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f8133c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f8134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f8135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8137h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f8138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f8139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f8140c;

        public a(boolean z10, View view, View view2) {
            this.f8138a = z10;
            this.f8139b = view;
            this.f8140c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f8138a) {
                return;
            }
            this.f8139b.setVisibility(4);
            View view = this.f8140c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f8138a) {
                this.f8139b.setVisibility(0);
                View view = this.f8140c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f8141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f8142b;
    }

    public FabTransformationBehavior() {
        this.f8133c = new Rect();
        this.d = new RectF();
        this.f8134e = new RectF();
        this.f8135f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8133c = new Rect();
        this.d = new RectF();
        this.f8134e = new RectF();
        this.f8135f = new int[2];
    }

    public static Pair u(float f10, float f11, boolean z10, b bVar) {
        h hVarF;
        g gVar;
        String str;
        if (f10 == 0.0f || f11 == 0.0f) {
            hVarF = bVar.f8141a.f("translationXLinear");
            gVar = bVar.f8141a;
            str = "translationYLinear";
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            hVarF = bVar.f8141a.f("translationXCurveDownwards");
            gVar = bVar.f8141a;
            str = "translationYCurveDownwards";
        } else {
            hVarF = bVar.f8141a.f("translationXCurveUpwards");
            gVar = bVar.f8141a;
            str = "translationYCurveUpwards";
        }
        return new Pair(hVarF, gVar.f(str));
    }

    public static float x(b bVar, h hVar, float f10) {
        long j10 = hVar.f4772a;
        h hVarF = bVar.f8141a.f("expansion");
        float interpolation = hVar.b().getInterpolation((((hVarF.f4772a + hVarF.f4773b) + 17) - j10) / hVar.f4773b);
        LinearInterpolator linearInterpolator = bc.a.f4759a;
        return i.b(0.0f, f10, interpolation, f10);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean b(View view, View view2) {
        int expandedComponentIdHint;
        if (view.getVisibility() != 8) {
            return (view2 instanceof FloatingActionButton) && ((expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint()) == 0 || expandedComponentIdHint == view.getId());
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        if (fVar.f3538h == 0) {
            fVar.f3538h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:96:0x036a  */
    /* JADX WARN: Code duplicated, block: B:98:0x036f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet t(View view, View view2, boolean z10, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        b bVar;
        AnimatorSet animatorSetA;
        ArrayList arrayList2;
        boolean z12;
        ObjectAnimator objectAnimatorOfInt;
        b bVar2;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarZ = z(view2.getContext(), z10);
        if (z10) {
            this.f8136g = view.getTranslationX();
            this.f8137h = view.getTranslationY();
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        float fI = n.h.i(view2) - n.h.i(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        bVarZ.f8141a.f("elevation").a(objectAnimatorOfFloat);
        arrayList3.add(objectAnimatorOfFloat);
        RectF rectF = this.d;
        float fV = v(view, view2, bVarZ.f8142b);
        float fW = w(view, view2, bVarZ.f8142b);
        Pair pairU = u(fV, fW, z10, bVarZ);
        h hVar = (h) pairU.first;
        h hVar2 = (h) pairU.second;
        RectF rectF2 = this.f8134e;
        Rect rect = this.f8133c;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fV);
                view2.setTranslationY(-fW);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fX = x(bVarZ, hVar, -fV);
            float fX2 = x(bVarZ, hVar2, -fW);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            y(view2, rectF2);
            rectF2.offset(fX, fX2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fV);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fW);
        }
        hVar.a(objectAnimatorOfFloat2);
        hVar2.a(objectAnimatorOfFloat3);
        arrayList3.add(objectAnimatorOfFloat2);
        arrayList3.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fV2 = v(view, view2, bVarZ.f8142b);
        float fW2 = w(view, view2, bVarZ.f8142b);
        Pair pairU2 = u(fV2, fW2, z10, bVarZ);
        h hVar3 = (h) pairU2.first;
        h hVar4 = (h) pairU2.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        fArr[0] = z10 ? fV2 : this.f8136g;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        fArr2[0] = z10 ? fW2 : this.f8137h;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar3.a(objectAnimatorOfFloat7);
        hVar4.a(objectAnimatorOfFloat8);
        arrayList3.add(objectAnimatorOfFloat7);
        arrayList3.add(objectAnimatorOfFloat8);
        boolean z13 = view2 instanceof com.google.android.material.circularreveal.c;
        if (z13 && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                fHeight = fHeight;
                arrayList = arrayList4;
            } else {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(FunctionEval.FunctionID.EXTERNAL_FUNC);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.f4765a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.f4765a, FunctionEval.FunctionID.EXTERNAL_FUNC);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(view2));
                bVarZ.f8141a.f("iconFade").a(objectAnimatorOfInt2);
                arrayList3.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(cVar, drawable);
                arrayList = arrayList4;
                arrayList.add(bVar3);
            }
        } else {
            fHeight = fHeight;
            arrayList = arrayList4;
        }
        if (z13) {
            com.google.android.material.circularreveal.c cVar2 = (com.google.android.material.circularreveal.c) view2;
            m mVar = bVarZ.f8142b;
            y(view, rectF);
            rectF.offset(this.f8136g, this.f8137h);
            y(view2, rectF2);
            rectF2.offset(-v(view, view2, mVar), 0.0f);
            float fCenterX = rectF.centerX() - rectF2.left;
            m mVar2 = bVarZ.f8142b;
            y(view, rectF);
            rectF.offset(this.f8136g, this.f8137h);
            y(view2, rectF2);
            rectF2.offset(0.0f, -w(view, view2, mVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (n.f.c(floatingActionButton)) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.k(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            h hVarF = bVarZ.f8141a.f("expansion");
            if (z10) {
                if (!z11) {
                    cVar2.setRevealInfo(new com.google.android.material.circularreveal.c.d(fCenterX, fCenterY, fWidth2));
                }
                if (z11) {
                    fWidth2 = cVar2.getRevealInfo().f7687c;
                }
                animatorSetA = com.google.android.material.circularreveal.a.a(cVar2, fCenterX, fCenterY, fd.b.u(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetA.addListener(new c(cVar2));
                long j10 = hVarF.f4772a;
                int i10 = (int) fCenterX;
                int i11 = (int) fCenterY;
                if (j10 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i10, i11, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j10);
                    arrayList3.add(animatorCreateCircularReveal);
                }
                bVar = bVarZ;
            } else {
                float f10 = cVar2.getRevealInfo().f7687c;
                AnimatorSet animatorSetA2 = com.google.android.material.circularreveal.a.a(cVar2, fCenterX, fCenterY, fWidth2);
                long j11 = hVarF.f4772a;
                int i12 = (int) fCenterX;
                int i13 = (int) fCenterY;
                long jMax = 0;
                if (j11 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i12, i13, f10, f10);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j11);
                    arrayList3.add(animatorCreateCircularReveal2);
                }
                t3.h<String, h> hVar5 = bVarZ.f8141a.f4770a;
                int i14 = hVar5.f16212c;
                int i15 = 0;
                while (i15 < i14) {
                    t3.h<String, h> hVar6 = hVar5;
                    h hVarL = hVar5.l(i15);
                    jMax = Math.max(jMax, hVarL.f4772a + hVarL.f4773b);
                    i15++;
                    animatorSetA2 = animatorSetA2;
                    hVar5 = hVar6;
                    i14 = i14;
                    bVarZ = bVarZ;
                }
                bVar = bVarZ;
                AnimatorSet animatorSet = animatorSetA2;
                long j12 = hVarF.f4772a + hVarF.f4773b;
                if (j12 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i12, i13, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j12);
                    animatorCreateCircularReveal3.setDuration(jMax - j12);
                    arrayList3.add(animatorCreateCircularReveal3);
                }
                animatorSetA = animatorSet;
            }
            hVarF.a(animatorSetA);
            arrayList3.add(animatorSetA);
            arrayList2 = arrayList;
            arrayList2.add(new lc.a(cVar2));
        } else {
            bVar = bVarZ;
            arrayList2 = arrayList;
        }
        if (z13) {
            com.google.android.material.circularreveal.c cVar3 = (com.google.android.material.circularreveal.c) view2;
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            ColorStateList colorStateListG = n.h.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i16 = 16777215 & colorForState;
            z12 = z10;
            if (z12) {
                if (!z11) {
                    cVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar3, com.google.android.material.circularreveal.c.C0077c.f7684a, i16);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar3, com.google.android.material.circularreveal.c.C0077c.f7684a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(bc.b.f4763a);
            bVar2 = bVar;
            bVar2.f8141a.f("color").a(objectAnimatorOfInt);
            arrayList3.add(objectAnimatorOfInt);
        } else {
            z12 = z10;
            bVar2 = bVar;
        }
        boolean z14 = view2 instanceof ViewGroup;
        if (z14) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById == null) {
                if ((view2 instanceof TransformationChildLayout) || (view2 instanceof TransformationChildCard)) {
                    viewFindViewById = ((ViewGroup) view2).getChildAt(0);
                    if (viewFindViewById instanceof ViewGroup) {
                        viewGroup = (ViewGroup) viewFindViewById;
                    }
                } else if (z14) {
                    viewGroup = (ViewGroup) view2;
                }
            } else if (viewFindViewById instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewFindViewById;
            }
            if (viewGroup != null) {
                if (z12) {
                    if (!z11) {
                        bc.c.f4764a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, bc.c.f4764a, 1.0f);
                } else {
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, bc.c.f4764a, 0.0f);
                }
                bVar2.f8141a.f("contentFade").a(objectAnimatorOfFloat4);
                arrayList3.add(objectAnimatorOfFloat4);
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        fd.b.S(animatorSet2, arrayList3);
        animatorSet2.addListener(new a(z12, view2, view));
        int size = arrayList2.size();
        for (int i17 = 0; i17 < size; i17++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList2.get(i17));
        }
        return animatorSet2;
    }

    public final float v(View view, View view2, m mVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.f8134e;
        y(view, rectF);
        rectF.offset(this.f8136g, this.f8137h);
        y(view2, rectF2);
        mVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float w(View view, View view2, m mVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.f8134e;
        y(view, rectF);
        rectF.offset(this.f8136g, this.f8137h);
        y(view2, rectF2);
        mVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void y(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f8135f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b z(Context context, boolean z10);
}
