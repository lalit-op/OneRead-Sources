package lib.zj.pdfeditor;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReaderView.b f14232a;

    public i(ReaderView.b bVar) {
        this.f14232a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReaderView.b bVar = this.f14232a;
        ReaderView readerView = ReaderView.this;
        boolean z10 = ReaderView.O;
        readerView.H();
        ReaderView.this.F();
        ReaderView.this.requestLayout();
    }
}
