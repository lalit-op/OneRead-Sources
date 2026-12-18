package h2;

import android.graphics.Paint;
import android.graphics.Typeface;
import java.text.BreakIterator;
import n2.e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f11744b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BreakIterator f11745a = BreakIterator.getLineInstance();

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static Paint a(n2.a aVar, e eVar, s2.b bVar) {
        int iG;
        Paint paintA = b1.c.f4683c.a();
        paintA.setAntiAlias(true);
        a aVarH = eVar.h(aVar.c().f15694b);
        boolean z10 = aVarH.d;
        boolean z11 = aVarH.f11738c;
        if (!z10 || !z11) {
            if (!z10) {
                if (z11) {
                    paintA.setTextSkewX(-0.2f);
                }
            }
            if (aVarH.f11742h) {
                paintA.setStrikeThruText(true);
            }
            if (aVarH.f11741g != 0) {
                paintA.setUnderlineText(true);
            }
            paintA.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
            paintA.setTextSize((float) ((aVarH.f11737b * ((double) x1.a.f18670f)) + 0.5d));
            iG = eVar.g(aVarH.f11739e, false);
            if ((16777215 & iG) == 0 && bVar != null) {
                iG = bVar.f15974b;
            }
            paintA.setColor(iG);
            return paintA;
        }
        paintA.setTextSkewX(-0.2f);
        paintA.setFakeBoldText(true);
        if (aVarH.f11742h) {
            paintA.setStrikeThruText(true);
        }
        if (aVarH.f11741g != 0) {
            paintA.setUnderlineText(true);
        }
        paintA.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        paintA.setTextSize((float) ((aVarH.f11737b * ((double) x1.a.f18670f)) + 0.5d));
        iG = eVar.g(aVarH.f11739e, false);
        if ((16777215 & iG) == 0) {
            iG = bVar.f15974b;
        }
        paintA.setColor(iG);
        return paintA;
    }
}
