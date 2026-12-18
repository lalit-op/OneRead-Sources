package sc;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f16047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0196a f16048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16049c;

    /* JADX INFO: renamed from: sc.a$a, reason: collision with other inner class name */
    public interface InterfaceC0196a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0196a interfaceC0196a, Typeface typeface) {
        this.f16047a = typeface;
        this.f16048b = interfaceC0196a;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final void B(int i10) {
        if (this.f16049c) {
            return;
        }
        this.f16048b.a(this.f16047a);
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final void C(Typeface typeface, boolean z10) {
        if (this.f16049c) {
            return;
        }
        this.f16048b.a(typeface);
    }
}
