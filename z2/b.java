package z2;

import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ APageListItem f19669a;

    public b(APageListItem aPageListItem) {
        this.f19669a = aPageListItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19669a.f();
    }
}
