package th;

import lib.zj.pdfeditor.PageView;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PageView f16370a;

    public p(PageView pageView) {
        this.f16370a = pageView;
    }

    @Override // th.y
    public final void a() {
        PageView pageView = this.f16370a;
        if (pageView.P.length() > 0) {
            pageView.P.append('\n');
        }
        pageView.P.append((CharSequence) pageView.f14081a0);
    }

    @Override // th.y
    public final void b(z zVar) {
        PageView pageView = this.f16370a;
        if (pageView.f14081a0.length() > 0) {
            pageView.f14081a0.append(' ');
        }
        pageView.f14081a0.append(zVar.f16385a);
    }

    @Override // th.y
    public final void c() {
        this.f16370a.f14081a0 = new StringBuilder();
    }
}
