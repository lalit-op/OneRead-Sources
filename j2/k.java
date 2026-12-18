package j2;

import java.util.ArrayList;
import m3.l;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f12719a = new ArrayList();

    public final synchronized void a(l lVar) {
        if (lVar.f12668k < 1152921504606846976L) {
            this.f12719a.add(lVar);
        }
    }

    public final synchronized void b() {
        ArrayList arrayList = this.f12719a;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final synchronized void c() {
        ArrayList arrayList = this.f12719a;
        if (arrayList != null) {
            arrayList.clear();
            this.f12719a = null;
        }
    }

    public final synchronized e d(long j10) {
        int size = this.f12719a.size();
        if (size != 0 && j10 >= 0 && j10 < ((e) this.f12719a.get(size - 1)).b()) {
            int i10 = 0;
            while (true) {
                int i11 = (size + i10) / 2;
                e eVar = (e) this.f12719a.get(i11);
                long jR = eVar.r();
                long jB = eVar.b();
                if (j10 >= jR && j10 < jB) {
                    return eVar;
                }
                if (jR > j10) {
                    size = i11 - 1;
                } else if (jB <= j10) {
                    i10 = i11 + 1;
                }
            }
        }
        return null;
    }
}
