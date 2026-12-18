package z9;

import com.google.android.exoplayer2.j0;
import com.google.common.collect.h;
import ha.i;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import yd.b0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19858a;

    public /* synthetic */ b(int i10) {
        this.f19858a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f19858a) {
            case 0:
                return Integer.compare(((c.a) obj2).f19871b, ((c.a) obj).f19871b);
            case 1:
                return ((j0) obj2).f6179h - ((j0) obj).f6179h;
            case 2:
                List list = (List) obj;
                List list2 = (List) obj2;
                return h.a.f(ia.d.h.c((ia.d.h) Collections.max(list, new i(1)), (ia.d.h) Collections.max(list2, new b(3)))).a(list.size(), list2.size()).b((ia.d.h) Collections.max(list, new ia.c(2)), (ia.d.h) Collections.max(list2, new ha.e(2)), new e.a(3)).e();
            case 3:
                return ia.d.h.c((ia.d.h) obj, (ia.d.h) obj2);
            case 4:
                return ((b0.c) obj).a().compareTo(((b0.c) obj2).a());
            default:
                Charset charset = be.c.d;
                String name = ((File) obj).getName();
                int i10 = be.c.f4777e;
                return name.substring(0, i10).compareTo(((File) obj2).getName().substring(0, i10));
        }
    }
}
