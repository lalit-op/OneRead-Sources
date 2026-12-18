package j3;

import androidx.appcompat.widget.wps.wp.control.Word;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Word f12752a;

    public g(Word word) {
        this.f12752a = word;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Word word = this.f12752a;
        if (word.f2895e == 1) {
            word.scrollTo(0, word.getScrollY());
        }
        word.f2907q.H();
        word.postInvalidate();
    }
}
