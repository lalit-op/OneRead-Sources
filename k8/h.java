package k8;

import ab.s;
import android.content.Context;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements l8.b, bb.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13360c;

    public /* synthetic */ h() {
        this.f13358a = new ArrayList();
        this.f13359b = new ArrayList();
        this.f13360c = new ArrayList();
    }

    public /* synthetic */ h(CustomEventAdapter customEventAdapter, CustomEventAdapter customEventAdapter2, s sVar) {
        this.f13360c = customEventAdapter;
        this.f13358a = customEventAdapter2;
        this.f13359b = sVar;
    }

    public /* synthetic */ h(l8.c cVar) {
        s8.b bVar = s8.b.a.f16043a;
        s8.c cVar2 = s8.c.a.f16044a;
        this.f13358a = cVar;
        this.f13359b = bVar;
        this.f13360c = cVar2;
    }

    public final void a(String str, double d, double d10) {
        List list;
        Object obj;
        Object obj2;
        int i10 = 0;
        while (true) {
            list = (List) this.f13358a;
            int size = list.size();
            obj = this.f13359b;
            obj2 = this.f13360c;
            if (i10 >= size) {
                break;
            }
            double dDoubleValue = ((Double) ((List) obj2).get(i10)).doubleValue();
            double dDoubleValue2 = ((Double) ((List) obj).get(i10)).doubleValue();
            if (d < dDoubleValue || (dDoubleValue == d && d10 < dDoubleValue2)) {
                break;
            } else {
                i10++;
            }
        }
        list.add(i10, str);
        ((List) obj2).add(i10, Double.valueOf(d));
        ((List) obj).add(i10, Double.valueOf(d10));
    }

    @Override // dh.a
    public final Object get() {
        return new g((Context) ((dh.a) this.f13358a).get(), (s8.a) ((dh.a) this.f13359b).get(), (s8.a) ((dh.a) this.f13360c).get());
    }
}
