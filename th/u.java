package th;

import android.view.View;
import lib.zj.pdfeditor.ReaderViewBackUp;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f16376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReaderViewBackUp f16377b;

    public u(ReaderViewBackUp readerViewBackUp, View view) {
        this.f16377b = readerViewBackUp;
        this.f16376a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16377b.getClass();
    }
}
