package w2;

import a.m;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f17462a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17464c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17463b = 30;
    public Rect d = new Rect();

    public c(g gVar) {
        this.f17462a = gVar;
    }

    public final void a(Canvas canvas, int i10, float f10) {
        t2.g gVar;
        int i11;
        int i12;
        int i13;
        float f11;
        t2.g gVar2;
        Typeface typefaceDefaultFromStyle;
        canvas.save();
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        float textSize = paintA.getTextSize();
        paintA.setTextSize(16.0f * f10);
        this.f17464c = this.f17462a.f17473b.f17466b;
        canvas.getClipBounds();
        Paint.FontMetrics fontMetrics = paintA.getFontMetrics();
        Rect clipBounds = canvas.getClipBounds();
        g gVar3 = this.f17462a;
        n2.d dVar = gVar3.f17472a;
        t2.g gVar4 = gVar3.f17482l;
        int i14 = gVar4.f16174b;
        int i15 = i14 > 0 ? i14 : 0;
        if (gVar4.f16177f) {
            gVar = gVar4;
        } else {
            Paint.FontMetrics fontMetrics2 = paintA.getFontMetrics();
            g gVar5 = this.f17462a;
            t2.g gVar6 = gVar5.f17482l;
            float f12 = gVar6.f16175c * f10;
            double d = f10;
            float f13 = (float) (gVar6.f16179h * d);
            if (m.d0(gVar6.f16174b, gVar5.f17472a)) {
                i13 = this.f17462a.f17472a.f14684k == 2 ? x1.b.f18677b : x1.b.f18676a;
            } else {
                i13 = -855308;
            }
            paintA.setColor(i13);
            Rect rect = this.d;
            float f14 = this.f17464c;
            rect.set((int) f14, 0, (int) (f14 + f13), this.f17463b);
            canvas.drawRect(this.d, paintA);
            if (m.d0(gVar6.f16174b, this.f17462a.f17472a)) {
                paintA.setColor(this.f17462a.f17472a.f14684k == 2 ? x1.b.f18677b : x1.b.f18676a);
                f11 = 1.0f;
            } else {
                paintA.setColor(-2236445);
                paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                f11 = 1.0f;
                paintA.setStrokeWidth(1.0f);
            }
            float f15 = this.f17464c;
            canvas.drawRect(f15, 0.0f, f15 + f11, this.f17463b, paintA);
            canvas.save();
            canvas.clipRect(this.d);
            n2.d dVar2 = this.f17462a.f17472a;
            if (dVar2.f14684k == 2) {
                gVar2 = gVar6;
                if (m.d0(gVar2.f16174b, dVar2)) {
                    paintA.setColor(-1);
                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                }
                paintA.setTypeface(typefaceDefaultFromStyle);
                String strS = m.S(gVar2.f16174b);
                canvas.drawText(strS, (this.f17464c + ((f12 - paintA.measureText(strS)) / 2.0f)) - (f12 - f13), (((int) (((double) this.f17463b) - Math.ceil(fontMetrics2.descent - fontMetrics2.ascent))) / 2) - fontMetrics2.ascent, paintA);
                canvas.restore();
                i15++;
                gVar = gVar4;
                this.f17464c = (float) ((gVar.f16179h * d) + ((double) this.f17464c));
            } else {
                gVar2 = gVar6;
            }
            paintA.setColor(-16777216);
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            paintA.setTypeface(typefaceDefaultFromStyle);
            String strS2 = m.S(gVar2.f16174b);
            canvas.drawText(strS2, (this.f17464c + ((f12 - paintA.measureText(strS2)) / 2.0f)) - (f12 - f13), (((int) (((double) this.f17463b) - Math.ceil(fontMetrics2.descent - fontMetrics2.ascent))) / 2) - fontMetrics2.ascent, paintA);
            canvas.restore();
            i15++;
            gVar = gVar4;
            this.f17464c = (float) ((gVar.f16179h * d) + ((double) this.f17464c));
        }
        int i16 = dVar.f14675a.f14706l ? 256 : 16384;
        while (this.f17464c <= clipBounds.right && i15 < i16) {
            if (dVar.l(i15)) {
                paintA.setColor(-2236445);
                paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                paintA.setStrokeWidth(1.0f);
                float f16 = this.f17464c;
                canvas.drawRect(f16 - 1.0f, 0.0f, f16 + 1.0f, this.f17463b, paintA);
            } else {
                float fE = dVar.e(i15) * f10;
                if (m.d0(i15, this.f17462a.f17472a)) {
                    i11 = this.f17462a.f17472a.f14684k == 2 ? x1.b.f18677b : x1.b.f18676a;
                } else {
                    i11 = -855308;
                }
                paintA.setColor(i11);
                Rect rect2 = this.d;
                float f17 = this.f17464c;
                rect2.set((int) f17, 0, (int) (f17 + fE), this.f17463b);
                canvas.drawRect(this.d, paintA);
                if (i15 != gVar.f16174b) {
                    paintA.setColor(-2236445);
                    paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                    paintA.setStrokeWidth(1.0f);
                    float f18 = this.f17464c;
                    i12 = 0;
                    canvas.drawRect(f18, 0.0f, f18 + 1.0f, i10, paintA);
                } else {
                    i12 = 0;
                }
                if (m.d0(i15, this.f17462a.f17472a)) {
                    paintA.setColor(this.f17462a.f17472a.f14684k == 2 ? x1.b.f18677b : x1.b.f18676a);
                } else {
                    paintA.setColor(-2236445);
                    paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                    paintA.setStrokeWidth(1.0f);
                }
                float f19 = this.f17464c;
                canvas.drawRect(f19, 0.0f, f19 + 1.0f, this.f17463b, paintA);
                canvas.save();
                canvas.clipRect(this.d);
                n2.d dVar3 = this.f17462a.f17472a;
                if (dVar3.f14684k == 2 && m.d0(i15, dVar3)) {
                    paintA.setColor(-1);
                    paintA.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    paintA.setColor(-16777216);
                    paintA.setTypeface(Typeface.defaultFromStyle(i12));
                }
                String strS3 = m.S(i15);
                canvas.drawText(strS3, this.f17464c + ((fE - ((int) paintA.measureText(strS3))) / 2.0f), (((int) (((double) this.f17463b) - Math.ceil(fontMetrics.descent - fontMetrics.ascent))) / 2) - fontMetrics.ascent, paintA);
                canvas.restore();
                this.f17464c += fE;
            }
            i15++;
        }
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(1.0f);
        float f20 = this.f17464c;
        canvas.drawRect(f20, 0.0f, f20 + 1.0f, i10, paintA);
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(1.0f);
        float f21 = this.f17464c;
        canvas.drawRect(f21, 0.0f, f21 + 1.0f, this.f17463b, paintA);
        if (this.f17464c < clipBounds.right) {
            paintA.setColor(-855308);
            this.d.set(((int) this.f17464c) + 1, 0, clipBounds.right, clipBounds.bottom);
            canvas.drawRect(this.d, paintA);
        }
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(1.0f);
        int i17 = this.f17463b;
        canvas.drawRect(0.0f, i17, this.f17464c, i17 + 1, paintA);
        paintA.setColor(color);
        paintA.setTextSize(textSize);
        canvas.restore();
    }

    public final int b(Canvas canvas, float f10) {
        canvas.save();
        Rect clipBounds = canvas.getClipBounds();
        b1.c.f4683c.a().setTextSize(16.0f * f10);
        this.f17464c = this.f17462a.f17473b.f17466b;
        Rect clipBounds2 = canvas.getClipBounds();
        g gVar = this.f17462a;
        n2.d dVar = gVar.f17472a;
        t2.g gVar2 = gVar.f17482l;
        int i10 = gVar2.f16174b;
        if (i10 <= 0) {
            i10 = 0;
        }
        if (!gVar2.f16177f) {
            i10++;
            this.f17464c = (float) ((gVar2.f16179h * ((double) f10)) + ((double) this.f17464c));
        }
        int i11 = dVar.f14675a.f14706l ? 256 : 16384;
        while (this.f17464c <= clipBounds2.right && i10 < i11) {
            if (!dVar.l(i10)) {
                this.f17464c += dVar.e(i10) * f10;
            }
            i10++;
        }
        canvas.restore();
        return Math.min((int) this.f17464c, clipBounds.right);
    }
}
