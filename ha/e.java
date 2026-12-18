package ha;

import com.google.common.collect.Ordering;
import ja.v;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12200a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12200a) {
            case 0:
                return Integer.compare(((f.a) obj).f12205a.f12208b, ((f.a) obj2).f12205a.f12208b);
            case 1:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                Ordering<Integer> ordering = ia.d.d;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 2:
                return ia.d.h.d((ia.d.h) obj, (ia.d.h) obj2);
            default:
                return ((v.a) obj).f13125a - ((v.a) obj2).f13125a;
        }
    }
}
