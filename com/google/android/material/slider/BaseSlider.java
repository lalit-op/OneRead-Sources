package com.google.android.material.slider;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.a;
import com.google.android.material.slider.b;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.i;
import qc.k;
import vc.g;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends com.google.android.material.slider.a<S>, T extends com.google.android.material.slider.b<S>> extends View {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ int f7912a0 = 0;
    public float A;
    public ArrayList<Float> B;
    public int C;
    public int D;
    public float E;
    public float[] F;
    public int G;
    public boolean H;
    public boolean I;
    public ColorStateList J;
    public ColorStateList K;
    public ColorStateList L;
    public ColorStateList M;
    public ColorStateList N;
    public final g O;
    public float P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f7913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f7914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f7915c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f7916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f7917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f7918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f7919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BaseSlider<S, L, T>.b f7920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f7921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f7922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f7923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f7924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7930s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7931u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f7933w;
    public MotionEvent x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7934y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f7935z;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AttributeSet f7936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f7937b;

        public a(AttributeSet attributeSet, int i10) {
            this.f7936a = attributeSet;
            this.f7937b = i10;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7939a = -1;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSlider.this.f7918g.x(this.f7939a, 4);
        }
    }

    public static class c extends r4.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final BaseSlider<?, ?, ?> f7941q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Rect f7942r;

        public c(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.f7942r = new Rect();
            this.f7941q = baseSlider;
        }

        @Override // r4.a
        public final int n(float f10, float f11) {
            int i10 = 0;
            while (true) {
                BaseSlider<?, ?, ?> baseSlider = this.f7941q;
                if (i10 >= baseSlider.getValues().size()) {
                    return -1;
                }
                Rect rect = this.f7942r;
                baseSlider.l(i10, rect);
                if (rect.contains((int) f10, (int) f11)) {
                    return i10;
                }
                i10++;
            }
        }

        @Override // r4.a
        public final void o(ArrayList arrayList) {
            for (int i10 = 0; i10 < this.f7941q.getValues().size(); i10++) {
                arrayList.add(Integer.valueOf(i10));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        
            if (r0.k(r8, r7) != false) goto L39;
         */
        @Override // r4.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean s(int r7, int r8, android.os.Bundle r9) {
            /*
                r6 = this;
                com.google.android.material.slider.BaseSlider<?, ?, ?> r0 = r6.f7941q
                boolean r1 = r0.isEnabled()
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = 4096(0x1000, float:5.74E-42)
                r3 = 8192(0x2000, float:1.148E-41)
                if (r8 == r1) goto L31
                if (r8 == r3) goto L31
                r1 = 16908349(0x102003d, float:2.38774E-38)
                if (r8 == r1) goto L18
                return r2
            L18:
                if (r9 == 0) goto L30
                java.lang.String r8 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
                boolean r1 = r9.containsKey(r8)
                if (r1 != 0) goto L23
                goto L30
            L23:
                float r8 = r9.getFloat(r8)
                int r9 = com.google.android.material.slider.BaseSlider.f7912a0
                boolean r8 = r0.k(r8, r7)
                if (r8 == 0) goto L30
                goto L84
            L30:
                return r2
            L31:
                int r9 = com.google.android.material.slider.BaseSlider.f7912a0
                float r9 = r0.E
                r1 = 0
                int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r1 != 0) goto L3c
                r9 = 1065353216(0x3f800000, float:1.0)
            L3c:
                float r1 = r0.A
                float r4 = r0.f7935z
                float r1 = r1 - r4
                float r1 = r1 / r9
                r4 = 20
                float r4 = (float) r4
                int r5 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r5 > 0) goto L4a
                goto L52
            L4a:
                float r1 = r1 / r4
                int r1 = java.lang.Math.round(r1)
                float r1 = (float) r1
                float r9 = r9 * r1
            L52:
                if (r8 != r3) goto L55
                float r9 = -r9
            L55:
                boolean r8 = r0.e()
                if (r8 == 0) goto L5c
                float r9 = -r9
            L5c:
                java.util.List r8 = r0.getValues()
                java.lang.Object r8 = r8.get(r7)
                java.lang.Float r8 = (java.lang.Float) r8
                float r8 = r8.floatValue()
                float r8 = r8 + r9
                float r9 = r0.getValueFrom()
                float r1 = r0.getValueTo()
                int r3 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
                if (r3 >= 0) goto L79
                r8 = r9
                goto L7e
            L79:
                int r9 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r9 <= 0) goto L7e
                r8 = r1
            L7e:
                boolean r8 = r0.k(r8, r7)
                if (r8 == 0) goto L8f
            L84:
                r0.m()
                r0.postInvalidate()
                r6.p(r7)
                r7 = 1
                return r7
            L8f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.c.s(int, int, android.os.Bundle):boolean");
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0092  */
        /* JADX WARN: Code duplicated, block: B:25:0x0095  */
        @Override // r4.a
        public final void u(int i10, o4.b bVar) {
            String string;
            Context context;
            int i11;
            String str;
            bVar.b(o4.b.a.f14981o);
            BaseSlider<?, ?, ?> baseSlider = this.f7941q;
            List<Float> values = baseSlider.getValues();
            float fFloatValue = values.get(i10).floatValue();
            float valueFrom = baseSlider.getValueFrom();
            float valueTo = baseSlider.getValueTo();
            if (baseSlider.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    bVar.a(8192);
                }
                if (fFloatValue < valueTo) {
                    bVar.a(4096);
                }
            }
            AccessibilityNodeInfo.RangeInfo rangeInfoObtain = AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue);
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityNodeInfo.setRangeInfo(rangeInfoObtain);
            bVar.g(SeekBar.class.getName());
            StringBuilder sb2 = new StringBuilder();
            if (baseSlider.getContentDescription() != null) {
                sb2.append(baseSlider.getContentDescription());
                sb2.append(",");
            }
            if (values.size() > 1) {
                if (i10 == baseSlider.getValues().size() - 1) {
                    context = baseSlider.getContext();
                    i11 = R.string.material_slider_range_end;
                } else {
                    if (i10 == 0) {
                        context = baseSlider.getContext();
                        i11 = R.string.material_slider_range_start;
                    } else {
                        string = "";
                    }
                    sb2.append(string);
                    if (((int) fFloatValue) == fFloatValue) {
                        str = "%.0f";
                    } else {
                        str = "%.2f";
                    }
                    sb2.append(String.format(str, Float.valueOf(fFloatValue)));
                }
                string = context.getString(i11);
                sb2.append(string);
                if (((int) fFloatValue) == fFloatValue) {
                    str = "%.0f";
                } else {
                    str = "%.2f";
                }
                sb2.append(String.format(str, Float.valueOf(fFloatValue)));
            }
            accessibilityNodeInfo.setContentDescription(sb2.toString());
            Rect rect = this.f7942r;
            baseSlider.l(i10, rect);
            accessibilityNodeInfo.setBoundsInParent(rect);
        }
    }

    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f7943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<Float> f7945c;
        public float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f7946e;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcel parcel) {
            super(parcel);
            this.f7943a = parcel.readFloat();
            this.f7944b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f7945c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.d = parcel.readFloat();
            this.f7946e = parcel.createBooleanArray()[0];
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f7943a);
            parcel.writeFloat(this.f7944b);
            parcel.writeList(this.f7945c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.f7946e});
        }
    }

    public BaseSlider(Context context) {
        this(context, null);
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_Slider), attributeSet, i10);
        this.f7922k = new ArrayList();
        this.f7923l = new ArrayList();
        this.f7924m = new ArrayList();
        this.f7934y = false;
        this.B = new ArrayList<>();
        this.C = -1;
        this.D = -1;
        this.E = 0.0f;
        this.H = false;
        g gVar = new g();
        this.O = gVar;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f7913a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f7914b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f7915c = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f7916e = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f7917f = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        Resources resources = context2.getResources();
        this.f7926o = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        this.f7929r = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.f7930s = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_top);
        this.f7932v = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.f7921j = new a(attributeSet, i10);
        TypedArray typedArrayD = i.d(context2, attributeSet, a0.a.K, i10, R.style.Widget_MaterialComponents_Slider, new int[0]);
        this.f7935z = typedArrayD.getFloat(3, 0.0f);
        this.A = typedArrayD.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.f7935z));
        this.E = typedArrayD.getFloat(2, 0.0f);
        boolean zHasValue = typedArrayD.hasValue(15);
        int i11 = zHasValue ? 15 : 17;
        int i12 = zHasValue ? 15 : 16;
        ColorStateList colorStateListA = sc.c.a(context2, typedArrayD, i11);
        setTrackInactiveTintList(colorStateListA == null ? s0.a.b(context2, R.color.material_slider_inactive_track_color) : colorStateListA);
        ColorStateList colorStateListA2 = sc.c.a(context2, typedArrayD, i12);
        setTrackActiveTintList(colorStateListA2 == null ? s0.a.b(context2, R.color.material_slider_active_track_color) : colorStateListA2);
        gVar.l(sc.c.a(context2, typedArrayD, 9));
        ColorStateList colorStateListA3 = sc.c.a(context2, typedArrayD, 5);
        setHaloTintList(colorStateListA3 == null ? s0.a.b(context2, R.color.material_slider_halo_color) : colorStateListA3);
        boolean zHasValue2 = typedArrayD.hasValue(12);
        int i13 = zHasValue2 ? 12 : 14;
        int i14 = zHasValue2 ? 12 : 13;
        ColorStateList colorStateListA4 = sc.c.a(context2, typedArrayD, i13);
        setTickInactiveTintList(colorStateListA4 == null ? s0.a.b(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListA4);
        ColorStateList colorStateListA5 = sc.c.a(context2, typedArrayD, i14);
        setTickActiveTintList(colorStateListA5 == null ? s0.a.b(context2, R.color.material_slider_active_tick_marks_color) : colorStateListA5);
        setThumbRadius(typedArrayD.getDimensionPixelSize(11, 0));
        setHaloRadius(typedArrayD.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayD.getDimension(10, 0.0f));
        setTrackHeight(typedArrayD.getDimensionPixelSize(18, 0));
        this.f7927p = typedArrayD.getInt(7, 0);
        if (!typedArrayD.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayD.recycle();
        setFocusable(true);
        setClickable(true);
        gVar.p();
        this.f7925n = ViewConfiguration.get(context2).getScaledTouchSlop();
        c cVar = new c(this);
        this.f7918g = cVar;
        n.m(this, cVar);
        this.f7919h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    private float[] getActiveRange() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.B.size() == 1) {
            fFloatValue2 = this.f7935z;
        }
        float fH = h(fFloatValue2);
        float fH2 = h(fFloatValue);
        return e() ? new float[]{fH2, fH} : new float[]{fH, fH2};
    }

    private float getValueOfTouchPosition() {
        double dRound;
        float f10 = this.P;
        float f11 = this.E;
        if (f11 > 0.0f) {
            int i10 = (int) ((this.A - this.f7935z) / f11);
            dRound = ((double) Math.round(f10 * i10)) / ((double) i10);
        } else {
            dRound = f10;
        }
        if (e()) {
            dRound = 1.0d - dRound;
        }
        float f12 = this.A;
        float f13 = this.f7935z;
        return (float) ((dRound * ((double) (f12 - f13))) + ((double) f13));
    }

    private float getValueOfTouchPositionAbsolute() {
        float f10 = this.P;
        if (e()) {
            f10 = 1.0f - f10;
        }
        float f11 = this.A;
        float f12 = this.f7935z;
        return a.i.b(f11, f12, f10, f12);
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        ViewGroup viewGroupC;
        int resourceId;
        k2.c cVarD;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.B.size() == arrayList.size() && this.B.equals(arrayList)) {
            return;
        }
        this.B = arrayList;
        this.I = true;
        this.D = 0;
        m();
        ArrayList<ad.a> arrayList2 = this.f7922k;
        if (arrayList2.size() > this.B.size()) {
            List<ad.a> listSubList = arrayList2.subList(this.B.size(), arrayList2.size());
            for (ad.a aVar : listSubList) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                if (n.f.b(this) && (cVarD = k.d(this)) != null) {
                    ((ViewOverlay) cVarD.f13208a).remove(aVar);
                    ViewGroup viewGroupC2 = k.c(this);
                    if (viewGroupC2 == null) {
                        aVar.getClass();
                    } else {
                        viewGroupC2.removeOnLayoutChangeListener(aVar.B);
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.B.size()) {
            a aVar2 = this.f7921j;
            BaseSlider baseSlider = BaseSlider.this;
            TypedArray typedArrayD = i.d(baseSlider.getContext(), aVar2.f7936a, a0.a.K, aVar2.f7937b, R.style.Widget_MaterialComponents_Slider, new int[0]);
            Context context = baseSlider.getContext();
            int resourceId2 = typedArrayD.getResourceId(8, R.style.Widget_MaterialComponents_Tooltip);
            ad.a aVar3 = new ad.a(context, resourceId2);
            TypedArray typedArrayD2 = i.d(aVar3.f263y, null, a0.a.f43a0, 0, resourceId2, new int[0]);
            Context context2 = aVar3.f263y;
            aVar3.H = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            vc.k kVar = aVar3.f17187a.f17208a;
            kVar.getClass();
            vc.k.a aVar4 = new vc.k.a(kVar);
            aVar4.f17251k = aVar3.v();
            aVar3.setShapeAppearanceModel(new vc.k(aVar4));
            CharSequence text = typedArrayD2.getText(5);
            boolean zEquals = TextUtils.equals(aVar3.x, text);
            qc.g gVar = aVar3.A;
            if (!zEquals) {
                aVar3.x = text;
                gVar.d = true;
                aVar3.invalidateSelf();
            }
            gVar.b((!typedArrayD2.hasValue(0) || (resourceId = typedArrayD2.getResourceId(0, 0)) == 0) ? null : new sc.d(context2, resourceId), context2);
            aVar3.l(ColorStateList.valueOf(typedArrayD2.getColor(6, g4.a.b(g4.a.d(sc.b.b(R.attr.colorOnBackground, ad.a.class.getCanonicalName(), context2), 153), g4.a.d(sc.b.b(android.R.attr.colorBackground, ad.a.class.getCanonicalName(), context2), 229)))));
            aVar3.q(ColorStateList.valueOf(sc.b.b(R.attr.colorSurface, ad.a.class.getCanonicalName(), context2)));
            aVar3.D = typedArrayD2.getDimensionPixelSize(1, 0);
            aVar3.E = typedArrayD2.getDimensionPixelSize(3, 0);
            aVar3.F = typedArrayD2.getDimensionPixelSize(4, 0);
            aVar3.G = typedArrayD2.getDimensionPixelSize(2, 0);
            typedArrayD2.recycle();
            typedArrayD.recycle();
            arrayList2.add(aVar3);
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            if (n.f.b(this) && (viewGroupC = k.c(this)) != null) {
                int[] iArr = new int[2];
                viewGroupC.getLocationOnScreen(iArr);
                aVar3.I = iArr[0];
                viewGroupC.getWindowVisibleDisplayFrame(aVar3.C);
                viewGroupC.addOnLayoutChangeListener(aVar3.B);
            }
        }
        int i10 = arrayList2.size() == 1 ? 0 : 1;
        for (ad.a aVar5 : arrayList2) {
            aVar5.f17187a.f17217k = i10;
            aVar5.invalidateSelf();
        }
        c();
        postInvalidate();
    }

    public final void a() {
        n();
        int iMin = Math.min((int) (((this.A - this.f7935z) / this.E) + 1.0f), (this.G / (this.f7928q * 2)) + 1);
        float[] fArr = this.F;
        if (fArr == null || fArr.length != iMin * 2) {
            this.F = new float[iMin * 2];
        }
        float f10 = this.G / (iMin - 1);
        for (int i10 = 0; i10 < iMin * 2; i10 += 2) {
            float[] fArr2 = this.F;
            fArr2[i10] = ((i10 / 2) * f10) + this.f7929r;
            fArr2[i10 + 1] = b();
        }
    }

    public final int b() {
        return this.f7930s + (this.f7927p == 1 ? ((ad.a) this.f7922k.get(0)).getIntrinsicHeight() : 0);
    }

    public final void c() {
        for (com.google.android.material.slider.a aVar : this.f7923l) {
            Iterator<Float> it = this.B.iterator();
            while (it.hasNext()) {
                it.next().floatValue();
                aVar.a();
            }
        }
    }

    public final int d(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f7918g.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f7913a.setColor(d(this.N));
        this.f7914b.setColor(d(this.M));
        this.f7916e.setColor(d(this.L));
        this.f7917f.setColor(d(this.K));
        for (ad.a aVar : this.f7922k) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        g gVar = this.O;
        if (gVar.isStateful()) {
            gVar.setState(getDrawableState());
        }
        Paint paint = this.d;
        paint.setColor(d(this.J));
        paint.setAlpha(63);
    }

    public final boolean e() {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return n.d.d(this) == 1;
    }

    public final boolean f(int i10) {
        int i11 = this.D;
        long j10 = ((long) i11) + ((long) i10);
        long size = this.B.size() - 1;
        if (j10 < 0) {
            j10 = 0;
        } else if (j10 > size) {
            j10 = size;
        }
        int i12 = (int) j10;
        this.D = i12;
        if (i12 == i11) {
            return false;
        }
        if (this.C != -1) {
            this.C = i12;
        }
        m();
        postInvalidate();
        return true;
    }

    public final void g(int i10) {
        if (e()) {
            i10 = i10 == Integer.MIN_VALUE ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : -i10;
        }
        f(i10);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f7918g.f15708k;
    }

    public int getActiveThumbIndex() {
        return this.C;
    }

    public int getFocusedThumbIndex() {
        return this.D;
    }

    public int getHaloRadius() {
        return this.f7931u;
    }

    public ColorStateList getHaloTintList() {
        return this.J;
    }

    public int getLabelBehavior() {
        return this.f7927p;
    }

    public float getStepSize() {
        return this.E;
    }

    public float getThumbElevation() {
        return this.O.f17187a.f17220n;
    }

    public int getThumbRadius() {
        return this.t;
    }

    public ColorStateList getThumbTintList() {
        return this.O.f17187a.f17210c;
    }

    public ColorStateList getTickActiveTintList() {
        return this.K;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.L;
    }

    public ColorStateList getTickTintList() {
        if (this.L.equals(this.K)) {
            return this.K;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.M;
    }

    public int getTrackHeight() {
        return this.f7928q;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.N;
    }

    public int getTrackSidePadding() {
        return this.f7929r;
    }

    public ColorStateList getTrackTintList() {
        if (this.N.equals(this.M)) {
            return this.M;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.G;
    }

    public float getValueFrom() {
        return this.f7935z;
    }

    public float getValueTo() {
        return this.A;
    }

    public List<Float> getValues() {
        return new ArrayList(this.B);
    }

    public final float h(float f10) {
        float f11 = this.f7935z;
        float f12 = (f10 - f11) / (this.A - f11);
        return e() ? 1.0f - f12 : f12;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    public boolean i() {
        if (this.C != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float fH = (h(valueOfTouchPositionAbsolute) * this.G) + this.f7929r;
        this.C = 0;
        float fAbs = Math.abs(this.B.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i10 = 1; i10 < this.B.size(); i10++) {
            float fAbs2 = Math.abs(this.B.get(i10).floatValue() - valueOfTouchPositionAbsolute);
            float fH2 = (h(this.B.get(i10).floatValue()) * this.G) + this.f7929r;
            if (Float.compare(fAbs2, fAbs) > 1) {
                break;
            }
            boolean z10 = !e() ? fH2 - fH >= 0.0f : fH2 - fH <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.C = i10;
                fAbs = fAbs2;
            } else if (Float.compare(fAbs2, fAbs) != 0) {
                continue;
            } else {
                if (Math.abs(fH2 - fH) < this.f7925n) {
                    this.C = -1;
                    return false;
                }
                if (z10) {
                    this.C = i10;
                    fAbs = fAbs2;
                }
            }
        }
        return this.C != -1;
    }

    public final void j(ad.a aVar, float f10) {
        String str = String.format(((float) ((int) f10)) == f10 ? "%.0f" : "%.2f", Float.valueOf(f10));
        if (!TextUtils.equals(aVar.x, str)) {
            aVar.x = str;
            aVar.A.d = true;
            aVar.invalidateSelf();
        }
        int iH = (this.f7929r + ((int) (h(f10) * this.G))) - (aVar.getIntrinsicWidth() / 2);
        int iB = b() - (this.f7932v + this.t);
        aVar.setBounds(iH, iB - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + iH, iB);
        Rect rect = new Rect(aVar.getBounds());
        qc.a.c(k.c(this), this, rect);
        aVar.setBounds(rect);
        ((ViewOverlay) k.d(this).f13208a).add(aVar);
    }

    public final boolean k(float f10, int i10) {
        if (Math.abs(f10 - this.B.get(i10).floatValue()) < 1.0E-4d) {
            return false;
        }
        int i11 = i10 + 1;
        float fFloatValue = i11 >= this.B.size() ? this.A : this.B.get(i11).floatValue();
        int i12 = i10 - 1;
        float fFloatValue2 = i12 < 0 ? this.f7935z : this.B.get(i12).floatValue();
        if (f10 < fFloatValue2) {
            f10 = fFloatValue2;
        } else if (f10 > fFloatValue) {
            f10 = fFloatValue;
        }
        this.B.set(i10, Float.valueOf(f10));
        this.D = i10;
        for (com.google.android.material.slider.a aVar : this.f7923l) {
            this.B.get(i10).floatValue();
            aVar.a();
        }
        AccessibilityManager accessibilityManager = this.f7919h;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return true;
        }
        BaseSlider<S, L, T>.b bVar = this.f7920i;
        if (bVar == null) {
            this.f7920i = new b();
        } else {
            removeCallbacks(bVar);
        }
        BaseSlider<S, L, T>.b bVar2 = this.f7920i;
        bVar2.f7939a = i10;
        postDelayed(bVar2, 200L);
        return true;
    }

    public final void l(int i10, Rect rect) {
        int iH = this.f7929r + ((int) (h(getValues().get(i10).floatValue()) * this.G));
        int iB = b();
        int i11 = this.t;
        rect.set(iH - i11, iB - i11, iH + i11, iB + i11);
    }

    public final void m() {
        if ((!(getBackground() instanceof RippleDrawable)) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iH = (int) ((h(this.B.get(this.D).floatValue()) * this.G) + this.f7929r);
            int iB = b();
            int i10 = this.f7931u;
            background.setHotspotBounds(iH - i10, iB - i10, iH + i10, iB + i10);
        }
    }

    public final void n() {
        if (this.I) {
            float f10 = this.f7935z;
            float f11 = this.A;
            if (f10 >= f11) {
                throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.f7935z), Float.toString(this.A)));
            }
            if (f11 <= f10) {
                throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.A), Float.toString(this.f7935z)));
            }
            if (this.E > 0.0f && !o(f11)) {
                throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.E), Float.toString(this.f7935z), Float.toString(this.A)));
            }
            for (Float f12 : this.B) {
                if (f12.floatValue() < this.f7935z || f12.floatValue() > this.A) {
                    throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(f12.floatValue()), Float.toString(this.f7935z), Float.toString(this.A)));
                }
                if (this.E > 0.0f && !o(f12.floatValue())) {
                    throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(f12.floatValue()), Float.toString(this.f7935z), Float.toString(this.E), Float.toString(this.E)));
                }
            }
            float f13 = this.E;
            if (f13 != 0.0f) {
                if (((int) f13) != f13) {
                    Log.w("BaseSlider", String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f13)));
                }
                float f14 = this.f7935z;
                if (((int) f14) != f14) {
                    Log.w("BaseSlider", String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f14)));
                }
                float f15 = this.A;
                if (((int) f15) != f15) {
                    Log.w("BaseSlider", String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f15)));
                }
            }
            this.I = false;
        }
    }

    public final boolean o(float f10) {
        double dDoubleValue = new BigDecimal(Float.toString(f10)).subtract(new BigDecimal(Float.toString(this.f7935z))).divide(new BigDecimal(Float.toString(this.E)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (ad.a aVar : this.f7922k) {
            ViewGroup viewGroupC = k.c(this);
            if (viewGroupC == null) {
                aVar.getClass();
            } else {
                aVar.getClass();
                int[] iArr = new int[2];
                viewGroupC.getLocationOnScreen(iArr);
                aVar.I = iArr[0];
                viewGroupC.getWindowVisibleDisplayFrame(aVar.C);
                viewGroupC.addOnLayoutChangeListener(aVar.B);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        BaseSlider<S, L, T>.b bVar = this.f7920i;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        for (ad.a aVar : this.f7922k) {
            k2.c cVarD = k.d(this);
            if (cVarD != null) {
                ((ViewOverlay) cVarD.f13208a).remove(aVar);
                ViewGroup viewGroupC = k.c(this);
                if (viewGroupC == null) {
                    aVar.getClass();
                } else {
                    viewGroupC.removeOnLayoutChangeListener(aVar.B);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.I) {
            n();
            if (this.E > 0.0f) {
                a();
            }
        }
        super.onDraw(canvas);
        int iB = b();
        int i10 = this.G;
        float[] activeRange = getActiveRange();
        int i11 = this.f7929r;
        float f10 = i10;
        float f11 = i11 + (activeRange[1] * f10);
        float f12 = i11 + i10;
        Paint paint = this.f7913a;
        if (f11 < f12) {
            float f13 = iB;
            canvas.drawLine(f11, f13, f12, f13, paint);
        }
        float f14 = this.f7929r;
        float f15 = (activeRange[0] * f10) + f14;
        if (f15 > f14) {
            float f16 = iB;
            canvas.drawLine(f14, f16, f15, f16, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.f7935z) {
            int i12 = this.G;
            float[] activeRange2 = getActiveRange();
            float f17 = this.f7929r;
            float f18 = i12;
            float f19 = iB;
            canvas.drawLine((activeRange2[0] * f18) + f17, f19, (activeRange2[1] * f18) + f17, f19, this.f7914b);
        }
        if (this.E > 0.0f) {
            float[] activeRange3 = getActiveRange();
            int iRound = Math.round(activeRange3[0] * ((this.F.length / 2) - 1));
            int iRound2 = Math.round(activeRange3[1] * ((this.F.length / 2) - 1));
            float[] fArr = this.F;
            int i13 = iRound * 2;
            Paint paint2 = this.f7916e;
            canvas.drawPoints(fArr, 0, i13, paint2);
            int i14 = iRound2 * 2;
            canvas.drawPoints(this.F, i13, i14 - i13, this.f7917f);
            float[] fArr2 = this.F;
            canvas.drawPoints(fArr2, i14, fArr2.length - i14, paint2);
        }
        if ((this.f7934y || isFocused()) && isEnabled()) {
            int i15 = this.G;
            if (!(getBackground() instanceof RippleDrawable)) {
                int iH = (int) ((h(this.B.get(this.D).floatValue()) * i15) + this.f7929r);
                if (Build.VERSION.SDK_INT < 28) {
                    int i16 = this.f7931u;
                    canvas.clipRect(iH - i16, iB - i16, iH + i16, i16 + iB, Region.Op.UNION);
                }
                canvas.drawCircle(iH, iB, this.f7931u, this.d);
            }
            if (this.C != -1 && this.f7927p != 2) {
                ArrayList arrayList = this.f7922k;
                Iterator it = arrayList.iterator();
                for (int i17 = 0; i17 < this.B.size() && it.hasNext(); i17++) {
                    if (i17 != this.D) {
                        j((ad.a) it.next(), this.B.get(i17).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.B.size())));
                }
                j((ad.a) it.next(), this.B.get(this.D).floatValue());
            }
        }
        int i18 = this.G;
        if (!isEnabled()) {
            Iterator<Float> it2 = this.B.iterator();
            while (it2.hasNext()) {
                canvas.drawCircle((h(it2.next().floatValue()) * i18) + this.f7929r, iB, this.t, this.f7915c);
            }
        }
        for (Float f20 : this.B) {
            canvas.save();
            int iH2 = this.f7929r + ((int) (h(f20.floatValue()) * i18));
            int i19 = this.t;
            canvas.translate(iH2 - i19, iB - i19);
            this.O.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        c cVar = this.f7918g;
        if (!z10) {
            this.C = -1;
            Iterator it = this.f7922k.iterator();
            while (it.hasNext()) {
                ((ViewOverlay) k.d(this).f13208a).remove((ad.a) it.next());
            }
            cVar.j(this.D);
            return;
        }
        if (i10 == 1) {
            f(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
        } else if (i10 == 2) {
            f(Integer.MIN_VALUE);
        } else if (i10 == 17) {
            g(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
        } else if (i10 == 66) {
            g(Integer.MIN_VALUE);
        }
        cVar.w(this.D);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        boolean zF;
        if (!isEnabled()) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (this.B.size() == 1) {
            this.C = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.C == -1) {
            if (i10 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    zF = f(1);
                } else if (keyEvent.isShiftPressed()) {
                    zF = f(-1);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                boolValueOf = Boolean.valueOf(zF);
            } else if (i10 == 66) {
                this.C = this.D;
                postInvalidate();
                boolValueOf = Boolean.TRUE;
            } else if (i10 == 81) {
                f(1);
                boolValueOf = Boolean.TRUE;
            } else {
                if (i10 == 69) {
                    f(-1);
                } else if (i10 != 70) {
                    switch (i10) {
                        case 21:
                            g(-1);
                            break;
                        case 22:
                            g(1);
                            break;
                        case 23:
                            this.C = this.D;
                            postInvalidate();
                            break;
                    }
                } else {
                    f(1);
                }
                boolValueOf = Boolean.TRUE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i10, keyEvent);
        }
        boolean zIsLongPress = this.H | keyEvent.isLongPress();
        this.H = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f10 = this.E;
            fRound = f10 != 0.0f ? f10 : 1.0f;
            float f11 = (this.A - this.f7935z) / fRound;
            float f12 = 20;
            if (f11 > f12) {
                fRound *= Math.round(f11 / f12);
            }
        } else {
            float f13 = this.E;
            if (f13 != 0.0f) {
                fRound = f13;
            }
        }
        if (i10 == 21) {
            if (!e()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i10 != 22) {
            if (i10 == 69) {
                fRound = -fRound;
            } else if (i10 == 70 || i10 == 81) {
            }
            fValueOf = Float.valueOf(fRound);
        } else {
            if (e()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (k(fValueOf.floatValue() + this.B.get(this.C).floatValue(), this.C)) {
                m();
                postInvalidate();
            }
            return true;
        }
        if (i10 != 23) {
            if (i10 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return f(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return f(-1);
                }
                return false;
            }
            if (i10 != 66) {
                return super.onKeyDown(i10, keyEvent);
            }
        }
        this.C = -1;
        Iterator it = this.f7922k.iterator();
        while (it.hasNext()) {
            ((ViewOverlay) k.d(this).f13208a).remove((ad.a) it.next());
        }
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        this.H = false;
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(this.f7926o + (this.f7927p == 1 ? ((ad.a) this.f7922k.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        this.f7935z = dVar.f7943a;
        this.A = dVar.f7944b;
        setValuesInternal(dVar.f7945c);
        this.E = dVar.d;
        if (dVar.f7946e) {
            requestFocus();
        }
        c();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f7943a = this.f7935z;
        dVar.f7944b = this.A;
        dVar.f7945c = new ArrayList<>(this.B);
        dVar.d = this.E;
        dVar.f7946e = hasFocus();
        return dVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.G = Math.max(i10 - (this.f7929r * 2), 0);
        if (this.E > 0.0f) {
            a();
        }
        m();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10 = false;
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f10 = (x - this.f7929r) / this.G;
        this.P = f10;
        float fMax = Math.max(0.0f, f10);
        this.P = fMax;
        this.P = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f7924m;
        if (actionMasked != 0) {
            int i10 = this.f7925n;
            if (actionMasked == 1) {
                this.f7934y = false;
                MotionEvent motionEvent2 = this.x;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                    float f11 = i10;
                    if (Math.abs(this.x.getX() - motionEvent.getX()) <= f11 && Math.abs(this.x.getY() - motionEvent.getY()) <= f11) {
                        i();
                    }
                }
                if (this.C != -1) {
                    k(getValueOfTouchPosition(), this.C);
                    this.C = -1;
                }
                Iterator it = this.f7922k.iterator();
                while (it.hasNext()) {
                    ((ViewOverlay) k.d(this).f13208a).remove((ad.a) it.next());
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((com.google.android.material.slider.b) it2.next()).a();
                }
            } else if (actionMasked == 2) {
                if (!this.f7934y) {
                    if (Math.abs(x - this.f7933w) < i10) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((com.google.android.material.slider.b) it3.next()).b();
                    }
                }
                if (i()) {
                    this.f7934y = true;
                    k(getValueOfTouchPosition(), this.C);
                    m();
                }
            }
            invalidate();
        } else {
            this.f7933w = x;
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (((ViewGroup) parent).shouldDelayChildPressedState()) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (i()) {
                    requestFocus();
                    this.f7934y = true;
                    k(getValueOfTouchPosition(), this.C);
                    m();
                    invalidate();
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        ((com.google.android.material.slider.b) it4.next()).b();
                    }
                }
            }
        }
        setPressed(this.f7934y);
        this.x = MotionEvent.obtain(motionEvent);
        return true;
    }

    public void setActiveThumbIndex(int i10) {
        this.C = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i10) {
        if (i10 < 0 || i10 >= this.B.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.D = i10;
        this.f7918g.w(i10);
        postInvalidate();
    }

    public void setHaloRadius(int i10) {
        if (i10 == this.f7931u) {
            return;
        }
        this.f7931u = i10;
        Drawable background = getBackground();
        if ((!(getBackground() instanceof RippleDrawable)) || !(background instanceof RippleDrawable)) {
            postInvalidate();
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) background;
        int i11 = this.f7931u;
        if (Build.VERSION.SDK_INT >= 23) {
            rippleDrawable.setRadius(i11);
            return;
        }
        try {
            RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE).invoke(rippleDrawable, Integer.valueOf(i11));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
            throw new IllegalStateException("Couldn't set RippleDrawable radius", e4);
        }
    }

    public void setHaloRadiusResource(int i10) {
        setHaloRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.J)) {
            return;
        }
        this.J = colorStateList;
        Drawable background = getBackground();
        if (!(!(getBackground() instanceof RippleDrawable)) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        Paint paint = this.d;
        paint.setColor(d(colorStateList));
        paint.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i10) {
        if (this.f7927p != i10) {
            this.f7927p = i10;
            requestLayout();
        }
    }

    public void setLabelFormatter(com.google.android.material.slider.c cVar) {
    }

    public void setStepSize(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f10), Float.toString(this.f7935z), Float.toString(this.A)));
        }
        if (this.E != f10) {
            this.E = f10;
            this.I = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f10) {
        this.O.k(f10);
    }

    public void setThumbElevationResource(int i10) {
        setThumbElevation(getResources().getDimension(i10));
    }

    public void setThumbRadius(int i10) {
        if (i10 == this.t) {
            return;
        }
        this.t = i10;
        g gVar = this.O;
        vc.k.a aVar = new vc.k.a();
        float f10 = this.t;
        fd.b bVarX = m.x(0);
        aVar.f17242a = bVarX;
        float fB = vc.k.a.b(bVarX);
        if (fB != -1.0f) {
            aVar.f17245e = new vc.a(fB);
        }
        aVar.f17243b = bVarX;
        float fB2 = vc.k.a.b(bVarX);
        if (fB2 != -1.0f) {
            aVar.f17246f = new vc.a(fB2);
        }
        aVar.f17244c = bVarX;
        float fB3 = vc.k.a.b(bVarX);
        if (fB3 != -1.0f) {
            aVar.f17247g = new vc.a(fB3);
        }
        aVar.d = bVarX;
        float fB4 = vc.k.a.b(bVarX);
        if (fB4 != -1.0f) {
            aVar.f17248h = new vc.a(fB4);
        }
        aVar.c(f10);
        gVar.setShapeAppearanceModel(new vc.k(aVar));
        int i11 = this.t * 2;
        gVar.setBounds(0, 0, i11, i11);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i10) {
        setThumbRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.O.l(colorStateList);
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.K)) {
            return;
        }
        this.K = colorStateList;
        this.f7917f.setColor(d(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.L)) {
            return;
        }
        this.L = colorStateList;
        this.f7916e.setColor(d(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.M)) {
            return;
        }
        this.M = colorStateList;
        this.f7914b.setColor(d(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i10) {
        if (this.f7928q != i10) {
            this.f7928q = i10;
            this.f7913a.setStrokeWidth(i10);
            this.f7914b.setStrokeWidth(this.f7928q);
            this.f7916e.setStrokeWidth(this.f7928q / 2.0f);
            this.f7917f.setStrokeWidth(this.f7928q / 2.0f);
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.N)) {
            return;
        }
        this.N = colorStateList;
        this.f7913a.setColor(d(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f10) {
        this.f7935z = f10;
        this.I = true;
        postInvalidate();
    }

    public void setValueTo(float f10) {
        this.A = f10;
        this.I = true;
        postInvalidate();
    }

    public void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    public void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }
}
