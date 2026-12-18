package w2;

import a.m;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f17465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17466b = 50;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17467c;
    public Rect d;

    public d(g gVar) {
        this.f17465a = gVar;
    }

    public final void a(float f10) {
        Paint paintA = b1.c.f4683c.a();
        paintA.setTextSize(16.0f);
        int iRound = Math.round(paintA.measureText(String.valueOf(this.f17465a.f17482l.f16173a))) + 10;
        this.f17466b = iRound;
        this.f17466b = Math.round(Math.max(iRound, 50) * f10);
    }

    public final void b(Canvas canvas, int i10, float f10) {
        n2.d dVar;
        int i11;
        float f11;
        int i12;
        float f12;
        Typeface typefaceDefaultFromStyle;
        canvas.save();
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        float textSize = paintA.getTextSize();
        paintA.setTextSize(16.0f * f10);
        this.f17467c = 30.0f * f10;
        Rect clipBounds = canvas.getClipBounds();
        this.d = clipBounds;
        clipBounds.set(0, 0, this.f17466b, clipBounds.bottom);
        paintA.setColor(-855308);
        canvas.drawRect(this.d, paintA);
        Paint.FontMetrics fontMetrics = paintA.getFontMetrics();
        Rect clipBounds2 = canvas.getClipBounds();
        g gVar = this.f17465a;
        n2.d dVar2 = gVar.f17472a;
        t2.g gVar2 = gVar.f17482l;
        int i13 = gVar2.f16173a;
        int i14 = i13 > 0 ? i13 : 0;
        if (gVar2.f16176e) {
            dVar = dVar2;
        } else {
            float f13 = i10;
            Paint.FontMetrics fontMetrics2 = paintA.getFontMetrics();
            canvas.getClipBounds();
            g gVar3 = this.f17465a;
            t2.g gVar4 = gVar3.f17482l;
            float f14 = gVar4.d * f10;
            double d = f10;
            float f15 = (float) (gVar4.f16178g * d);
            if (m.e0(gVar4.f16173a, gVar3.f17472a)) {
                i12 = this.f17465a.f17472a.f14684k == 1 ? x1.b.f18677b : x1.b.f18676a;
            } else {
                i12 = -855308;
            }
            paintA.setColor(i12);
            Rect rect = this.d;
            float f16 = this.f17467c;
            rect.set(0, (int) f16, this.f17466b, (int) (f16 + f15));
            canvas.drawRect(this.d, paintA);
            paintA.setColor(-2236445);
            paintA.setStyle(Paint.Style.FILL_AND_STROKE);
            paintA.setStrokeWidth(1.0f);
            float f17 = this.f17467c;
            canvas.drawRect(0.0f, f17, f13, f17 + 1.0f, paintA);
            if (m.e0(gVar4.f16173a, this.f17465a.f17472a)) {
                paintA.setColor(this.f17465a.f17472a.f14684k == 1 ? x1.b.f18677b : x1.b.f18676a);
                f12 = 1.0f;
            } else {
                paintA.setColor(-2236445);
                paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                f12 = 1.0f;
                paintA.setStrokeWidth(1.0f);
            }
            float f18 = this.f17467c;
            canvas.drawRect(0.0f, f18, this.f17466b, f18 + f12, paintA);
            canvas.save();
            canvas.clipRect(this.d);
            n2.d dVar3 = this.f17465a.f17472a;
            if (dVar3.f14684k == 1 && m.e0(gVar4.f16173a, dVar3)) {
                paintA.setColor(-1);
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            } else {
                paintA.setColor(-16777216);
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            }
            paintA.setTypeface(typefaceDefaultFromStyle);
            String strValueOf = String.valueOf(gVar4.f16173a + 1);
            canvas.drawText(strValueOf, (this.f17466b - ((int) paintA.measureText(strValueOf))) / 2, ((this.f17467c + (((int) (((double) f14) - Math.ceil(fontMetrics2.descent - fontMetrics2.ascent))) / 2)) - fontMetrics2.ascent) - (f14 - f15), paintA);
            canvas.restore();
            i14++;
            this.f17467c = (float) ((gVar2.f16178g * d) + ((double) this.f17467c));
            dVar = dVar2;
        }
        int i15 = dVar.f14675a.f14706l ? 65536 : 1048576;
        while (true) {
            clipBounds2 = clipBounds2;
            if (this.f17467c > clipBounds2.bottom || i14 >= i15) {
                break;
            }
            n2.b bVarH = dVar.h(i14);
            if (bVarH == null || !bVarH.d()) {
                float f19 = (bVarH == null ? this.f17465a.f17472a.f14692s : bVarH.f14670f) * f10;
                if (m.e0(i14, this.f17465a.f17472a)) {
                    i11 = this.f17465a.f17472a.f14684k == 1 ? x1.b.f18677b : x1.b.f18676a;
                } else {
                    i11 = -855308;
                }
                paintA.setColor(i11);
                Rect rect2 = this.d;
                float f20 = this.f17467c;
                rect2.set(0, (int) f20, this.f17466b, (int) (f20 + f19));
                canvas.drawRect(this.d, paintA);
                paintA.setColor(-2236445);
                paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                paintA.setStrokeWidth(1.0f);
                float f21 = this.f17467c;
                canvas.drawRect(0.0f, f21, i10, f21 + 1.0f, paintA);
                if (m.e0(i14, this.f17465a.f17472a)) {
                    paintA.setColor(this.f17465a.f17472a.f14684k == 1 ? x1.b.f18677b : x1.b.f18676a);
                    f11 = 1.0f;
                } else {
                    paintA.setColor(-2236445);
                    paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                    f11 = 1.0f;
                    paintA.setStrokeWidth(1.0f);
                }
                float f22 = this.f17467c;
                canvas.drawRect(0.0f, f22, this.f17466b, f22 + f11, paintA);
                canvas.save();
                canvas.clipRect(this.d);
                n2.d dVar4 = this.f17465a.f17472a;
                if (dVar4.f14684k == 1 && m.e0(i14, dVar4)) {
                    paintA.setColor(-1);
                    paintA.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    paintA.setColor(-16777216);
                    paintA.setTypeface(Typeface.defaultFromStyle(0));
                }
                i14++;
                String strValueOf2 = String.valueOf(i14);
                canvas.drawText(strValueOf2, (this.f17466b - ((int) paintA.measureText(strValueOf2))) / 2, (this.f17467c + (((int) (((double) f19) - Math.ceil(fontMetrics.descent - fontMetrics.ascent))) / 2)) - fontMetrics.ascent, paintA);
                canvas.restore();
                this.f17467c += f19;
                i15 = i15;
                dVar = dVar;
            } else {
                paintA.setColor(-2236445);
                paintA.setStyle(Paint.Style.FILL_AND_STROKE);
                paintA.setStrokeWidth(1.0f);
                float f23 = this.f17467c;
                canvas.drawRect(0.0f, f23 - 1.0f, this.f17466b, f23 + 1.0f, paintA);
                i14++;
            }
        }
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(1.0f);
        float f24 = this.f17467c;
        canvas.drawRect(0.0f, f24, i10, f24 + 1.0f, paintA);
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(1.0f);
        float f25 = this.f17467c;
        canvas.drawRect(0.0f, f25, this.f17466b, f25 + 1.0f, paintA);
        if (this.f17467c < clipBounds2.bottom) {
            paintA.setColor(-855308);
            this.d.set(0, (int) (this.f17467c + 1.0f), clipBounds2.right, clipBounds2.bottom);
            canvas.drawRect(this.d, paintA);
        }
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(1.0f);
        int i16 = this.f17466b;
        canvas.drawRect(i16, 0.0f, i16 + 1, this.f17467c, paintA);
        paintA.setColor(color);
        paintA.setTextSize(textSize);
        canvas.restore();
    }

    public final int c(Canvas canvas, float f10) {
        canvas.save();
        Rect clipBounds = canvas.getClipBounds();
        b1.c.f4683c.a().setTextSize(16.0f * f10);
        this.f17467c = 30.0f * f10;
        Rect clipBounds2 = canvas.getClipBounds();
        g gVar = this.f17465a;
        n2.d dVar = gVar.f17472a;
        t2.g gVar2 = gVar.f17482l;
        int i10 = gVar2.f16173a;
        if (i10 <= 0) {
            i10 = 0;
        }
        if (!gVar2.f16176e) {
            i10++;
            this.f17467c = (float) ((gVar2.f16178g * ((double) f10)) + ((double) this.f17467c));
        }
        int i11 = dVar.f14675a.f14706l ? 65536 : 1048576;
        while (this.f17467c <= clipBounds2.bottom && i10 < i11) {
            n2.b bVarH = dVar.h(i10);
            if (bVarH == null || !bVarH.d()) {
                this.f17467c += (bVarH == null ? this.f17465a.f17472a.f14692s : bVarH.f14670f) * f10;
            }
            i10++;
        }
        canvas.restore();
        return Math.min((int) this.f17467c, clipBounds.bottom);
    }
}
