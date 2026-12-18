package com.google.android.material.textfield;

import a.j;
import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.g0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.i;
import vc.k;
import yc.l;
import yc.m;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout {
    public boolean A;
    public int A0;
    public vc.g B;
    public int B0;
    public vc.g C;
    public int C0;
    public final k D;
    public ColorStateList D0;
    public final int E;
    public int E0;
    public int F;
    public int F0;
    public final int G;
    public int G0;
    public int H;
    public int H0;
    public int I;
    public int I0;
    public int J;
    public boolean J0;
    public int K;
    public final com.google.android.material.internal.a K0;
    public int L;
    public boolean L0;
    public final Rect M;
    public ValueAnimator M0;
    public final Rect N;
    public boolean N0;
    public final RectF O;
    public boolean O0;
    public Typeface P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f8042a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CheckableImageButton f8043a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f8044b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorStateList f8045b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f8046c;
    public boolean c0;
    public final FrameLayout d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PorterDuff.Mode f8047d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EditText f8048e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f8049e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f8050f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f8051f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f8052g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f8053g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8054h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View.OnLongClickListener f8055h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8056i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final LinkedHashSet<f> f8057i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8058j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f8059j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AppCompatTextView f8060k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final SparseArray<yc.k> f8061k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8062l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final CheckableImageButton f8063l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8064m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashSet<g> f8065m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f8066n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ColorStateList f8067n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8068o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f8069o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AppCompatTextView f8070p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public PorterDuff.Mode f8071p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ColorStateList f8072q;
    public boolean q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8073r;
    public ColorDrawable r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f8074s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f8075s0;
    public ColorStateList t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Drawable f8076t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f8077u;
    public View.OnLongClickListener u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AppCompatTextView f8078v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public View.OnLongClickListener f8079v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f8080w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final CheckableImageButton f8081w0;
    public final AppCompatTextView x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f8082x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8083y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ColorStateList f8084y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f8085z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public ColorStateList f8086z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.s(!textInputLayout.O0, false);
            if (textInputLayout.f8054h) {
                textInputLayout.m(editable.length());
            }
            if (textInputLayout.f8068o) {
                textInputLayout.t(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.f8063l0.performClick();
            textInputLayout.f8063l0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.f8048e.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.K0.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends n4.a {
        public final TextInputLayout d;

        public e(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        @Override // n4.a
        public void d(View view, o4.b bVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            TextInputLayout textInputLayout = this.d;
            EditText editText = textInputLayout.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence helperText = textInputLayout.getHelperText();
            CharSequence error = textInputLayout.getError();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean z10 = !TextUtils.isEmpty(text);
            boolean z11 = !TextUtils.isEmpty(hint);
            boolean z12 = !TextUtils.isEmpty(helperText);
            boolean z13 = !TextUtils.isEmpty(error);
            boolean z14 = z13 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z11 ? hint.toString() : "";
            StringBuilder sbH = a.a.h(string);
            sbH.append(((z13 || z12) && !TextUtils.isEmpty(string)) ? ", " : "");
            StringBuilder sbH2 = a.a.h(sbH.toString());
            if (z13) {
                helperText = error;
            } else if (!z12) {
                helperText = "";
            }
            sbH2.append((Object) helperText);
            String string2 = sbH2.toString();
            if (z10) {
                accessibilityNodeInfo.setText(text);
            } else if (!TextUtils.isEmpty(string2)) {
                accessibilityNodeInfo.setText(string2);
            }
            if (!TextUtils.isEmpty(string2)) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 26) {
                    bVar.j(string2);
                } else {
                    if (z10) {
                        string2 = ((Object) text) + ", " + string2;
                    }
                    accessibilityNodeInfo.setText(string2);
                }
                boolean z15 = !z10;
                if (i10 >= 26) {
                    accessibilityNodeInfo.setShowingHintText(z15);
                } else {
                    bVar.f(4, z15);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
            if (z14) {
                if (!z13) {
                    error = counterOverflowDescription;
                }
                accessibilityNodeInfo.setError(error);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i10);
    }

    public static class h extends q4.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f8091c;
        public boolean d;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new h[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8091c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.d = parcel.readInt() == 1;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f8091c) + "}";
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            TextUtils.writeToParcel(this.f8091c, parcel, i10);
            parcel.writeInt(this.d ? 1 : 0);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textInputStyle);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        int colorForState;
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_Design_TextInputLayout), attributeSet, i10);
        this.f8052g = new l(this);
        this.M = new Rect();
        this.N = new Rect();
        this.O = new RectF();
        this.f8057i0 = new LinkedHashSet<>();
        this.f8059j0 = 0;
        SparseArray<yc.k> sparseArray = new SparseArray<>();
        this.f8061k0 = sparseArray;
        this.f8065m0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.K0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f8042a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f8044b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f8046c = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.d = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = bc.a.f4759a;
        aVar.I = linearInterpolator;
        aVar.i();
        aVar.H = linearInterpolator;
        aVar.i();
        if (aVar.f7881h != 8388659) {
            aVar.f7881h = 8388659;
            aVar.i();
        }
        int[] iArr = a0.a.Y;
        i.a(context2, attributeSet, i10, R.style.Widget_Design_TextInputLayout);
        i.b(context2, attributeSet, iArr, i10, R.style.Widget_Design_TextInputLayout, 18, 16, 31, 35, 39);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, R.style.Widget_Design_TextInputLayout);
        a1 a1Var = new a1(context2, typedArrayObtainStyledAttributes);
        this.f8083y = a1Var.a(38, true);
        setHint(a1Var.k(2));
        this.L0 = a1Var.a(37, true);
        k kVar = new k(k.b(context2, attributeSet, i10, R.style.Widget_Design_TextInputLayout));
        this.D = kVar;
        this.E = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.G = a1Var.c(5, 0);
        this.I = a1Var.d(12, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.J = a1Var.d(13, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.H = this.I;
        float dimension = typedArrayObtainStyledAttributes.getDimension(9, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(8, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(6, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
        k.a aVar2 = new k.a(kVar);
        if (dimension >= 0.0f) {
            aVar2.f17245e = new vc.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            aVar2.f17246f = new vc.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            aVar2.f17247g = new vc.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            aVar2.f17248h = new vc.a(dimension4);
        }
        this.D = new k(aVar2);
        ColorStateList colorStateListB = sc.c.b(context2, a1Var, 3);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.E0 = defaultColor;
            this.L = defaultColor;
            if (colorStateListB.isStateful()) {
                i11 = -1;
                this.F0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.G0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                colorForState = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                i11 = -1;
                this.G0 = this.E0;
                ColorStateList colorStateListB2 = s0.a.b(context2, R.color.mtrl_filled_background_color);
                this.F0 = colorStateListB2.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListB2.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
            this.H0 = colorForState;
        } else {
            i11 = -1;
            this.L = 0;
            this.E0 = 0;
            this.F0 = 0;
            this.G0 = 0;
            this.H0 = 0;
        }
        if (a1Var.l(1)) {
            ColorStateList colorStateListB3 = a1Var.b(1);
            this.f8086z0 = colorStateListB3;
            this.f8084y0 = colorStateListB3;
        }
        ColorStateList colorStateListB4 = sc.c.b(context2, a1Var, 10);
        this.C0 = typedArrayObtainStyledAttributes.getColor(10, 0);
        this.A0 = androidx.core.content.a.b(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.I0 = androidx.core.content.a.b(context2, R.color.mtrl_textinput_disabled_color);
        this.B0 = androidx.core.content.a.b(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB4 != null) {
            setBoxStrokeColorStateList(colorStateListB4);
        }
        if (a1Var.l(11)) {
            setBoxStrokeErrorColor(sc.c.b(context2, a1Var, 11));
        }
        if (a1Var.i(39, i11) != i11) {
            setHintTextAppearance(a1Var.i(39, 0));
        }
        int i12 = a1Var.i(31, 0);
        CharSequence charSequenceK = a1Var.k(26);
        boolean zA = a1Var.a(27, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.f8081w0 = checkableImageButton;
        checkableImageButton.setVisibility(8);
        if (a1Var.l(28)) {
            setErrorIconDrawable(a1Var.e(28));
        }
        if (a1Var.l(29)) {
            setErrorIconTintList(sc.c.b(context2, a1Var, 29));
        }
        if (a1Var.l(30)) {
            setErrorIconTintMode(qc.k.f(a1Var.h(30, i11), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.s(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int i13 = a1Var.i(35, 0);
        boolean zA2 = a1Var.a(34, false);
        CharSequence charSequenceK2 = a1Var.k(33);
        int i14 = a1Var.i(47, 0);
        CharSequence charSequenceK3 = a1Var.k(46);
        int i15 = a1Var.i(50, 0);
        CharSequence charSequenceK4 = a1Var.k(49);
        int i16 = a1Var.i(60, 0);
        CharSequence charSequenceK5 = a1Var.k(59);
        boolean zA3 = a1Var.a(14, false);
        setCounterMaxLength(a1Var.h(15, -1));
        this.f8064m = a1Var.i(18, 0);
        this.f8062l = a1Var.i(16, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.f8043a0 = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (a1Var.l(56)) {
            setStartIconDrawable(a1Var.e(56));
            if (a1Var.l(55)) {
                setStartIconContentDescription(a1Var.k(55));
            }
            setStartIconCheckable(a1Var.a(54, true));
        }
        if (a1Var.l(57)) {
            setStartIconTintList(sc.c.b(context2, a1Var, 57));
        }
        if (a1Var.l(58)) {
            setStartIconTintMode(qc.k.f(a1Var.h(58, -1), null));
        }
        setBoxBackgroundMode(a1Var.h(4, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f8063l0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        sparseArray.append(-1, new yc.e(this));
        sparseArray.append(0, new m(this));
        sparseArray.append(1, new com.google.android.material.textfield.c(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.b(this));
        if (a1Var.l(23)) {
            setEndIconMode(a1Var.h(23, 0));
            if (a1Var.l(22)) {
                setEndIconDrawable(a1Var.e(22));
            }
            if (a1Var.l(21)) {
                setEndIconContentDescription(a1Var.k(21));
            }
            setEndIconCheckable(a1Var.a(20, true));
        } else if (a1Var.l(43)) {
            setEndIconMode(a1Var.a(43, false) ? 1 : 0);
            setEndIconDrawable(a1Var.e(42));
            setEndIconContentDescription(a1Var.k(41));
            if (a1Var.l(44)) {
                setEndIconTintList(sc.c.b(context2, a1Var, 44));
            }
            if (a1Var.l(45)) {
                setEndIconTintMode(qc.k.f(a1Var.h(45, -1), null));
            }
        }
        if (!a1Var.l(43)) {
            if (a1Var.l(24)) {
                setEndIconTintList(sc.c.b(context2, a1Var, 24));
            }
            if (a1Var.l(25)) {
                setEndIconTintMode(qc.k.f(a1Var.h(25, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f8078v = appCompatTextView;
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        n.f.f(appCompatTextView, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.x = appCompatTextView2;
        appCompatTextView2.setId(R.id.textinput_suffix_text);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        n.f.f(appCompatTextView2, 1);
        linearLayout2.addView(appCompatTextView2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceK2);
        setHelperTextTextAppearance(i13);
        setErrorEnabled(zA);
        setErrorTextAppearance(i12);
        setErrorContentDescription(charSequenceK);
        setCounterTextAppearance(this.f8064m);
        setCounterOverflowTextAppearance(this.f8062l);
        setPlaceholderText(charSequenceK3);
        setPlaceholderTextAppearance(i14);
        setPrefixText(charSequenceK4);
        setPrefixTextAppearance(i15);
        setSuffixText(charSequenceK5);
        setSuffixTextAppearance(i16);
        if (a1Var.l(32)) {
            setErrorTextColor(a1Var.b(32));
        }
        if (a1Var.l(36)) {
            setHelperTextColor(a1Var.b(36));
        }
        if (a1Var.l(40)) {
            setHintTextColor(a1Var.b(40));
        }
        if (a1Var.l(19)) {
            setCounterTextColor(a1Var.b(19));
        }
        if (a1Var.l(17)) {
            setCounterOverflowTextColor(a1Var.b(17));
        }
        if (a1Var.l(48)) {
            setPlaceholderTextColor(a1Var.b(48));
        }
        if (a1Var.l(51)) {
            setPrefixTextColor(a1Var.b(51));
        }
        if (a1Var.l(61)) {
            setSuffixTextColor(a1Var.b(61));
        }
        setCounterEnabled(zA3);
        setEnabled(a1Var.a(0, true));
        a1Var.n();
        n.c.s(this, 2);
    }

    public static void d(CheckableImageButton checkableImageButton, boolean z10, ColorStateList colorStateList, boolean z11, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z10 || z11)) {
            drawable = h4.a.g(drawable).mutate();
            if (z10) {
                drawable.setTintList(colorStateList);
            }
            if (z11) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private yc.k getEndIconDelegate() {
        SparseArray<yc.k> sparseArray = this.f8061k0;
        yc.k kVar = sparseArray.get(this.f8059j0);
        return kVar != null ? kVar : sparseArray.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.f8081w0;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if ((this.f8059j0 != 0) && g()) {
            return this.f8063l0;
        }
        return null;
    }

    public static void j(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z10);
            }
        }
    }

    public static void k(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        boolean zA = n.b.a(checkableImageButton);
        boolean z10 = onLongClickListener != null;
        boolean z11 = zA || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z10);
        n.c.s(checkableImageButton, z11 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        boolean z10;
        boolean z11;
        if (this.f8048e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f8059j0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f8048e = editText;
        h();
        setTextInputAccessibilityDelegate(new e(this));
        Typeface typeface = this.f8048e.getTypeface();
        com.google.android.material.internal.a aVar = this.K0;
        sc.a aVar2 = aVar.f7895w;
        if (aVar2 != null) {
            aVar2.f16049c = true;
        }
        if (aVar.f7892s != typeface) {
            aVar.f7892s = typeface;
            z10 = true;
        } else {
            z10 = false;
        }
        sc.a aVar3 = aVar.f7894v;
        if (aVar3 != null) {
            aVar3.f16049c = true;
        }
        if (aVar.t != typeface) {
            aVar.t = typeface;
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 || z11) {
            aVar.i();
        }
        float textSize = this.f8048e.getTextSize();
        if (aVar.f7882i != textSize) {
            aVar.f7882i = textSize;
            aVar.i();
        }
        int gravity = this.f8048e.getGravity();
        int i10 = (gravity & (-113)) | 48;
        if (aVar.f7881h != i10) {
            aVar.f7881h = i10;
            aVar.i();
        }
        if (aVar.f7880g != gravity) {
            aVar.f7880g = gravity;
            aVar.i();
        }
        this.f8048e.addTextChangedListener(new a());
        if (this.f8084y0 == null) {
            this.f8084y0 = this.f8048e.getHintTextColors();
        }
        if (this.f8083y) {
            if (TextUtils.isEmpty(this.f8085z)) {
                CharSequence hint = this.f8048e.getHint();
                this.f8050f = hint;
                setHint(hint);
                this.f8048e.setHint((CharSequence) null);
            }
            this.A = true;
        }
        if (this.f8060k != null) {
            m(this.f8048e.getText().length());
        }
        p();
        this.f8052g.b();
        this.f8044b.bringToFront();
        this.f8046c.bringToFront();
        this.d.bringToFront();
        this.f8081w0.bringToFront();
        Iterator<f> it = this.f8057i0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        u();
        x();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        s(false, true);
    }

    private void setErrorIconVisible(boolean z10) {
        this.f8081w0.setVisibility(z10 ? 0 : 8);
        this.d.setVisibility(z10 ? 8 : 0);
        x();
        if (this.f8059j0 != 0) {
            return;
        }
        o();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f8085z)) {
            return;
        }
        this.f8085z = charSequence;
        com.google.android.material.internal.a aVar = this.K0;
        if (charSequence == null || !TextUtils.equals(aVar.x, charSequence)) {
            aVar.x = charSequence;
            aVar.f7896y = null;
            Bitmap bitmap = aVar.A;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.A = null;
            }
            aVar.i();
        }
        if (this.J0) {
            return;
        }
        i();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f8068o == z10) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f8070p = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f8070p;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.f.f(appCompatTextView2, 1);
            setPlaceholderTextAppearance(this.f8073r);
            setPlaceholderTextColor(this.f8072q);
            AppCompatTextView appCompatTextView3 = this.f8070p;
            if (appCompatTextView3 != null) {
                this.f8042a.addView(appCompatTextView3);
                this.f8070p.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView4 = this.f8070p;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setVisibility(8);
            }
            this.f8070p = null;
        }
        this.f8068o = z10;
    }

    public final void a(float f10) {
        com.google.android.material.internal.a aVar = this.K0;
        if (aVar.f7877c == f10) {
            return;
        }
        if (this.M0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.M0 = valueAnimator;
            valueAnimator.setInterpolator(bc.a.f4760b);
            this.M0.setDuration(167L);
            this.M0.addUpdateListener(new d());
        }
        this.M0.setFloatValues(aVar.f7877c, f10);
        this.M0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f8042a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        r();
        setEditText((EditText) view);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final void b() {
        boolean z10;
        vc.g gVar = this.B;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.D);
        boolean z11 = false;
        if (this.F != 2) {
            z10 = false;
        } else {
            if (this.H > -1 && this.K != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            vc.g gVar2 = this.B;
            float f10 = this.H;
            int i10 = this.K;
            gVar2.f17187a.f17217k = f10;
            gVar2.invalidateSelf();
            gVar2.q(ColorStateList.valueOf(i10));
        }
        int iB = this.L;
        if (this.F == 1) {
            TypedValue typedValueA = sc.b.a(getContext(), R.attr.colorSurface);
            iB = g4.a.b(this.L, typedValueA != null ? typedValueA.data : 0);
        }
        this.L = iB;
        this.B.l(ColorStateList.valueOf(iB));
        if (this.f8059j0 == 3) {
            this.f8048e.getBackground().invalidateSelf();
        }
        vc.g gVar3 = this.C;
        if (gVar3 != null) {
            if (this.H > -1 && this.K != 0) {
                z11 = true;
            }
            if (z11) {
                gVar3.l(ColorStateList.valueOf(this.K));
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        d(this.f8063l0, this.f8069o0, this.f8067n0, this.q0, this.f8071p0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText;
        if (this.f8050f == null || (editText = this.f8048e) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        boolean z10 = this.A;
        this.A = false;
        CharSequence hint = editText.getHint();
        this.f8048e.setHint(this.f8050f);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
        } finally {
            this.f8048e.setHint(hint);
            this.A = z10;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.O0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.O0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f8083y) {
            this.K0.e(canvas);
        }
        vc.g gVar = this.C;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.H;
            this.C.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.N0) {
            return;
        }
        this.N0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.K0;
        boolean zO = aVar != null ? aVar.o(drawableState) | false : false;
        if (this.f8048e != null) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            s(n.f.c(this) && isEnabled(), false);
        }
        p();
        z();
        if (zO) {
            invalidate();
        }
        this.N0 = false;
    }

    public final int e() {
        float f10;
        if (!this.f8083y) {
            return 0;
        }
        int i10 = this.F;
        com.google.android.material.internal.a aVar = this.K0;
        if (i10 == 0 || i10 == 1) {
            TextPaint textPaint = aVar.G;
            textPaint.setTextSize(aVar.f7883j);
            textPaint.setTypeface(aVar.f7892s);
            f10 = -textPaint.ascent();
        } else {
            if (i10 != 2) {
                return 0;
            }
            TextPaint textPaint2 = aVar.G;
            textPaint2.setTextSize(aVar.f7883j);
            textPaint2.setTypeface(aVar.f7892s);
            f10 = (-textPaint2.ascent()) / 2.0f;
        }
        return (int) f10;
    }

    public final boolean f() {
        return this.f8083y && !TextUtils.isEmpty(this.f8085z) && (this.B instanceof yc.f);
    }

    public final boolean g() {
        return this.d.getVisibility() == 0 && this.f8063l0.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f8048e;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    public vc.g getBoxBackground() {
        int i10 = this.F;
        if (i10 == 1 || i10 == 2) {
            return this.B;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.L;
    }

    public int getBoxBackgroundMode() {
        return this.F;
    }

    public float getBoxCornerRadiusBottomEnd() {
        vc.g gVar = this.B;
        return gVar.f17187a.f17208a.f17237h.a(gVar.f());
    }

    public float getBoxCornerRadiusBottomStart() {
        vc.g gVar = this.B;
        return gVar.f17187a.f17208a.f17236g.a(gVar.f());
    }

    public float getBoxCornerRadiusTopEnd() {
        vc.g gVar = this.B;
        return gVar.f17187a.f17208a.f17235f.a(gVar.f());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.B.h();
    }

    public int getBoxStrokeColor() {
        return this.C0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.D0;
    }

    public int getBoxStrokeWidth() {
        return this.I;
    }

    public int getBoxStrokeWidthFocused() {
        return this.J;
    }

    public int getCounterMaxLength() {
        return this.f8056i;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f8054h && this.f8058j && (appCompatTextView = this.f8060k) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f8074s;
    }

    public ColorStateList getCounterTextColor() {
        return this.f8074s;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f8084y0;
    }

    public EditText getEditText() {
        return this.f8048e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f8063l0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f8063l0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f8059j0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f8063l0;
    }

    public CharSequence getError() {
        l lVar = this.f8052g;
        if (lVar.f19284l) {
            return lVar.f19283k;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f8052g.f19286n;
    }

    public int getErrorCurrentTextColors() {
        return this.f8052g.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f8081w0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.f8052g.g();
    }

    public CharSequence getHelperText() {
        l lVar = this.f8052g;
        if (lVar.f19290r) {
            return lVar.f19289q;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f8052g.f19291s;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f8083y) {
            return this.f8085z;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        com.google.android.material.internal.a aVar = this.K0;
        TextPaint textPaint = aVar.G;
        textPaint.setTextSize(aVar.f7883j);
        textPaint.setTypeface(aVar.f7892s);
        return -textPaint.ascent();
    }

    public final int getHintCurrentCollapsedTextColor() {
        com.google.android.material.internal.a aVar = this.K0;
        return aVar.f(aVar.f7885l);
    }

    public ColorStateList getHintTextColor() {
        return this.f8086z0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f8063l0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f8063l0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f8068o) {
            return this.f8066n;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f8073r;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f8072q;
    }

    public CharSequence getPrefixText() {
        return this.f8077u;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f8078v.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f8078v;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f8043a0.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f8043a0.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f8080w;
    }

    public ColorStateList getSuffixTextColor() {
        return this.x.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.x;
    }

    public Typeface getTypeface() {
        return this.P;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public final void h() {
        EditText editText;
        int i10 = this.F;
        if (i10 != 0) {
            k kVar = this.D;
            if (i10 == 1) {
                this.B = new vc.g(kVar);
                this.C = new vc.g();
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException(j.j(new StringBuilder(), this.F, " is illegal; only @BoxBackgroundMode constants are supported."));
                }
                this.B = (!this.f8083y || (this.B instanceof yc.f)) ? new vc.g(kVar) : new yc.f(kVar);
            }
            editText = this.f8048e;
            if (editText == null && this.B != null && editText.getBackground() == null && this.F != 0) {
                EditText editText2 = this.f8048e;
                vc.g gVar = this.B;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.q(editText2, gVar);
            }
            z();
            if (this.F != 0) {
                r();
            }
        }
        this.B = null;
        this.C = null;
        editText = this.f8048e;
        if (editText == null && this.B != null && editText.getBackground() == null && this.F != 0) {
            EditText editText3 = this.f8048e;
            vc.g gVar2 = this.B;
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.q(editText3, gVar2);
        }
        z();
        if (this.F != 0) {
            r();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    public final void i() {
        float f10;
        float fB;
        float f11;
        float fB2;
        if (f()) {
            RectF rectF = this.O;
            int width = this.f8048e.getWidth();
            int gravity = this.f8048e.getGravity();
            com.google.android.material.internal.a aVar = this.K0;
            boolean zC = aVar.c(aVar.x);
            aVar.f7897z = zC;
            Rect rect = aVar.f7878e;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !zC : zC) {
                    f10 = rect.right;
                    fB = aVar.b();
                } else {
                    f11 = rect.left;
                }
                rectF.left = f11;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    fB2 = (width / 2.0f) + (aVar.b() / 2.0f);
                } else {
                    fB2 = ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !aVar.f7897z : aVar.f7897z) ? rect.right : aVar.b() + f11;
                }
                rectF.right = fB2;
                float f12 = rect.top;
                TextPaint textPaint = aVar.G;
                textPaint.setTextSize(aVar.f7883j);
                textPaint.setTypeface(aVar.f7892s);
                float f13 = (-textPaint.ascent()) + f12;
                float f14 = rectF.left;
                float f15 = this.E;
                rectF.left = f14 - f15;
                rectF.top -= f15;
                rectF.right += f15;
                rectF.bottom = f13 + f15;
                rectF.offset(-getPaddingLeft(), -getPaddingTop());
                yc.f fVar = (yc.f) this.B;
                fVar.getClass();
                fVar.u(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f10 = width / 2.0f;
            fB = aVar.b() / 2.0f;
            f11 = f10 - fB;
            rectF.left = f11;
            rectF.top = rect.top;
            if (gravity != 17) {
                fB2 = (width / 2.0f) + (aVar.b() / 2.0f);
            } else {
                fB2 = (width / 2.0f) + (aVar.b() / 2.0f);
            }
            rectF.right = fB2;
            float f16 = rect.top;
            TextPaint textPaint2 = aVar.G;
            textPaint2.setTextSize(aVar.f7883j);
            textPaint2.setTypeface(aVar.f7892s);
            float f17 = (-textPaint2.ascent()) + f16;
            float f18 = rectF.left;
            float f19 = this.E;
            rectF.left = f18 - f19;
            rectF.top -= f19;
            rectF.right += f19;
            rectF.bottom = f17 + f19;
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            yc.f fVar2 = (yc.f) this.B;
            fVar2.getClass();
            fVar2.u(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void l(TextView textView, int i10) {
        boolean z10 = true;
        try {
            p4.g.e(textView, i10);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                z10 = false;
            }
        } catch (Exception unused) {
        }
        if (z10) {
            p4.g.e(textView, R.style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(androidx.core.content.a.b(getContext(), R.color.design_error));
        }
    }

    public final void m(int i10) {
        boolean z10 = this.f8058j;
        int i11 = this.f8056i;
        String string = null;
        if (i11 == -1) {
            this.f8060k.setText(String.valueOf(i10));
            this.f8060k.setContentDescription(null);
            this.f8058j = false;
        } else {
            this.f8058j = i10 > i11;
            Context context = getContext();
            this.f8060k.setContentDescription(context.getString(this.f8058j ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i10), Integer.valueOf(this.f8056i)));
            if (z10 != this.f8058j) {
                n();
            }
            String str = l4.a.d;
            Locale locale = Locale.getDefault();
            int i12 = l4.e.f13735a;
            l4.a aVar = TextUtils.getLayoutDirectionFromLocale(locale) == 1 ? l4.a.f13718g : l4.a.f13717f;
            AppCompatTextView appCompatTextView = this.f8060k;
            String string2 = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i10), Integer.valueOf(this.f8056i));
            if (string2 == null) {
                aVar.getClass();
            } else {
                string = aVar.c(string2, aVar.f13721c).toString();
            }
            appCompatTextView.setText(string);
        }
        if (this.f8048e == null || z10 == this.f8058j) {
            return;
        }
        s(false, false);
        z();
        p();
    }

    public final void n() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f8060k;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.f8058j ? this.f8062l : this.f8064m);
            if (!this.f8058j && (colorStateList2 = this.f8074s) != null) {
                this.f8060k.setTextColor(colorStateList2);
            }
            if (!this.f8058j || (colorStateList = this.t) == null) {
                return;
            }
            this.f8060k.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    public final boolean o() {
        boolean z10;
        boolean z11;
        ColorDrawable colorDrawable;
        EditText editText;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        if (this.f8048e == null) {
            return false;
        }
        Drawable startIconDrawable = getStartIconDrawable();
        LinearLayout linearLayout = this.f8044b;
        boolean z12 = true;
        if (!(startIconDrawable == null && this.f8077u == null) && linearLayout.getMeasuredWidth() > 0) {
            int measuredWidth = linearLayout.getMeasuredWidth() - this.f8048e.getPaddingLeft();
            if (this.f8051f0 == null || this.f8053g0 != measuredWidth) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f8051f0 = colorDrawable2;
                this.f8053g0 = measuredWidth;
                colorDrawable2.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f8048e.getCompoundDrawablesRelative();
            Drawable drawable4 = compoundDrawablesRelative[0];
            ColorDrawable colorDrawable3 = this.f8051f0;
            if (drawable4 != colorDrawable3) {
                this.f8048e.setCompoundDrawablesRelative(colorDrawable3, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f8051f0 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f8048e.getCompoundDrawablesRelative();
            this.f8048e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.f8051f0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f8081w0.getVisibility() != 0) {
            if (!((this.f8059j0 != 0) && g()) && this.f8080w == null) {
                z11 = false;
            } else if (this.f8046c.getMeasuredWidth() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else if (this.f8046c.getMeasuredWidth() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            int measuredWidth2 = this.x.getMeasuredWidth() - this.f8048e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = this.f8048e.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable4 = this.r0;
            if (colorDrawable4 == null || this.f8075s0 == measuredWidth2) {
                if (colorDrawable4 == null) {
                    ColorDrawable colorDrawable5 = new ColorDrawable();
                    this.r0 = colorDrawable5;
                    this.f8075s0 = measuredWidth2;
                    colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable5 = compoundDrawablesRelative3[2];
                colorDrawable = this.r0;
                if (drawable5 != colorDrawable) {
                    this.f8076t0 = drawable5;
                    editText = this.f8048e;
                    drawable = compoundDrawablesRelative3[0];
                    drawable2 = compoundDrawablesRelative3[1];
                    drawable3 = compoundDrawablesRelative3[3];
                } else {
                    z12 = z10;
                }
            } else {
                this.f8075s0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                editText = this.f8048e;
                drawable = compoundDrawablesRelative3[0];
                drawable2 = compoundDrawablesRelative3[1];
                colorDrawable = this.r0;
                drawable3 = compoundDrawablesRelative3[3];
            }
            editText.setCompoundDrawablesRelative(drawable, drawable2, colorDrawable, drawable3);
        } else {
            if (this.r0 == null) {
                return z10;
            }
            Drawable[] compoundDrawablesRelative4 = this.f8048e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.r0) {
                this.f8048e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f8076t0, compoundDrawablesRelative4[3]);
            } else {
                z12 = z10;
            }
            this.r0 = null;
        }
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0143  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:75:0x017c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bb  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingTop;
        int measuredWidth;
        int i14;
        int i15;
        int i16;
        Rect rect;
        boolean z11;
        float f10;
        boolean z12;
        int compoundPaddingTop;
        boolean z13;
        int compoundPaddingBottom;
        int i17;
        int i18;
        int i19;
        Rect rect2;
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f8048e;
        if (editText != null) {
            Rect rect3 = this.M;
            qc.a.a(this, editText, rect3);
            vc.g gVar = this.C;
            if (gVar != null) {
                int i20 = rect3.bottom;
                gVar.setBounds(rect3.left, i20 - this.J, rect3.right, i20);
            }
            if (this.f8083y) {
                float textSize = this.f8048e.getTextSize();
                com.google.android.material.internal.a aVar = this.K0;
                if (aVar.f7882i != textSize) {
                    aVar.f7882i = textSize;
                    aVar.i();
                }
                int gravity = this.f8048e.getGravity();
                int i21 = (gravity & (-113)) | 48;
                if (aVar.f7881h != i21) {
                    aVar.f7881h = i21;
                    aVar.i();
                }
                if (aVar.f7880g != gravity) {
                    aVar.f7880g = gravity;
                    aVar.i();
                }
                if (this.f8048e == null) {
                    throw new IllegalStateException();
                }
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                boolean z14 = false;
                boolean z15 = n.d.d(this) == 1;
                int i22 = rect3.bottom;
                Rect rect4 = this.N;
                rect4.bottom = i22;
                int i23 = this.F;
                AppCompatTextView appCompatTextView = this.f8078v;
                if (i23 != 1) {
                    if (i23 != 2) {
                        int compoundPaddingLeft = this.f8048e.getCompoundPaddingLeft() + rect3.left;
                        if (this.f8077u != null && !z15) {
                            compoundPaddingLeft = (compoundPaddingLeft - appCompatTextView.getMeasuredWidth()) + appCompatTextView.getPaddingLeft();
                        }
                        rect4.left = compoundPaddingLeft;
                        paddingTop = getPaddingTop();
                    } else {
                        rect4.left = this.f8048e.getPaddingLeft() + rect3.left;
                        rect4.top = rect3.top - e();
                        measuredWidth = rect3.right - this.f8048e.getPaddingRight();
                    }
                    rect4.right = measuredWidth;
                    i14 = rect4.left;
                    i15 = rect4.top;
                    i16 = rect4.bottom;
                    rect = aVar.f7878e;
                    if (rect.left != i14 && rect.top == i15 && rect.right == measuredWidth && rect.bottom == i16) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        rect.set(i14, i15, measuredWidth, i16);
                        aVar.E = true;
                        aVar.h();
                    }
                    if (this.f8048e != null) {
                        throw new IllegalStateException();
                    }
                    TextPaint textPaint = aVar.G;
                    textPaint.setTextSize(aVar.f7882i);
                    textPaint.setTypeface(aVar.t);
                    f10 = -textPaint.ascent();
                    rect4.left = this.f8048e.getCompoundPaddingLeft() + rect3.left;
                    if (this.F == 1 || this.f8048e.getMinLines() > 1) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        compoundPaddingTop = (int) (rect3.centerY() - (f10 / 2.0f));
                    } else {
                        compoundPaddingTop = rect3.top + this.f8048e.getCompoundPaddingTop();
                    }
                    rect4.top = compoundPaddingTop;
                    rect4.right = rect3.right - this.f8048e.getCompoundPaddingRight();
                    if (this.F == 1 || this.f8048e.getMinLines() > 1) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (z13) {
                        compoundPaddingBottom = (int) (rect4.top + f10);
                    } else {
                        compoundPaddingBottom = rect3.bottom - this.f8048e.getCompoundPaddingBottom();
                    }
                    rect4.bottom = compoundPaddingBottom;
                    i17 = rect4.left;
                    i18 = rect4.top;
                    i19 = rect4.right;
                    rect2 = aVar.d;
                    if (rect2.left == i17 && rect2.top == i18 && rect2.right == i19 && rect2.bottom == compoundPaddingBottom) {
                        z14 = true;
                    }
                    if (!z14) {
                        rect2.set(i17, i18, i19, compoundPaddingBottom);
                        aVar.E = true;
                        aVar.h();
                    }
                    aVar.i();
                    if (f() || this.J0) {
                    }
                    i();
                    return;
                }
                int compoundPaddingLeft2 = this.f8048e.getCompoundPaddingLeft() + rect3.left;
                if (this.f8077u != null && !z15) {
                    compoundPaddingLeft2 = (compoundPaddingLeft2 - appCompatTextView.getMeasuredWidth()) + appCompatTextView.getPaddingLeft();
                }
                rect4.left = compoundPaddingLeft2;
                paddingTop = rect3.top + this.G;
                rect4.top = paddingTop;
                int compoundPaddingRight = rect3.right - this.f8048e.getCompoundPaddingRight();
                measuredWidth = (this.f8077u == null || !z15) ? compoundPaddingRight : (appCompatTextView.getMeasuredWidth() - appCompatTextView.getPaddingRight()) + compoundPaddingRight;
                rect4.right = measuredWidth;
                i14 = rect4.left;
                i15 = rect4.top;
                i16 = rect4.bottom;
                rect = aVar.f7878e;
                if (rect.left != i14) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    rect.set(i14, i15, measuredWidth, i16);
                    aVar.E = true;
                    aVar.h();
                }
                if (this.f8048e != null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint2 = aVar.G;
                textPaint2.setTextSize(aVar.f7882i);
                textPaint2.setTypeface(aVar.t);
                f10 = -textPaint2.ascent();
                rect4.left = this.f8048e.getCompoundPaddingLeft() + rect3.left;
                if (this.F == 1) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (z12) {
                    compoundPaddingTop = (int) (rect3.centerY() - (f10 / 2.0f));
                } else {
                    compoundPaddingTop = rect3.top + this.f8048e.getCompoundPaddingTop();
                }
                rect4.top = compoundPaddingTop;
                rect4.right = rect3.right - this.f8048e.getCompoundPaddingRight();
                if (this.F == 1) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (z13) {
                    compoundPaddingBottom = (int) (rect4.top + f10);
                } else {
                    compoundPaddingBottom = rect3.bottom - this.f8048e.getCompoundPaddingBottom();
                }
                rect4.bottom = compoundPaddingBottom;
                i17 = rect4.left;
                i18 = rect4.top;
                i19 = rect4.right;
                rect2 = aVar.d;
                if (rect2.left == i17) {
                    z14 = true;
                }
                if (!z14) {
                    rect2.set(i17, i18, i19, compoundPaddingBottom);
                    aVar.E = true;
                    aVar.h();
                }
                aVar.i();
                if (f()) {
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        EditText editText;
        int iMax;
        super.onMeasure(i10, i11);
        if (this.f8048e != null && this.f8048e.getMeasuredHeight() < (iMax = Math.max(this.f8046c.getMeasuredHeight(), this.f8044b.getMeasuredHeight()))) {
            this.f8048e.setMinimumHeight(iMax);
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zO = o();
        if (z10 || zO) {
            this.f8048e.post(new c());
        }
        if (this.f8070p != null && (editText = this.f8048e) != null) {
            this.f8070p.setGravity(editText.getGravity());
            this.f8070p.setPadding(this.f8048e.getCompoundPaddingLeft(), this.f8048e.getCompoundPaddingTop(), this.f8048e.getCompoundPaddingRight(), this.f8048e.getCompoundPaddingBottom());
        }
        u();
        x();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f15396a);
        setError(hVar.f8091c);
        if (hVar.d) {
            this.f8063l0.post(new b());
        }
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f8052g.e()) {
            hVar.f8091c = getError();
        }
        hVar.d = (this.f8059j0 != 0) && this.f8063l0.isChecked();
        return hVar;
    }

    public final void p() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        int currentTextColor;
        EditText editText = this.f8048e;
        if (editText == null || this.F != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (g0.a(background)) {
            background = background.mutate();
        }
        l lVar = this.f8052g;
        if (lVar.e()) {
            currentTextColor = lVar.g();
        } else {
            if (!this.f8058j || (appCompatTextView = this.f8060k) == null) {
                h4.a.a(background);
                this.f8048e.refreshDrawableState();
                return;
            }
            currentTextColor = appCompatTextView.getCurrentTextColor();
        }
        background.setColorFilter(androidx.appcompat.widget.g.c(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public final void q(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
        Drawable drawableMutate = h4.a.g(drawable).mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public final void r() {
        if (this.F != 1) {
            FrameLayout frameLayout = this.f8042a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iE = e();
            if (iE != layoutParams.topMargin) {
                layoutParams.topMargin = iE;
                frameLayout.requestLayout();
            }
        }
    }

    public final void s(boolean z10, boolean z11) {
        ColorStateList textColors;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f8048e;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f8048e;
        boolean z13 = editText2 != null && editText2.hasFocus();
        l lVar = this.f8052g;
        boolean zE = lVar.e();
        ColorStateList colorStateList = this.f8084y0;
        com.google.android.material.internal.a aVar = this.K0;
        if (colorStateList != null) {
            aVar.k(colorStateList);
            ColorStateList colorStateList2 = this.f8084y0;
            if (aVar.f7884k != colorStateList2) {
                aVar.f7884k = colorStateList2;
                aVar.i();
            }
        }
        if (zIsEnabled) {
            if (zE) {
                AppCompatTextView appCompatTextView2 = lVar.f19285m;
                textColors = appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null;
            } else if (this.f8058j && (appCompatTextView = this.f8060k) != null) {
                textColors = appCompatTextView.getTextColors();
            } else if (z13 && (textColors = this.f8086z0) != null) {
            }
            aVar.k(textColors);
        } else {
            ColorStateList colorStateList3 = this.f8084y0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.I0) : this.I0;
            aVar.k(ColorStateList.valueOf(colorForState));
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (aVar.f7884k != colorStateListValueOf) {
                aVar.f7884k = colorStateListValueOf;
                aVar.i();
            }
        }
        if (z12 || (isEnabled() && (z13 || zE))) {
            if (z11 || this.J0) {
                ValueAnimator valueAnimator = this.M0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.M0.cancel();
                }
                if (z10 && this.L0) {
                    a(1.0f);
                } else {
                    aVar.m(1.0f);
                }
                this.J0 = false;
                if (f()) {
                    i();
                }
                EditText editText3 = this.f8048e;
                t(editText3 != null ? editText3.getText().length() : 0);
                v();
                y();
                return;
            }
            return;
        }
        if (z11 || !this.J0) {
            ValueAnimator valueAnimator2 = this.M0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.M0.cancel();
            }
            if (z10 && this.L0) {
                a(0.0f);
            } else {
                aVar.m(0.0f);
            }
            if (f() && (!((yc.f) this.B).f19264y.isEmpty()) && f()) {
                ((yc.f) this.B).u(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.J0 = true;
            AppCompatTextView appCompatTextView3 = this.f8070p;
            if (appCompatTextView3 != null && this.f8068o) {
                appCompatTextView3.setText((CharSequence) null);
                this.f8070p.setVisibility(4);
            }
            v();
            y();
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.L != i10) {
            this.L = i10;
            this.E0 = i10;
            this.G0 = i10;
            this.H0 = i10;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(androidx.core.content.a.b(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.E0 = defaultColor;
        this.L = defaultColor;
        this.F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.G0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.H0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.F) {
            return;
        }
        this.F = i10;
        if (this.f8048e != null) {
            h();
        }
    }

    public void setBoxStrokeColor(int i10) {
        if (this.C0 != i10) {
            this.C0 = i10;
            z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.C0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            z();
        } else {
            this.A0 = colorStateList.getDefaultColor();
            this.I0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.B0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        }
        this.C0 = defaultColor;
        z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.I = i10;
        z();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.J = i10;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f8054h != z10) {
            l lVar = this.f8052g;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f8060k = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.P;
                if (typeface != null) {
                    this.f8060k.setTypeface(typeface);
                }
                this.f8060k.setMaxLines(1);
                lVar.a(this.f8060k, 2);
                ((ViewGroup.MarginLayoutParams) this.f8060k.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                n();
                if (this.f8060k != null) {
                    EditText editText = this.f8048e;
                    m(editText == null ? 0 : editText.getText().length());
                }
            } else {
                lVar.i(this.f8060k, 2);
                this.f8060k = null;
            }
            this.f8054h = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f8056i != i10) {
            if (i10 <= 0) {
                i10 = -1;
            }
            this.f8056i = i10;
            if (!this.f8054h || this.f8060k == null) {
                return;
            }
            EditText editText = this.f8048e;
            m(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f8062l != i10) {
            this.f8062l = i10;
            n();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            n();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f8064m != i10) {
            this.f8064m = i10;
            n();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f8074s != colorStateList) {
            this.f8074s = colorStateList;
            n();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f8084y0 = colorStateList;
        this.f8086z0 = colorStateList;
        if (this.f8048e != null) {
            s(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        j(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f8063l0.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f8063l0.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i10) {
        setEndIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f8063l0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i10) {
        setEndIconDrawable(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f8063l0.setImageDrawable(drawable);
    }

    public void setEndIconMode(int i10) {
        int i11 = this.f8059j0;
        this.f8059j0 = i10;
        Iterator<g> it = this.f8065m0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i11);
        }
        setEndIconVisible(i10 != 0);
        if (getEndIconDelegate().b(this.F)) {
            getEndIconDelegate().a();
            c();
        } else {
            throw new IllegalStateException("The current box background mode " + this.F + " is not supported by the end icon mode " + i10);
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.u0;
        CheckableImageButton checkableImageButton = this.f8063l0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.u0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f8063l0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f8067n0 != colorStateList) {
            this.f8067n0 = colorStateList;
            this.f8069o0 = true;
            c();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f8071p0 != mode) {
            this.f8071p0 = mode;
            this.q0 = true;
            c();
        }
    }

    public void setEndIconVisible(boolean z10) {
        if (g() != z10) {
            this.f8063l0.setVisibility(z10 ? 0 : 8);
            x();
            o();
        }
    }

    public void setError(CharSequence charSequence) {
        l lVar = this.f8052g;
        if (!lVar.f19284l) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            lVar.h();
            return;
        }
        lVar.c();
        lVar.f19283k = charSequence;
        lVar.f19285m.setText(charSequence);
        int i10 = lVar.f19281i;
        if (i10 != 1) {
            lVar.f19282j = 1;
        }
        lVar.k(i10, lVar.f19282j, lVar.j(lVar.f19285m, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        l lVar = this.f8052g;
        lVar.f19286n = charSequence;
        AppCompatTextView appCompatTextView = lVar.f19285m;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        l lVar = this.f8052g;
        if (lVar.f19284l == z10) {
            return;
        }
        lVar.c();
        TextInputLayout textInputLayout = lVar.f19275b;
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(lVar.f19274a);
            lVar.f19285m = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_error);
            lVar.f19285m.setTextAlignment(5);
            Typeface typeface = lVar.f19293v;
            if (typeface != null) {
                lVar.f19285m.setTypeface(typeface);
            }
            int i10 = lVar.f19287o;
            lVar.f19287o = i10;
            AppCompatTextView appCompatTextView2 = lVar.f19285m;
            if (appCompatTextView2 != null) {
                textInputLayout.l(appCompatTextView2, i10);
            }
            ColorStateList colorStateList = lVar.f19288p;
            lVar.f19288p = colorStateList;
            AppCompatTextView appCompatTextView3 = lVar.f19285m;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = lVar.f19286n;
            lVar.f19286n = charSequence;
            AppCompatTextView appCompatTextView4 = lVar.f19285m;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            lVar.f19285m.setVisibility(4);
            AppCompatTextView appCompatTextView5 = lVar.f19285m;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.f.f(appCompatTextView5, 1);
            lVar.a(lVar.f19285m, 0);
        } else {
            lVar.h();
            lVar.i(lVar.f19285m, 0);
            lVar.f19285m = null;
            textInputLayout.p();
            textInputLayout.z();
        }
        lVar.f19284l = z10;
    }

    public void setErrorIconDrawable(int i10) {
        setErrorIconDrawable(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f8081w0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f8052g.f19284l);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f8079v0;
        CheckableImageButton checkableImageButton = this.f8081w0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8079v0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f8081w0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f8082x0 = colorStateList;
        CheckableImageButton checkableImageButton = this.f8081w0;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = h4.a.g(drawable).mutate();
            drawable.setTintList(colorStateList);
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        CheckableImageButton checkableImageButton = this.f8081w0;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = h4.a.g(drawable).mutate();
            drawable.setTintMode(mode);
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i10) {
        l lVar = this.f8052g;
        lVar.f19287o = i10;
        AppCompatTextView appCompatTextView = lVar.f19285m;
        if (appCompatTextView != null) {
            lVar.f19275b.l(appCompatTextView, i10);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        l lVar = this.f8052g;
        lVar.f19288p = colorStateList;
        AppCompatTextView appCompatTextView = lVar.f19285m;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        l lVar = this.f8052g;
        if (zIsEmpty) {
            if (lVar.f19290r) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!lVar.f19290r) {
            setHelperTextEnabled(true);
        }
        lVar.c();
        lVar.f19289q = charSequence;
        lVar.f19291s.setText(charSequence);
        int i10 = lVar.f19281i;
        if (i10 != 2) {
            lVar.f19282j = 2;
        }
        lVar.k(i10, lVar.f19282j, lVar.j(lVar.f19291s, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        l lVar = this.f8052g;
        lVar.f19292u = colorStateList;
        AppCompatTextView appCompatTextView = lVar.f19291s;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        l lVar = this.f8052g;
        if (lVar.f19290r == z10) {
            return;
        }
        lVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(lVar.f19274a);
            lVar.f19291s = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_helper_text);
            lVar.f19291s.setTextAlignment(5);
            Typeface typeface = lVar.f19293v;
            if (typeface != null) {
                lVar.f19291s.setTypeface(typeface);
            }
            lVar.f19291s.setVisibility(4);
            AppCompatTextView appCompatTextView2 = lVar.f19291s;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.f.f(appCompatTextView2, 1);
            int i10 = lVar.t;
            lVar.t = i10;
            AppCompatTextView appCompatTextView3 = lVar.f19291s;
            if (appCompatTextView3 != null) {
                p4.g.e(appCompatTextView3, i10);
            }
            ColorStateList colorStateList = lVar.f19292u;
            lVar.f19292u = colorStateList;
            AppCompatTextView appCompatTextView4 = lVar.f19291s;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            lVar.a(lVar.f19291s, 1);
        } else {
            lVar.c();
            int i11 = lVar.f19281i;
            if (i11 == 2) {
                lVar.f19282j = 0;
            }
            lVar.k(i11, lVar.f19282j, lVar.j(lVar.f19291s, null));
            lVar.i(lVar.f19291s, 1);
            lVar.f19291s = null;
            TextInputLayout textInputLayout = lVar.f19275b;
            textInputLayout.p();
            textInputLayout.z();
        }
        lVar.f19290r = z10;
    }

    public void setHelperTextTextAppearance(int i10) {
        l lVar = this.f8052g;
        lVar.t = i10;
        AppCompatTextView appCompatTextView = lVar.f19291s;
        if (appCompatTextView != null) {
            p4.g.e(appCompatTextView, i10);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f8083y) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.L0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f8083y) {
            this.f8083y = z10;
            if (z10) {
                CharSequence hint = this.f8048e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f8085z)) {
                        setHint(hint);
                    }
                    this.f8048e.setHint((CharSequence) null);
                }
                this.A = true;
            } else {
                this.A = false;
                if (!TextUtils.isEmpty(this.f8085z) && TextUtils.isEmpty(this.f8048e.getHint())) {
                    this.f8048e.setHint(this.f8085z);
                }
                setHintInternal(null);
            }
            if (this.f8048e != null) {
                r();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        com.google.android.material.internal.a aVar = this.K0;
        aVar.j(i10);
        this.f8086z0 = aVar.f7885l;
        if (this.f8048e != null) {
            s(false, false);
            r();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f8086z0 != colorStateList) {
            if (this.f8084y0 == null) {
                this.K0.k(colorStateList);
            }
            this.f8086z0 = colorStateList;
            if (this.f8048e != null) {
                s(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        setPasswordVisibilityToggleContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f8063l0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        setPasswordVisibilityToggleDrawable(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f8063l0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        if (z10 && this.f8059j0 != 1) {
            setEndIconMode(1);
        } else {
            if (z10) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f8067n0 = colorStateList;
        this.f8069o0 = true;
        c();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f8071p0 = mode;
        this.q0 = true;
        c();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f8068o && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f8068o) {
                setPlaceholderTextEnabled(true);
            }
            this.f8066n = charSequence;
        }
        EditText editText = this.f8048e;
        t(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f8073r = i10;
        AppCompatTextView appCompatTextView = this.f8070p;
        if (appCompatTextView != null) {
            p4.g.e(appCompatTextView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f8072q != colorStateList) {
            this.f8072q = colorStateList;
            AppCompatTextView appCompatTextView = this.f8070p;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f8077u = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f8078v.setText(charSequence);
        v();
    }

    public void setPrefixTextAppearance(int i10) {
        p4.g.e(this.f8078v, i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f8078v.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z10) {
        this.f8043a0.setCheckable(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f8043a0.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f8043a0;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            d(checkableImageButton, this.c0, this.f8045b0, this.f8049e0, this.f8047d0);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f8055h0;
        CheckableImageButton checkableImageButton = this.f8043a0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8055h0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f8043a0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f8045b0 != colorStateList) {
            this.f8045b0 = colorStateList;
            this.c0 = true;
            d(this.f8043a0, true, colorStateList, this.f8049e0, this.f8047d0);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f8047d0 != mode) {
            this.f8047d0 = mode;
            this.f8049e0 = true;
            d(this.f8043a0, this.c0, this.f8045b0, true, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        CheckableImageButton checkableImageButton = this.f8043a0;
        if ((checkableImageButton.getVisibility() == 0) != z10) {
            checkableImageButton.setVisibility(z10 ? 0 : 8);
            u();
            o();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f8080w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.x.setText(charSequence);
        y();
    }

    public void setSuffixTextAppearance(int i10) {
        p4.g.e(this.x, i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.x.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f8048e;
        if (editText != null) {
            n.m(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        boolean z10;
        if (typeface != this.P) {
            this.P = typeface;
            com.google.android.material.internal.a aVar = this.K0;
            sc.a aVar2 = aVar.f7895w;
            boolean z11 = true;
            if (aVar2 != null) {
                aVar2.f16049c = true;
            }
            if (aVar.f7892s != typeface) {
                aVar.f7892s = typeface;
                z10 = true;
            } else {
                z10 = false;
            }
            sc.a aVar3 = aVar.f7894v;
            if (aVar3 != null) {
                aVar3.f16049c = true;
            }
            if (aVar.t != typeface) {
                aVar.t = typeface;
            } else {
                z11 = false;
            }
            if (z10 || z11) {
                aVar.i();
            }
            l lVar = this.f8052g;
            if (typeface != lVar.f19293v) {
                lVar.f19293v = typeface;
                AppCompatTextView appCompatTextView = lVar.f19285m;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = lVar.f19291s;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f8060k;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t(int i10) {
        if (i10 != 0 || this.J0) {
            AppCompatTextView appCompatTextView = this.f8070p;
            if (appCompatTextView == null || !this.f8068o) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            this.f8070p.setVisibility(4);
            return;
        }
        AppCompatTextView appCompatTextView2 = this.f8070p;
        if (appCompatTextView2 == null || !this.f8068o) {
            return;
        }
        appCompatTextView2.setText(this.f8066n);
        this.f8070p.setVisibility(0);
        this.f8070p.bringToFront();
    }

    public final void u() {
        int iF;
        if (this.f8048e == null) {
            return;
        }
        if (this.f8043a0.getVisibility() == 0) {
            iF = 0;
        } else {
            EditText editText = this.f8048e;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            iF = n.d.f(editText);
        }
        AppCompatTextView appCompatTextView = this.f8078v;
        int compoundPaddingTop = this.f8048e.getCompoundPaddingTop();
        int compoundPaddingBottom = this.f8048e.getCompoundPaddingBottom();
        WeakHashMap<View, s> weakHashMap2 = n.f14736a;
        n.d.k(appCompatTextView, iF, compoundPaddingTop, 0, compoundPaddingBottom);
    }

    public final void v() {
        this.f8078v.setVisibility((this.f8077u == null || this.J0) ? 8 : 0);
        o();
    }

    public final void w(boolean z10, boolean z11) {
        int defaultColor = this.D0.getDefaultColor();
        int colorForState = this.D0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.D0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.K = colorForState2;
        } else if (z11) {
            this.K = colorForState;
        } else {
            this.K = defaultColor;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public final void x() {
        int iE;
        if (this.f8048e == null) {
            return;
        }
        if (g()) {
            iE = 0;
        } else {
            if (this.f8081w0.getVisibility() == 0) {
                iE = 0;
            } else {
                EditText editText = this.f8048e;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                iE = n.d.e(editText);
            }
        }
        AppCompatTextView appCompatTextView = this.x;
        int paddingTop = this.f8048e.getPaddingTop();
        int paddingBottom = this.f8048e.getPaddingBottom();
        WeakHashMap<View, s> weakHashMap2 = n.f14736a;
        n.d.k(appCompatTextView, 0, paddingTop, iE, paddingBottom);
    }

    public final void y() {
        AppCompatTextView appCompatTextView = this.x;
        int visibility = appCompatTextView.getVisibility();
        boolean z10 = (this.f8080w == null || this.J0) ? false : true;
        appCompatTextView.setVisibility(z10 ? 0 : 8);
        if (visibility != appCompatTextView.getVisibility()) {
            getEndIconDelegate().c(z10);
        }
        o();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x005b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00df  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f4  */
    public final void z() {
        int currentTextColor;
        AppCompatTextView appCompatTextView;
        yc.k endIconDelegate;
        int i10;
        int i11;
        EditText editText;
        EditText editText2;
        if (this.B == null || this.F == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f8048e) != null && editText2.hasFocus());
        boolean z12 = isHovered() || ((editText = this.f8048e) != null && editText.isHovered());
        boolean zIsEnabled = isEnabled();
        l lVar = this.f8052g;
        if (zIsEnabled) {
            if (lVar.e()) {
                if (this.D0 != null) {
                    w(z11, z12);
                } else {
                    currentTextColor = lVar.g();
                }
            } else if (!this.f8058j || (appCompatTextView = this.f8060k) == null) {
                if (z11) {
                    currentTextColor = this.C0;
                } else {
                    currentTextColor = z12 ? this.B0 : this.A0;
                }
            } else if (this.D0 != null) {
                w(z11, z12);
            } else {
                currentTextColor = appCompatTextView.getCurrentTextColor();
            }
            if (getErrorIconDrawable() != null && lVar.f19284l && lVar.e()) {
                z10 = true;
            }
            setErrorIconVisible(z10);
            q(this.f8081w0, this.f8082x0);
            q(this.f8043a0, this.f8045b0);
            ColorStateList colorStateList = this.f8067n0;
            CheckableImageButton checkableImageButton = this.f8063l0;
            q(checkableImageButton, colorStateList);
            endIconDelegate = getEndIconDelegate();
            endIconDelegate.getClass();
            if (endIconDelegate instanceof com.google.android.material.textfield.b) {
                if (lVar.e() || getEndIconDrawable() == null) {
                    c();
                } else {
                    Drawable drawableMutate = h4.a.g(getEndIconDrawable()).mutate();
                    drawableMutate.setTint(lVar.g());
                    checkableImageButton.setImageDrawable(drawableMutate);
                }
            }
            if (z11 || !isEnabled()) {
                i10 = this.I;
            } else {
                i10 = this.J;
            }
            this.H = i10;
            if (this.F == 1) {
                if (!isEnabled()) {
                    i11 = this.F0;
                } else if (!z12 && !z11) {
                    i11 = this.H0;
                } else if (z11) {
                    i11 = this.G0;
                } else {
                    i11 = this.E0;
                }
                this.L = i11;
            }
            b();
        }
        currentTextColor = this.I0;
        this.K = currentTextColor;
        if (getErrorIconDrawable() != null) {
            z10 = true;
        }
        setErrorIconVisible(z10);
        q(this.f8081w0, this.f8082x0);
        q(this.f8043a0, this.f8045b0);
        ColorStateList colorStateList2 = this.f8067n0;
        CheckableImageButton checkableImageButton2 = this.f8063l0;
        q(checkableImageButton2, colorStateList2);
        endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof com.google.android.material.textfield.b) {
            if (lVar.e()) {
                c();
            } else {
                c();
            }
        }
        if (z11) {
            i10 = this.I;
        } else {
            i10 = this.I;
        }
        this.H = i10;
        if (this.F == 1) {
            if (!isEnabled()) {
                i11 = this.F0;
            } else if (!z12) {
                if (z11) {
                    i11 = this.G0;
                } else {
                    i11 = this.E0;
                }
            } else if (z11) {
                i11 = this.G0;
            } else {
                i11 = this.E0;
            }
            this.L = i11;
        }
        b();
    }
}
