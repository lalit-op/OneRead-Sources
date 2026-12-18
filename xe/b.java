package xe;

import android.os.Trace;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import qd.c;
import qd.f;
import qd.g;
import qd.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements g {
    @Override // qd.g
    public final List<c<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final c<?> cVar : componentRegistrar.getComponents()) {
            final String str = cVar.f15592a;
            if (str != null) {
                cVar = new c<>(str, cVar.f15593b, cVar.f15594c, cVar.d, cVar.f15595e, new f() { // from class: xe.a
                    @Override // qd.f
                    public final Object g(s sVar) {
                        String str2 = str;
                        c cVar2 = cVar;
                        try {
                            Trace.beginSection(str2);
                            return cVar2.f15596f.g(sVar);
                        } finally {
                            Trace.endSection();
                        }
                    }
                }, cVar.f15597g);
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
