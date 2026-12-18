package n;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* JADX INFO: loaded from: classes.dex */
public final class d extends TypefaceSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f14637a;

    public d(Typeface typeface) {
        super("");
        this.f14637a = typeface;
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTypeface(this.f14637a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTypeface(this.f14637a);
    }
}
