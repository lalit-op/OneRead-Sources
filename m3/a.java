package m3;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class a extends j2.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f14285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Paint f14286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j2.b f14287r = new j2.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s1.b f14288s;

    public a() {
        Paint paint = new Paint();
        this.f14286q = paint;
        paint.setFlags(1);
        b1.c.b(this.f14286q);
    }

    @Override // j2.a, j2.e
    public final synchronized void dispose() {
        this.f14285p = null;
        this.f14286q = null;
        this.f14287r = null;
        s1.b bVar = this.f14288s;
        if (bVar != null) {
            bVar.f15958g--;
        }
    }

    @Override // j2.e
    public final short getType() {
        return (short) 13;
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        String str = this.f14285p;
        if (str != null) {
            float textSize = this.f14286q.getTextSize();
            this.f14286q.setTextSize((this.f14287r.f12682k > 0 ? textSize / 2.0f : textSize) * f10);
            canvas.drawText(str, 0, str.length(), i12, i13 - this.f14286q.ascent(), this.f14286q);
            this.f14286q.setTextSize(textSize);
        }
    }
}
