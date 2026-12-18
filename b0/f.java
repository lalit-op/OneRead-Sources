package b0;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f4546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController f4548c;

    public f(AlertController alertController, View view, View view2) {
        this.f4548c = alertController;
        this.f4546a = view;
        this.f4547b = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.b(this.f4548c.f1612g, this.f4546a, this.f4547b);
    }
}
