package yc;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f19275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f19276c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f19277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Animator f19279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f19280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f19283k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19284l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AppCompatTextView f19285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f19286n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19287o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f19288p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f19289q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19290r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AppCompatTextView f19291s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f19292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f19293v;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f19294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f19295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f19296c;
        public final /* synthetic */ TextView d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f19294a = i10;
            this.f19295b = textView;
            this.f19296c = i11;
            this.d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AppCompatTextView appCompatTextView;
            int i10 = this.f19294a;
            l lVar = l.this;
            lVar.f19281i = i10;
            lVar.f19279g = null;
            TextView textView = this.f19295b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f19296c == 1 && (appCompatTextView = lVar.f19285m) != null) {
                    appCompatTextView.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public l(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f19274a = context;
        this.f19275b = textInputLayout;
        this.f19280h = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public final void a(TextView textView, int i10) {
        if (this.f19276c == null && this.f19277e == null) {
            Context context = this.f19274a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f19276c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f19276c;
            TextInputLayout textInputLayout = this.f19275b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f19277e = new FrameLayout(context);
            this.f19276c.addView(this.f19277e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i10 == 0 || i10 == 1) {
            this.f19277e.setVisibility(0);
            this.f19277e.addView(textView);
            this.f19278f++;
        } else {
            this.f19276c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f19276c.setVisibility(0);
        this.d++;
    }

    public final void b() {
        LinearLayout linearLayout = this.f19276c;
        TextInputLayout textInputLayout = this.f19275b;
        if ((linearLayout == null || textInputLayout.getEditText() == null) ? false : true) {
            LinearLayout linearLayout2 = this.f19276c;
            EditText editText = textInputLayout.getEditText();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.d.k(linearLayout2, n.d.f(editText), 0, n.d.e(textInputLayout.getEditText()), 0);
        }
    }

    public final void c() {
        Animator animator = this.f19279g;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i12 == i10 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(bc.a.f4759a);
            arrayList.add(objectAnimatorOfFloat);
            if (i12 == i10) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f19280h, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(bc.a.d);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.f19282j != 1 || this.f19285m == null || TextUtils.isEmpty(this.f19283k)) ? false : true;
    }

    public final TextView f(int i10) {
        if (i10 == 1) {
            return this.f19285m;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f19291s;
    }

    public final int g() {
        AppCompatTextView appCompatTextView = this.f19285m;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public final void h() {
        this.f19283k = null;
        c();
        if (this.f19281i == 1) {
            this.f19282j = (!this.f19290r || TextUtils.isEmpty(this.f19289q)) ? 0 : 2;
        }
        k(this.f19281i, this.f19282j, j(this.f19285m, null));
    }

    public final void i(TextView textView, int i10) {
        FrameLayout frameLayout;
        ViewGroup viewGroup = this.f19276c;
        if (viewGroup == null) {
            return;
        }
        boolean z10 = true;
        if (i10 != 0 && i10 != 1) {
            z10 = false;
        }
        if (z10 && (frameLayout = this.f19277e) != null) {
            int i11 = this.f19278f - 1;
            this.f19278f = i11;
            if (i11 == 0) {
                frameLayout.setVisibility(8);
            }
            viewGroup = this.f19277e;
        }
        viewGroup.removeView(textView);
        int i12 = this.d - 1;
        this.d = i12;
        LinearLayout linearLayout = this.f19276c;
        if (i12 == 0) {
            linearLayout.setVisibility(8);
        }
    }

    public final boolean j(TextView textView, CharSequence charSequence) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        TextInputLayout textInputLayout = this.f19275b;
        return n.f.c(textInputLayout) && textInputLayout.isEnabled() && !(this.f19282j == this.f19281i && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void k(int i10, int i11, boolean z10) {
        TextView textViewF;
        TextView textViewF2;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f19279g = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f19290r, this.f19291s, 2, i10, i11);
            d(arrayList, this.f19284l, this.f19285m, 1, i10, i11);
            fd.b.S(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, f(i10), i10, f(i11)));
            animatorSet.start();
        } else if (i10 != i11) {
            if (i11 != 0 && (textViewF2 = f(i11)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i10 != 0 && (textViewF = f(i10)) != null) {
                textViewF.setVisibility(4);
                if (i10 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f19281i = i11;
        }
        TextInputLayout textInputLayout = this.f19275b;
        textInputLayout.p();
        textInputLayout.s(z10, false);
        textInputLayout.z();
    }
}
