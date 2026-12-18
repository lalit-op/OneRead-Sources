package dc;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.g;
import qc.i;
import sc.c;
import sc.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Drawable implements g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f10367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vc.g f10368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f10369c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f10372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0101a f10373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference<View> f10380o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<ViewGroup> f10381p;

    /* JADX INFO: renamed from: dc.a$a, reason: collision with other inner class name */
    public static final class C0101a implements Parcelable {
        public static final Parcelable.Creator<C0101a> CREATOR = new C0102a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10384c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f10386f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f10387g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f10388h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f10389i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f10390j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f10391k;

        /* JADX INFO: renamed from: dc.a$a$a, reason: collision with other inner class name */
        public static class C0102a implements Parcelable.Creator<C0101a> {
            @Override // android.os.Parcelable.Creator
            public final C0101a createFromParcel(Parcel parcel) {
                return new C0101a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C0101a[] newArray(int i10) {
                return new C0101a[i10];
            }
        }

        public C0101a(Context context) {
            this.f10384c = FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.d = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, a0.a.P);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListA = c.a(context, typedArrayObtainStyledAttributes, 3);
            c.a(context, typedArrayObtainStyledAttributes, 4);
            c.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i10 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i10, 0);
            typedArrayObtainStyledAttributes.getString(i10);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            c.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.f10383b = colorStateListA.getDefaultColor();
            this.f10386f = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.f10387g = R.plurals.mtrl_badge_content_description;
            this.f10388h = R.string.mtrl_exceed_max_badge_number_content_description;
        }

        public C0101a(Parcel parcel) {
            this.f10384c = FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.d = -1;
            this.f10382a = parcel.readInt();
            this.f10383b = parcel.readInt();
            this.f10384c = parcel.readInt();
            this.d = parcel.readInt();
            this.f10385e = parcel.readInt();
            this.f10386f = parcel.readString();
            this.f10387g = parcel.readInt();
            this.f10389i = parcel.readInt();
            this.f10390j = parcel.readInt();
            this.f10391k = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f10382a);
            parcel.writeInt(this.f10383b);
            parcel.writeInt(this.f10384c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.f10385e);
            parcel.writeString(this.f10386f.toString());
            parcel.writeInt(this.f10387g);
            parcel.writeInt(this.f10389i);
            parcel.writeInt(this.f10390j);
            parcel.writeInt(this.f10391k);
        }
    }

    public a(Context context) {
        d dVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f10367a = weakReference;
        i.c(context, i.f15580b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.d = new Rect();
        this.f10368b = new vc.g();
        this.f10370e = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.f10372g = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f10371f = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        g gVar = new g(this);
        this.f10369c = gVar;
        gVar.f15572a.setTextAlign(Paint.Align.CENTER);
        this.f10373h = new C0101a(context);
        Context context3 = weakReference.get();
        if (context3 == null || gVar.f15576f == (dVar = new d(context3, R.style.TextAppearance_MaterialComponents_Badge)) || (context2 = weakReference.get()) == null) {
            return;
        }
        gVar.b(dVar, context2);
        h();
    }

    @Override // qc.g.b
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        if (d() <= this.f10376k) {
            return Integer.toString(d());
        }
        Context context = this.f10367a.get();
        return context == null ? "" : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f10376k), "+");
    }

    public final String c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        boolean zE = e();
        C0101a c0101a = this.f10373h;
        if (!zE) {
            return c0101a.f10386f;
        }
        if (c0101a.f10387g <= 0 || (context = this.f10367a.get()) == null) {
            return null;
        }
        int iD = d();
        int i10 = this.f10376k;
        return iD <= i10 ? context.getResources().getQuantityString(c0101a.f10387g, d(), Integer.valueOf(d())) : context.getString(c0101a.f10388h, Integer.valueOf(i10));
    }

    public final int d() {
        if (e()) {
            return this.f10373h.d;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.f10373h.f10384c == 0 || !isVisible()) {
            return;
        }
        this.f10368b.draw(canvas);
        if (e()) {
            Rect rect = new Rect();
            String strB = b();
            g gVar = this.f10369c;
            gVar.f15572a.getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.f10374i, this.f10375j + (rect.height() / 2), gVar.f15572a);
        }
    }

    public final boolean e() {
        return this.f10373h.d != -1;
    }

    public final void f(int i10) {
        C0101a c0101a = this.f10373h;
        if (c0101a.f10389i != i10) {
            c0101a.f10389i = i10;
            WeakReference<View> weakReference = this.f10380o;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.f10380o.get();
            WeakReference<ViewGroup> weakReference2 = this.f10381p;
            ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
            this.f10380o = new WeakReference<>(view);
            this.f10381p = new WeakReference<>(viewGroup);
            h();
            invalidateSelf();
        }
    }

    public final void g(int i10) {
        C0101a c0101a = this.f10373h;
        if (c0101a.f10385e != i10) {
            c0101a.f10385e = i10;
            this.f10376k = ((int) Math.pow(10.0d, ((double) i10) - 1.0d)) - 1;
            this.f10369c.d = true;
            h();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f10373h.f10384c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    public final void h() {
        float f10;
        Context context = this.f10367a.get();
        WeakReference<View> weakReference = this.f10380o;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference<ViewGroup> weakReference2 = this.f10381p;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        C0101a c0101a = this.f10373h;
        int i10 = c0101a.f10389i;
        this.f10375j = (i10 == 8388691 || i10 == 8388693) ? rect3.bottom - c0101a.f10391k : rect3.top + c0101a.f10391k;
        int iD = d();
        float f11 = this.f10371f;
        if (iD <= 9) {
            if (!e()) {
                f11 = this.f10370e;
            }
            this.f10377l = f11;
            this.f10379n = f11;
            this.f10378m = f11;
        } else {
            this.f10377l = f11;
            this.f10379n = f11;
            this.f10378m = (this.f10369c.a(b()) / 2.0f) + this.f10372g;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(e() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        int i11 = c0101a.f10389i;
        if (i11 == 8388659 || i11 == 8388691) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.d.d(view) == 0) {
                f10 = (rect3.left - this.f10378m) + dimensionPixelSize + c0101a.f10390j;
            } else {
                f10 = ((rect3.right + this.f10378m) - dimensionPixelSize) - c0101a.f10390j;
            }
        } else {
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            if (n.d.d(view) == 0) {
                f10 = ((rect3.right + this.f10378m) - dimensionPixelSize) - c0101a.f10390j;
            } else {
                f10 = (rect3.left - this.f10378m) + dimensionPixelSize + c0101a.f10390j;
            }
        }
        this.f10374i = f10;
        float f12 = this.f10375j;
        float f13 = this.f10378m;
        float f14 = this.f10379n;
        rect2.set((int) (f10 - f13), (int) (f12 - f14), (int) (f10 + f13), (int) (f12 + f14));
        float f15 = this.f10377l;
        vc.g gVar = this.f10368b;
        gVar.setShapeAppearanceModel(gVar.f17187a.f17208a.f(f15));
        if (rect.equals(rect2)) {
            return;
        }
        gVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, qc.g.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f10373h.f10384c = i10;
        this.f10369c.f15572a.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
