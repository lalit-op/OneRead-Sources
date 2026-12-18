package w6;

import androidx.appcompat.widget.StarCheckView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ch.a f17525a;

    public b(ch.a aVar) {
        this.f17525a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ch.a aVar = this.f17525a;
        List<StarCheckView> list = aVar.f5132b;
        if (list == null || aVar.f5133c >= 0) {
            return;
        }
        aVar.d = false;
        aVar.a();
        aVar.d(0, list.size() - 1, true);
    }
}
