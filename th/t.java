package th;

import android.view.View;
import lib.zj.pdfeditor.ReaderViewBackUp;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f16374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReaderViewBackUp f16375b;

    public t(ReaderViewBackUp readerViewBackUp, View view) {
        this.f16375b = readerViewBackUp;
        this.f16374a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16375b.getClass();
    }
}
