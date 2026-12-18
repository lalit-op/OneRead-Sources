package c7;

import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m4.d<List<Throwable>> f5034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends e<Data, ResourceType, Transcode>> f5035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5036c;

    public j(Class cls, Class cls2, Class cls3, List list, x7.a.c cVar) {
        this.f5034a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f5035b = list;
        this.f5036c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final l a(int i10, int i11, a7.e eVar, com.bumptech.glide.load.data.e eVar2, DecodeJob.c cVar) {
        m4.d<List<Throwable>> dVar = this.f5034a;
        List<Throwable> listB = dVar.b();
        a.m.q(listB);
        List<Throwable> list = listB;
        try {
            List<? extends e<Data, ResourceType, Transcode>> list2 = this.f5035b;
            int size = list2.size();
            l lVarA = null;
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    lVarA = list2.get(i12).a(i10, i11, eVar, eVar2, cVar);
                } catch (GlideException e4) {
                    list.add(e4);
                }
                if (lVarA != null) {
                    break;
                }
            }
            if (lVarA != null) {
                dVar.a(list);
                return lVarA;
            }
            throw new GlideException(this.f5036c, new ArrayList(list));
        } catch (Throwable th2) {
            dVar.a(list);
            throw th2;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f5035b.toArray()) + '}';
    }
}
