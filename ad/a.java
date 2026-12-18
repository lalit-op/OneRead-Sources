package ad;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import sc.d;
import vc.f;
import vc.g;
import vc.h;
import vc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends g implements qc.g.b {
    public final qc.g A;
    public final ViewOnLayoutChangeListenerC0005a B;
    public final Rect C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public CharSequence x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Context f263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint.FontMetrics f264z;

    /* JADX INFO: renamed from: ad.a$a, reason: collision with other inner class name */
    public class ViewOnLayoutChangeListenerC0005a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC0005a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            a aVar = a.this;
            aVar.getClass();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            aVar.I = iArr[0];
            view.getWindowVisibleDisplayFrame(aVar.C);
        }
    }

    public a(Context context, int i10) {
        super(context, null, 0, i10);
        this.f264z = new Paint.FontMetrics();
        qc.g gVar = new qc.g(this);
        this.A = gVar;
        this.B = new ViewOnLayoutChangeListenerC0005a();
        this.C = new Rect();
        this.f263y = context;
        TextPaint textPaint = gVar.f15572a;
        textPaint.density = context.getResources().getDisplayMetrics().density;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    @Override // qc.g.b
    public final void a() {
        invalidateSelf();
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(u(), (float) (-((Math.sqrt(2.0d) * ((double) this.H)) - ((double) this.H))));
        super.draw(canvas);
        if (this.x != null) {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            qc.g gVar = this.A;
            TextPaint textPaint = gVar.f15572a;
            Paint.FontMetrics fontMetrics = this.f264z;
            textPaint.getFontMetrics(fontMetrics);
            int i10 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            d dVar = gVar.f15576f;
            TextPaint textPaint2 = gVar.f15572a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                gVar.f15576f.c(this.f263y, textPaint2, gVar.f15573b);
            }
            CharSequence charSequence = this.x;
            canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i10, textPaint2);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.A.f15572a.getTextSize(), this.F);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f10 = this.D * 2;
        CharSequence charSequence = this.x;
        return (int) Math.max(f10 + (charSequence == null ? 0.0f : this.A.a(charSequence.toString())), this.E);
    }

    @Override // vc.g, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k kVar = this.f17187a.f17208a;
        kVar.getClass();
        k.a aVar = new k.a(kVar);
        aVar.f17251k = v();
        setShapeAppearanceModel(new k(aVar));
    }

    @Override // vc.g, android.graphics.drawable.Drawable, qc.g.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final float u() {
        int i10;
        Rect rect = this.C;
        if (((rect.right - getBounds().right) - this.I) - this.G < 0) {
            i10 = ((rect.right - getBounds().right) - this.I) - this.G;
        } else {
            if (((rect.left - getBounds().left) - this.I) + this.G <= 0) {
                return 0.0f;
            }
            i10 = ((rect.left - getBounds().left) - this.I) + this.G;
        }
        return i10;
    }

    public final h v() {
        float f10 = -u();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.H)))) / 2.0f;
        return new h(new f(this.H), Math.min(Math.max(f10, -fWidth), fWidth));
    }
}
