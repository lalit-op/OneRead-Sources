package com.google.android.material.textfield;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import vc.g;
import yc.h;
import yc.i;
import yc.j;
import yc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends k {
    public final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0084b f8102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f8103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f8104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    public final e f8105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f8108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public StateListDrawable f8109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f8110m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AccessibilityManager f8111n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f8112o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f8113p;

    public class a implements TextWatcher {

        /* JADX INFO: renamed from: com.google.android.material.textfield.b$a$a, reason: collision with other inner class name */
        public class RunnableC0083a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f8115a;

            public RunnableC0083a(AutoCompleteTextView autoCompleteTextView) {
                this.f8115a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsPopupShowing = this.f8115a.isPopupShowing();
                a aVar = a.this;
                b.this.g(zIsPopupShowing);
                b.this.f8106i = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            b bVar = b.this;
            AutoCompleteTextView autoCompleteTextViewD = b.d(bVar, bVar.f19271a.getEditText());
            autoCompleteTextViewD.post(new RunnableC0083a(autoCompleteTextViewD));
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.b$b, reason: collision with other inner class name */
    public class ViewOnFocusChangeListenerC0084b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0084b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            b bVar = b.this;
            bVar.f19271a.setEndIconActivated(z10);
            if (z10) {
                return;
            }
            bVar.g(false);
            bVar.f8106i = false;
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, n4.a
        public final void d(View view, o4.b bVar) {
            boolean zIsShowingHintText;
            super.d(view, bVar);
            if (b.this.f19271a.getEditText().getKeyListener() == null) {
                bVar.g(Spinner.class.getName());
            }
            int i10 = Build.VERSION.SDK_INT;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            if (i10 >= 26) {
                zIsShowingHintText = accessibilityNodeInfo.isShowingHintText();
            } else {
                Bundle extras = accessibilityNodeInfo.getExtras();
                zIsShowingHintText = extras != null && (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (zIsShowingHintText) {
                bVar.j(null);
            }
        }

        @Override // n4.a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            super.e(view, accessibilityEvent);
            b bVar = b.this;
            AutoCompleteTextView autoCompleteTextViewD = b.d(bVar, bVar.f19271a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && bVar.f8111n.isTouchExplorationEnabled()) {
                b.e(bVar, autoCompleteTextViewD);
            }
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0027  */
        /* JADX WARN: Code duplicated, block: B:13:0x004a  */
        /* JADX WARN: Code duplicated, block: B:14:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x009f  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(TextInputLayout textInputLayout) {
            Drawable drawable;
            int boxBackgroundMode;
            g boxBackground;
            int iA;
            int[][] iArr;
            EditText editText = textInputLayout.getEditText();
            b bVar = b.this;
            AutoCompleteTextView autoCompleteTextViewD = b.d(bVar, editText);
            TextInputLayout textInputLayout2 = bVar.f19271a;
            int boxBackgroundMode2 = textInputLayout2.getBoxBackgroundMode();
            if (boxBackgroundMode2 != 2) {
                if (boxBackgroundMode2 == 1) {
                    drawable = bVar.f8109l;
                }
                if (autoCompleteTextViewD.getKeyListener() == null) {
                    boxBackgroundMode = textInputLayout2.getBoxBackgroundMode();
                    boxBackground = textInputLayout2.getBoxBackground();
                    iA = rb.a.A(R.attr.colorControlHighlight, autoCompleteTextViewD);
                    iArr = new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]};
                    if (boxBackgroundMode == 2) {
                        int iA2 = rb.a.A(R.attr.colorSurface, autoCompleteTextViewD);
                        g gVar = new g(boxBackground.f17187a.f17208a);
                        int iO = rb.a.O(iA, 0.1f, iA2);
                        gVar.l(new ColorStateList(iArr, new int[]{iO, 0}));
                        gVar.setTint(iA2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iO, iA2});
                        g gVar2 = new g(boxBackground.f17187a.f17208a);
                        gVar2.setTint(-1);
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar, gVar2), boxBackground});
                        WeakHashMap<View, s> weakHashMap = n.f14736a;
                        n.c.q(autoCompleteTextViewD, layerDrawable);
                    } else if (boxBackgroundMode == 1) {
                        int boxBackgroundColor = textInputLayout2.getBoxBackgroundColor();
                        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{rb.a.O(iA, 0.1f, boxBackgroundColor), boxBackgroundColor}), boxBackground, boxBackground);
                        WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                        n.c.q(autoCompleteTextViewD, rippleDrawable);
                    }
                }
                autoCompleteTextViewD.setOnTouchListener(new h(bVar, autoCompleteTextViewD));
                autoCompleteTextViewD.setOnFocusChangeListener(bVar.f8102e);
                autoCompleteTextViewD.setOnDismissListener(new i(bVar));
                autoCompleteTextViewD.setThreshold(0);
                a aVar = bVar.d;
                autoCompleteTextViewD.removeTextChangedListener(aVar);
                autoCompleteTextViewD.addTextChangedListener(aVar);
                textInputLayout.setEndIconCheckable(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                textInputLayout.setTextInputAccessibilityDelegate(bVar.f8103f);
                textInputLayout.setEndIconVisible(true);
            }
            drawable = bVar.f8110m;
            autoCompleteTextViewD.setDropDownBackgroundDrawable(drawable);
            if (autoCompleteTextViewD.getKeyListener() == null) {
                boxBackgroundMode = textInputLayout2.getBoxBackgroundMode();
                boxBackground = textInputLayout2.getBoxBackground();
                iA = rb.a.A(R.attr.colorControlHighlight, autoCompleteTextViewD);
                iArr = new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]};
                if (boxBackgroundMode == 2) {
                    int iA3 = rb.a.A(R.attr.colorSurface, autoCompleteTextViewD);
                    g gVar3 = new g(boxBackground.f17187a.f17208a);
                    int iO2 = rb.a.O(iA, 0.1f, iA3);
                    gVar3.l(new ColorStateList(iArr, new int[]{iO2, 0}));
                    gVar3.setTint(iA3);
                    ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{iO2, iA3});
                    g gVar4 = new g(boxBackground.f17187a.f17208a);
                    gVar4.setTint(-1);
                    LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList2, gVar3, gVar4), boxBackground});
                    WeakHashMap<View, s> weakHashMap3 = n.f14736a;
                    n.c.q(autoCompleteTextViewD, layerDrawable2);
                } else if (boxBackgroundMode == 1) {
                    int boxBackgroundColor2 = textInputLayout2.getBoxBackgroundColor();
                    RippleDrawable rippleDrawable2 = new RippleDrawable(new ColorStateList(iArr, new int[]{rb.a.O(iA, 0.1f, boxBackgroundColor2), boxBackgroundColor2}), boxBackground, boxBackground);
                    WeakHashMap<View, s> weakHashMap4 = n.f14736a;
                    n.c.q(autoCompleteTextViewD, rippleDrawable2);
                }
            }
            autoCompleteTextViewD.setOnTouchListener(new h(bVar, autoCompleteTextViewD));
            autoCompleteTextViewD.setOnFocusChangeListener(bVar.f8102e);
            autoCompleteTextViewD.setOnDismissListener(new i(bVar));
            autoCompleteTextViewD.setThreshold(0);
            a aVar2 = bVar.d;
            autoCompleteTextViewD.removeTextChangedListener(aVar2);
            autoCompleteTextViewD.addTextChangedListener(aVar2);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            textInputLayout.setTextInputAccessibilityDelegate(bVar.f8103f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class e implements TextInputLayout.g {
        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(TextInputLayout textInputLayout, int i10) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i10 != 3) {
                return;
            }
            b bVar = b.this;
            autoCompleteTextView.removeTextChangedListener(bVar.d);
            if (autoCompleteTextView.getOnFocusChangeListener() == bVar.f8102e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = b.this;
            b.e(bVar, (AutoCompleteTextView) bVar.f19271a.getEditText());
        }
    }

    public b(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.d = new a();
        this.f8102e = new ViewOnFocusChangeListenerC0084b();
        this.f8103f = new c(textInputLayout);
        this.f8104g = new d();
        this.f8105h = new e();
        this.f8106i = false;
        this.f8107j = false;
        this.f8108k = Long.MAX_VALUE;
    }

    public static AutoCompleteTextView d(b bVar, EditText editText) {
        bVar.getClass();
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static void e(b bVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            bVar.getClass();
            return;
        }
        bVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f8108k;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            bVar.f8106i = false;
        }
        if (bVar.f8106i) {
            bVar.f8106i = false;
            return;
        }
        bVar.g(!bVar.f8107j);
        if (!bVar.f8107j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    @Override // yc.k
    public final void a() {
        Context context = this.f19272b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        g gVarF = f(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        g gVarF2 = f(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f8110m = gVarF;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f8109l = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, gVarF);
        this.f8109l.addState(new int[0], gVarF2);
        Drawable drawableC = s0.a.c(context, R.drawable.mtrl_dropdown_arrow);
        TextInputLayout textInputLayout = this.f19271a;
        textInputLayout.setEndIconDrawable(drawableC);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new f());
        LinkedHashSet<TextInputLayout.f> linkedHashSet = textInputLayout.f8057i0;
        d dVar = this.f8104g;
        linkedHashSet.add(dVar);
        if (textInputLayout.f8048e != null) {
            dVar.a(textInputLayout);
        }
        textInputLayout.f8065m0.add(this.f8105h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = bc.a.f4759a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new yc.g(this));
        this.f8113p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new yc.g(this));
        this.f8112o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new j(this));
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.s(this.f19273c, 2);
        this.f8111n = (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Override // yc.k
    public final boolean b(int i10) {
        return i10 != 0;
    }

    public final g f(float f10, float f11, float f12, int i10) {
        vc.k.a aVar = new vc.k.a();
        aVar.f17245e = new vc.a(f10);
        aVar.f17246f = new vc.a(f10);
        aVar.f17248h = new vc.a(f11);
        aVar.f17247g = new vc.a(f11);
        vc.k kVar = new vc.k(aVar);
        Paint paint = g.f17186w;
        String simpleName = g.class.getSimpleName();
        Context context = this.f19272b;
        int iB = sc.b.b(R.attr.colorSurface, simpleName, context);
        g gVar = new g();
        gVar.i(context);
        gVar.l(ColorStateList.valueOf(iB));
        gVar.k(f12);
        gVar.setShapeAppearanceModel(kVar);
        g.b bVar = gVar.f17187a;
        if (bVar.f17214h == null) {
            bVar.f17214h = new Rect();
        }
        gVar.f17187a.f17214h.set(0, i10, 0, i10);
        gVar.invalidateSelf();
        return gVar;
    }

    public final void g(boolean z10) {
        if (this.f8107j != z10) {
            this.f8107j = z10;
            this.f8113p.cancel();
            this.f8112o.start();
        }
    }
}
