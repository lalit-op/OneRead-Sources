package b2;

import androidx.appcompat.widget.wps.pg.control.Presentation;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Presentation f4708a;

    public e(Presentation presentation) {
        this.f4708a = presentation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4708a.setViewVisible(true);
    }
}
