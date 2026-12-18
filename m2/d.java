package m2;

import android.os.Message;
import androidx.appcompat.widget.wps.system.q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f14273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f14274b;

    public d(e eVar, e eVar2) {
        this.f14274b = eVar;
        this.f14273a = eVar2;
    }

    @Override // androidx.appcompat.widget.wps.system.q
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 0) {
            if (i10 == 1 || i10 == 4) {
                this.f14273a = null;
                return;
            }
            return;
        }
        int iIntValue = ((Integer) message.obj).intValue();
        e eVar = this.f14274b;
        eVar.f14279p = iIntValue;
        if (((n2.d) eVar.f14698c.get(Integer.valueOf(iIntValue))).j() != 2) {
            new e.a(this.f14273a, eVar.f14698c, eVar.f14279p, eVar.f14280q).start();
        }
    }
}
