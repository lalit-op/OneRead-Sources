package n7;

import a.m;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Drawable implements f.b, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14811c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f14816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f14817j;

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f14818a;

        public a(f fVar) {
            this.f14818a = fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c() {
        throw null;
    }

    public c(a aVar) {
        this.f14812e = true;
        this.f14814g = -1;
        m.q(aVar);
        this.f14809a = aVar;
    }

    @Override // n7.f.b
    public final void a() {
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        f fVar = this.f14809a.f14818a;
        f.a aVar = fVar.f14827i;
        if ((aVar != null ? aVar.f14836e : -1) == fVar.f14820a.c() - 1) {
            this.f14813f++;
        }
        int i10 = this.f14814g;
        if (i10 == -1 || this.f14813f < i10) {
            return;
        }
        stop();
    }

    public final void b() {
        m.p("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.d);
        a aVar = this.f14809a;
        if (aVar.f14818a.f14820a.c() != 1) {
            if (this.f14810b) {
                return;
            }
            this.f14810b = true;
            f fVar = aVar.f14818a;
            if (fVar.f14828j) {
                throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
            }
            ArrayList arrayList = fVar.f14822c;
            if (arrayList.contains(this)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean zIsEmpty = arrayList.isEmpty();
            arrayList.add(this);
            if (zIsEmpty && !fVar.f14824f) {
                fVar.f14824f = true;
                fVar.f14828j = false;
                fVar.a();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.d) {
            return;
        }
        if (this.f14815h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f14817j == null) {
                this.f14817j = new Rect();
            }
            Gravity.apply(ShapeTypes.WEDGE_ELLIPSE_CALLOUT, intrinsicWidth, intrinsicHeight, bounds, this.f14817j);
            this.f14815h = false;
        }
        f fVar = this.f14809a.f14818a;
        f.a aVar = fVar.f14827i;
        Bitmap bitmap = aVar != null ? aVar.f14838g : fVar.f14830l;
        if (this.f14817j == null) {
            this.f14817j = new Rect();
        }
        Rect rect = this.f14817j;
        if (this.f14816i == null) {
            this.f14816i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f14816i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f14809a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f14809a.f14818a.f14835q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f14809a.f14818a.f14834p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f14810b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f14815h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f14816i == null) {
            this.f14816i = new Paint(2);
        }
        this.f14816i.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f14816i == null) {
            this.f14816i = new Paint(2);
        }
        this.f14816i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        m.p("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.d);
        this.f14812e = z10;
        if (!z10) {
            this.f14810b = false;
            f fVar = this.f14809a.f14818a;
            ArrayList arrayList = fVar.f14822c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                fVar.f14824f = false;
            }
        } else if (this.f14811c) {
            b();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f14811c = true;
        this.f14813f = 0;
        if (this.f14812e) {
            b();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f14811c = false;
        this.f14810b = false;
        f fVar = this.f14809a.f14818a;
        ArrayList arrayList = fVar.f14822c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            fVar.f14824f = false;
        }
    }
}
