package sc;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPaint f16063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.widget.wps.system.b f16064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f16065c;

    public e(d dVar, TextPaint textPaint, androidx.appcompat.widget.wps.system.b bVar) {
        this.f16065c = dVar;
        this.f16063a = textPaint;
        this.f16064b = bVar;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final void B(int i10) {
        this.f16064b.B(i10);
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final void C(Typeface typeface, boolean z10) {
        this.f16065c.d(this.f16063a, typeface);
        this.f16064b.C(typeface, z10);
    }
}
