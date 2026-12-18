package sc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import f4.f;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f16050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f16051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16052c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorStateList f16054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f16056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f16057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16059k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f16060l;

    public class a extends f.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.wps.system.b f16061a;

        public a(androidx.appcompat.widget.wps.system.b bVar) {
            this.f16061a = bVar;
        }

        @Override // f4.f.c
        public final void c(int i10) {
            d.this.f16059k = true;
            this.f16061a.B(i10);
        }

        @Override // f4.f.c
        public final void d(Typeface typeface) {
            d dVar = d.this;
            dVar.f16060l = Typeface.create(typeface, dVar.f16052c);
            dVar.f16059k = true;
            this.f16061a.C(dVar.f16060l, false);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a0.a.P);
        this.f16050a = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f16051b = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f16052c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i11 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f16058j = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
        this.f16053e = typedArrayObtainStyledAttributes.getString(i11);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f16054f = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f16055g = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f16056h = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f16057i = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        Typeface typeface;
        String str;
        Typeface typeface2 = this.f16060l;
        int i10 = this.f16052c;
        if (typeface2 == null && (str = this.f16053e) != null) {
            this.f16060l = Typeface.create(str, i10);
        }
        if (this.f16060l == null) {
            int i11 = this.d;
            if (i11 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i11 != 2) {
                typeface = i11 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            this.f16060l = typeface;
            this.f16060l = Typeface.create(this.f16060l, i10);
        }
    }

    public final void b(Context context, androidx.appcompat.widget.wps.system.b bVar) {
        a();
        int i10 = this.f16058j;
        if (i10 == 0) {
            this.f16059k = true;
        }
        if (this.f16059k) {
            bVar.C(this.f16060l, true);
            return;
        }
        try {
            a aVar = new a(bVar);
            ThreadLocal<TypedValue> threadLocal = f.f11028a;
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                f.b(context, i10, new TypedValue(), 0, aVar, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f16059k = true;
            bVar.B(1);
        } catch (Exception e4) {
            Log.d("TextAppearance", "Error loading font " + this.f16053e, e4);
            this.f16059k = true;
            bVar.B(-3);
        }
    }

    public final void c(Context context, TextPaint textPaint, androidx.appcompat.widget.wps.system.b bVar) {
        a();
        d(textPaint, this.f16060l);
        b(context, new e(this, textPaint, bVar));
        ColorStateList colorStateList = this.f16051b;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f16054f;
        textPaint.setShadowLayer(this.f16057i, this.f16055g, this.f16056h, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void d(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i10 = (~typeface.getStyle()) & this.f16052c;
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f16050a);
    }
}
