package vc;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f17230m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.b f17231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.b f17232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.b f17233c;
    public final fd.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f17234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f17235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f17236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f17237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f17238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f17239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f17240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f17241l;

    public k() {
        this.f17231a = new j();
        this.f17232b = new j();
        this.f17233c = new j();
        this.d = new j();
        this.f17234e = new vc.a(0.0f);
        this.f17235f = new vc.a(0.0f);
        this.f17236g = new vc.a(0.0f);
        this.f17237h = new vc.a(0.0f);
        this.f17238i = new e();
        this.f17239j = new e();
        this.f17240k = new e();
        this.f17241l = new e();
    }

    public static a a(Context context, int i10, int i11, c cVar) {
        if (i11 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
            i10 = i11;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a0.a.I);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(3, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(4, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(2, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(1, i12);
            c cVarD = d(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarD2 = d(typedArrayObtainStyledAttributes, 8, cVarD);
            c cVarD3 = d(typedArrayObtainStyledAttributes, 9, cVarD);
            c cVarD4 = d(typedArrayObtainStyledAttributes, 7, cVarD);
            c cVarD5 = d(typedArrayObtainStyledAttributes, 6, cVarD);
            a aVar = new a();
            fd.b bVarX = a.m.x(i13);
            aVar.f17242a = bVarX;
            float fB = a.b(bVarX);
            if (fB != -1.0f) {
                aVar.f17245e = new vc.a(fB);
            }
            aVar.f17245e = cVarD2;
            fd.b bVarX2 = a.m.x(i14);
            aVar.f17243b = bVarX2;
            float fB2 = a.b(bVarX2);
            if (fB2 != -1.0f) {
                aVar.f17246f = new vc.a(fB2);
            }
            aVar.f17246f = cVarD3;
            fd.b bVarX3 = a.m.x(i15);
            aVar.f17244c = bVarX3;
            float fB3 = a.b(bVarX3);
            if (fB3 != -1.0f) {
                aVar.f17247g = new vc.a(fB3);
            }
            aVar.f17247g = cVarD4;
            fd.b bVarX4 = a.m.x(i16);
            aVar.d = bVarX4;
            float fB4 = a.b(bVarX4);
            if (fB4 != -1.0f) {
                aVar.f17248h = new vc.a(fB4);
            }
            aVar.f17248h = cVarD5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static a b(Context context, AttributeSet attributeSet, int i10, int i11) {
        return c(context, attributeSet, i10, i11, new vc.a(0));
    }

    public static a c(Context context, AttributeSet attributeSet, int i10, int i11, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.C, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static c d(TypedArray typedArray, int i10, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i11 = typedValuePeekValue.type;
        if (i11 == 5) {
            return new vc.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i11 == 6 ? new i(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean e(RectF rectF) {
        boolean z10 = this.f17241l.getClass().equals(e.class) && this.f17239j.getClass().equals(e.class) && this.f17238i.getClass().equals(e.class) && this.f17240k.getClass().equals(e.class);
        float fA = this.f17234e.a(rectF);
        return z10 && ((this.f17235f.a(rectF) > fA ? 1 : (this.f17235f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f17237h.a(rectF) > fA ? 1 : (this.f17237h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f17236g.a(rectF) > fA ? 1 : (this.f17236g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f17232b instanceof j) && (this.f17231a instanceof j) && (this.f17233c instanceof j) && (this.d instanceof j));
    }

    public final k f(float f10) {
        a aVar = new a(this);
        aVar.c(f10);
        return new k(aVar);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public fd.b f17242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public fd.b f17243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public fd.b f17244c;
        public fd.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f17245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f17246f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c f17247g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f17248h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public e f17249i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final e f17250j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public e f17251k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final e f17252l;

        public a() {
            this.f17242a = new j();
            this.f17243b = new j();
            this.f17244c = new j();
            this.d = new j();
            this.f17245e = new vc.a(0.0f);
            this.f17246f = new vc.a(0.0f);
            this.f17247g = new vc.a(0.0f);
            this.f17248h = new vc.a(0.0f);
            this.f17249i = new e();
            this.f17250j = new e();
            this.f17251k = new e();
            this.f17252l = new e();
        }

        public static float b(fd.b bVar) {
            if (bVar instanceof j) {
                return ((j) bVar).t;
            }
            if (bVar instanceof d) {
                return ((d) bVar).t;
            }
            return -1.0f;
        }

        public final k a() {
            return new k(this);
        }

        public final void c(float f10) {
            this.f17245e = new vc.a(f10);
            this.f17246f = new vc.a(f10);
            this.f17247g = new vc.a(f10);
            this.f17248h = new vc.a(f10);
        }

        public a(k kVar) {
            this.f17242a = new j();
            this.f17243b = new j();
            this.f17244c = new j();
            this.d = new j();
            this.f17245e = new vc.a(0.0f);
            this.f17246f = new vc.a(0.0f);
            this.f17247g = new vc.a(0.0f);
            this.f17248h = new vc.a(0.0f);
            this.f17249i = new e();
            this.f17250j = new e();
            this.f17251k = new e();
            this.f17252l = new e();
            this.f17242a = kVar.f17231a;
            this.f17243b = kVar.f17232b;
            this.f17244c = kVar.f17233c;
            this.d = kVar.d;
            this.f17245e = kVar.f17234e;
            this.f17246f = kVar.f17235f;
            this.f17247g = kVar.f17236g;
            this.f17248h = kVar.f17237h;
            this.f17249i = kVar.f17238i;
            this.f17250j = kVar.f17239j;
            this.f17251k = kVar.f17240k;
            this.f17252l = kVar.f17241l;
        }
    }

    public k(a aVar) {
        this.f17231a = aVar.f17242a;
        this.f17232b = aVar.f17243b;
        this.f17233c = aVar.f17244c;
        this.d = aVar.d;
        this.f17234e = aVar.f17245e;
        this.f17235f = aVar.f17246f;
        this.f17236g = aVar.f17247g;
        this.f17237h = aVar.f17248h;
        this.f17238i = aVar.f17249i;
        this.f17239j = aVar.f17250j;
        this.f17240k = aVar.f17251k;
        this.f17241l = aVar.f17252l;
    }
}
