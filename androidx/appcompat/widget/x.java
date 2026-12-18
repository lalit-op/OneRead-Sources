package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f2914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0 f2915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y0 f2916c;
    public y0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0 f2917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y0 f2918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y0 f2919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y0 f2920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z f2921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2922j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2923k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f2924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2925m;

    public class a extends f4.f.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f2928c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f2926a = i10;
            this.f2927b = i11;
            this.f2928c = weakReference;
        }

        @Override // f4.f.c
        public final void c(int i10) {
        }

        @Override // f4.f.c
        public final void d(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f2926a) != -1) {
                typeface = Typeface.create(typeface, i10, (this.f2927b & 2) != 0);
            }
            x xVar = x.this;
            if (xVar.f2925m) {
                xVar.f2924l = typeface;
                TextView textView = (TextView) this.f2928c.get();
                if (textView != null) {
                    textView.setTypeface(typeface, xVar.f2922j);
                }
            }
        }
    }

    public x(TextView textView) {
        this.f2914a = textView;
        this.f2921i = new z(textView);
    }

    public static y0 c(Context context, g gVar, int i10) {
        ColorStateList colorStateListI;
        synchronized (gVar) {
            colorStateListI = gVar.f2294a.i(context, i10);
        }
        if (colorStateListI == null) {
            return null;
        }
        y0 y0Var = new y0();
        y0Var.d = true;
        y0Var.f2930a = colorStateListI;
        return y0Var;
    }

    public final void a(Drawable drawable, y0 y0Var) {
        if (drawable == null || y0Var == null) {
            return;
        }
        g.e(drawable, y0Var, this.f2914a.getDrawableState());
    }

    public final void b() {
        y0 y0Var = this.f2915b;
        TextView textView = this.f2914a;
        if (y0Var != null || this.f2916c != null || this.d != null || this.f2917e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f2915b);
            a(compoundDrawables[1], this.f2916c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.f2917e);
        }
        if (this.f2918f == null && this.f2919g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f2918f);
        a(compoundDrawablesRelative[2], this.f2919g);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public final void d(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        ColorStateList colorStateListB;
        ColorStateList colorStateListB2;
        ColorStateList colorStateListB3;
        String strJ;
        String strJ2;
        Paint.FontMetricsInt fontMetricsInt;
        int i11;
        int resourceId;
        int i12;
        int i13;
        int i14;
        TextView textView = this.f2914a;
        Context context = textView.getContext();
        g gVarA = g.a();
        int[] iArr = a0.b.f96i;
        a1 a1VarM = a1.m(context, attributeSet, iArr, i10);
        n4.n.l(textView, textView.getContext(), iArr, attributeSet, a1VarM.f2224b, i10);
        int i15 = a1VarM.i(0, -1);
        if (a1VarM.l(3)) {
            this.f2915b = c(context, gVarA, a1VarM.i(3, 0));
        }
        if (a1VarM.l(1)) {
            this.f2916c = c(context, gVarA, a1VarM.i(1, 0));
        }
        if (a1VarM.l(4)) {
            this.d = c(context, gVarA, a1VarM.i(4, 0));
        }
        if (a1VarM.l(2)) {
            this.f2917e = c(context, gVarA, a1VarM.i(2, 0));
        }
        int i16 = Build.VERSION.SDK_INT;
        if (a1VarM.l(5)) {
            this.f2918f = c(context, gVarA, a1VarM.i(5, 0));
        }
        if (a1VarM.l(6)) {
            this.f2919g = c(context, gVarA, a1VarM.i(6, 0));
        }
        a1VarM.n();
        boolean z11 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = a0.b.f110y;
        if (i15 != -1) {
            a1 a1Var = new a1(context, context.obtainStyledAttributes(i15, iArr2));
            if (z11 || !a1Var.l(14)) {
                zA = false;
                z10 = false;
            } else {
                zA = a1Var.a(14, false);
                z10 = true;
            }
            i(context, a1Var);
            if (i16 < 23) {
                colorStateListB = a1Var.l(3) ? a1Var.b(3) : null;
                if (a1Var.l(4)) {
                    colorStateListB2 = a1Var.b(4);
                    i14 = 5;
                } else {
                    i14 = 5;
                    colorStateListB2 = null;
                }
                if (a1Var.l(i14)) {
                    colorStateListB3 = a1Var.b(i14);
                    i12 = 15;
                }
                if (a1Var.l(i12)) {
                    strJ = a1Var.j(i12);
                    i13 = 26;
                } else {
                    i13 = 26;
                    strJ = null;
                }
                if (i16 >= i13 || !a1Var.l(13)) {
                    strJ2 = null;
                } else {
                    strJ2 = a1Var.j(13);
                }
                a1Var.n();
            } else {
                colorStateListB = null;
                colorStateListB2 = null;
            }
            i12 = 15;
            colorStateListB3 = null;
            if (a1Var.l(i12)) {
                strJ = a1Var.j(i12);
                i13 = 26;
            } else {
                i13 = 26;
                strJ = null;
            }
            if (i16 >= i13) {
                strJ2 = null;
            } else {
                strJ2 = null;
            }
            a1Var.n();
        } else {
            zA = false;
            z10 = false;
            colorStateListB = null;
            colorStateListB2 = null;
            colorStateListB3 = null;
            strJ = null;
            strJ2 = null;
        }
        a1 a1Var2 = new a1(context, context.obtainStyledAttributes(attributeSet, iArr2, i10, 0));
        if (!z11 && a1Var2.l(14)) {
            zA = a1Var2.a(14, false);
            z10 = true;
        }
        if (i16 < 23) {
            if (a1Var2.l(3)) {
                colorStateListB = a1Var2.b(3);
            }
            if (a1Var2.l(4)) {
                colorStateListB2 = a1Var2.b(4);
            }
            if (a1Var2.l(5)) {
                colorStateListB3 = a1Var2.b(5);
            }
        }
        ColorStateList colorStateList = colorStateListB;
        ColorStateList colorStateList2 = colorStateListB2;
        ColorStateList colorStateList3 = colorStateListB3;
        if (a1Var2.l(15)) {
            strJ = a1Var2.j(15);
        }
        String str = strJ;
        if (i16 >= 26 && a1Var2.l(13)) {
            strJ2 = a1Var2.j(13);
        }
        String str2 = strJ2;
        if (i16 >= 28 && a1Var2.l(0) && a1Var2.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        i(context, a1Var2);
        a1Var2.n();
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            textView.setHintTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            textView.setLinkTextColor(colorStateList3);
        }
        if (!z11 && z10) {
            textView.setAllCaps(zA);
        }
        Typeface typeface = this.f2924l;
        if (typeface != null) {
            if (this.f2923k == -1) {
                textView.setTypeface(typeface, this.f2922j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            textView.setFontVariationSettings(str2);
        }
        if (str != null) {
            if (i16 >= 24) {
                textView.setTextLocales(LocaleList.forLanguageTags(str));
            } else {
                textView.setTextLocale(Locale.forLanguageTag(str.substring(0, str.indexOf(44))));
            }
        }
        int[] iArr3 = a0.b.f97j;
        z zVar = this.f2921i;
        Context context2 = zVar.f2943j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i10, 0);
        TextView textView2 = zVar.f2942i;
        n4.n.l(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes, i10);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            zVar.f2935a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i17 = 0; i17 < length; i17++) {
                    iArr4[i17] = typedArrayObtainTypedArray.getDimensionPixelSize(i17, -1);
                }
                zVar.f2939f = z.b(iArr4);
                zVar.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zVar.i()) {
            zVar.f2935a = 0;
        } else if (zVar.f2935a == 1) {
            if (!zVar.f2940g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i11 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i11 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i11, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                zVar.j(dimension2, dimension3, dimension);
            }
            zVar.g();
        }
        if (p4.b.V && zVar.f2935a != 0) {
            int[] iArr5 = zVar.f2939f;
            if (iArr5.length > 0) {
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(zVar.d), Math.round(zVar.f2938e), Math.round(zVar.f2937c), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr5, 0);
                }
            }
        }
        a1 a1Var3 = new a1(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int i18 = a1Var3.i(8, -1);
        Drawable drawableB = i18 != -1 ? gVarA.b(context, i18) : null;
        int i19 = a1Var3.i(13, -1);
        Drawable drawableB2 = i19 != -1 ? gVarA.b(context, i19) : null;
        int i20 = a1Var3.i(9, -1);
        Drawable drawableB3 = i20 != -1 ? gVarA.b(context, i20) : null;
        int i21 = a1Var3.i(6, -1);
        Drawable drawableB4 = i21 != -1 ? gVarA.b(context, i21) : null;
        int i22 = a1Var3.i(10, -1);
        Drawable drawableB5 = i22 != -1 ? gVarA.b(context, i22) : null;
        int i23 = a1Var3.i(7, -1);
        Drawable drawableB6 = i23 != -1 ? gVarA.b(context, i23) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable2 = compoundDrawablesRelative2[2];
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (a1Var3.l(11)) {
            ColorStateList colorStateListB4 = a1Var3.b(11);
            if (Build.VERSION.SDK_INT >= 24) {
                textView.setCompoundDrawableTintList(colorStateListB4);
            } else if (textView instanceof p4.h) {
                ((p4.h) textView).setSupportCompoundDrawablesTintList(colorStateListB4);
            }
        }
        if (a1Var3.l(12)) {
            fontMetricsInt = null;
            PorterDuff.Mode modeD = g0.d(a1Var3.h(12, -1), null);
            if (Build.VERSION.SDK_INT >= 24) {
                textView.setCompoundDrawableTintMode(modeD);
            } else if (textView instanceof p4.h) {
                ((p4.h) textView).setSupportCompoundDrawablesTintMode(modeD);
            }
        } else {
            fontMetricsInt = null;
        }
        int iD = a1Var3.d(14, -1);
        int iD2 = a1Var3.d(17, -1);
        int iD3 = a1Var3.d(18, -1);
        a1Var3.n();
        if (iD != -1) {
            p4.g.b(textView, iD);
        }
        if (iD2 != -1) {
            p4.g.c(textView, iD2);
        }
        if (iD3 != -1) {
            a0.a.m(iD3);
            int fontMetricsInt2 = textView.getPaint().getFontMetricsInt(fontMetricsInt);
            if (iD3 != fontMetricsInt2) {
                textView.setLineSpacing(iD3 - fontMetricsInt2, 1.0f);
            }
        }
    }

    public final void e(Context context, int i10) {
        String strJ;
        ColorStateList colorStateListB;
        a1 a1Var = new a1(context, context.obtainStyledAttributes(i10, a0.b.f110y));
        boolean zL = a1Var.l(14);
        TextView textView = this.f2914a;
        if (zL) {
            textView.setAllCaps(a1Var.a(14, false));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 23 && a1Var.l(3) && (colorStateListB = a1Var.b(3)) != null) {
            textView.setTextColor(colorStateListB);
        }
        if (a1Var.l(0) && a1Var.d(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        i(context, a1Var);
        if (i11 >= 26 && a1Var.l(13) && (strJ = a1Var.j(13)) != null) {
            textView.setFontVariationSettings(strJ);
        }
        a1Var.n();
        Typeface typeface = this.f2924l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f2922j);
        }
    }

    public final void f(int i10, int i11, int i12, int i13) {
        z zVar = this.f2921i;
        if (zVar.i()) {
            DisplayMetrics displayMetrics = zVar.f2943j.getResources().getDisplayMetrics();
            zVar.j(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (zVar.g()) {
                zVar.a();
            }
        }
    }

    public final void g(int[] iArr, int i10) {
        z zVar = this.f2921i;
        if (zVar.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = zVar.f2943j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                zVar.f2939f = z.b(iArrCopyOf);
                if (!zVar.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                zVar.f2940g = false;
            }
            if (zVar.g()) {
                zVar.a();
            }
        }
    }

    public final void h(int i10) {
        z zVar = this.f2921i;
        if (zVar.i()) {
            if (i10 == 0) {
                zVar.f2935a = 0;
                zVar.d = -1.0f;
                zVar.f2938e = -1.0f;
                zVar.f2937c = -1.0f;
                zVar.f2939f = new int[0];
                zVar.f2936b = false;
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Unknown auto-size text type: ", i10));
            }
            DisplayMetrics displayMetrics = zVar.f2943j.getResources().getDisplayMetrics();
            zVar.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (zVar.g()) {
                zVar.a();
            }
        }
    }

    public final void i(Context context, a1 a1Var) {
        String strJ;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f2922j = a1Var.h(2, this.f2922j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iH = a1Var.h(11, -1);
            this.f2923k = iH;
            if (iH != -1) {
                this.f2922j = (this.f2922j & 2) | 0;
            }
        }
        if (!a1Var.l(10) && !a1Var.l(12)) {
            if (a1Var.l(1)) {
                this.f2925m = false;
                int iH2 = a1Var.h(1, 1);
                if (iH2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iH2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iH2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f2924l = typeface;
                return;
            }
            return;
        }
        this.f2924l = null;
        int i11 = a1Var.l(12) ? 12 : 10;
        int i12 = this.f2923k;
        int i13 = this.f2922j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceG = a1Var.g(i11, this.f2922j, new a(i12, i13, new WeakReference(this.f2914a)));
                if (typefaceG != null) {
                    if (i10 >= 28 && this.f2923k != -1) {
                        typefaceG = Typeface.create(Typeface.create(typefaceG, 0), this.f2923k, (this.f2922j & 2) != 0);
                    }
                    this.f2924l = typefaceG;
                }
                this.f2925m = this.f2924l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2924l != null || (strJ = a1Var.j(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f2923k == -1) {
            typefaceCreate = Typeface.create(strJ, this.f2922j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strJ, 0), this.f2923k, (this.f2922j & 2) != 0);
        }
        this.f2924l = typefaceCreate;
    }
}
