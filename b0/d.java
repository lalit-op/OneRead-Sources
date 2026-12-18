package b0;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController f4543c;

    public d(AlertController alertController, View view, View view2) {
        this.f4543c = alertController;
        this.f4541a = view;
        this.f4542b = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.b(this.f4543c.f1627w, this.f4541a, this.f4542b);
    }
}
