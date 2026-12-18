package o4;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f14966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14967c;

    public a(int i10, b bVar, int i11) {
        this.f14965a = i10;
        this.f14966b = bVar;
        this.f14967c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f14965a);
        this.f14966b.f14968a.performAction(this.f14967c, bundle);
    }
}
