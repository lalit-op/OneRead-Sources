package lib.zj.pdfeditor;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class LinkInfo {
    public final RectF hitArea;
    private boolean linkHighlighting = false;
    public final RectF rect;

    public LinkInfo(float f10, float f11, float f12, float f13) {
        this.rect = new RectF(f10, f11, f12, f13);
        float f14 = f10 - 10.0f;
        float f15 = f11 - 10.0f;
        this.hitArea = new RectF(f14 < 0.0f ? 0.0f : f14, f15 < 0.0f ? 0.0f : f15, f12 + 10.0f, f13 + 10.0f);
    }

    public void acceptVisitor(th.e eVar) {
    }

    public boolean isLinkHighlighting() {
        return this.linkHighlighting;
    }

    public void setLinkHighlighting(boolean z10) {
        this.linkHighlighting = z10;
    }
}
