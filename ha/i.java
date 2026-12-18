package ha;

import com.my.target.k1;
import com.my.target.w6;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12225a;

    public /* synthetic */ i(int i10) {
        this.f12225a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12225a) {
            case 0:
                return Long.compare(((d) obj).f12198b, ((d) obj2).f12198b);
            case 1:
                return ia.d.h.c((ia.d.h) obj, (ia.d.h) obj2);
            default:
                return k1.a(((w6) obj2).e(), ((w6) obj).e());
        }
    }
}
