package e;

import com.google.common.collect.Ordering;
import com.my.target.a7;
import com.my.target.x8;
import e0.d;
import ja.v;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10442a;

    public /* synthetic */ a(int i10) {
        this.f10442a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f10442a) {
            case 0:
                long j10 = ((d) obj).f10473c;
                long j11 = ((d) obj2).f10473c;
                if (j10 == j11) {
                    return 0;
                }
                return j10 > j11 ? -1 : 1;
            case 1:
            default:
                return x8.a((a7) obj, (a7) obj2);
            case 2:
                Ordering<Integer> ordering = ia.d.d;
                return 0;
            case 3:
                return ia.d.h.d((ia.d.h) obj, (ia.d.h) obj2);
            case 4:
                return Float.compare(((v.a) obj).f13127c, ((v.a) obj2).f13127c);
        }
    }
}
