package ka;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static ImmutableList a(com.google.android.exoplayer2.h.a aVar, ArrayList arrayList) {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Bundle bundle = (Bundle) arrayList.get(i10);
            bundle.getClass();
            aVarBuilder.c(aVar.e(bundle));
        }
        return aVarBuilder.f();
    }

    public static List b(com.google.android.exoplayer2.h.a aVar, ArrayList arrayList, ImmutableList immutableList) {
        return arrayList == null ? immutableList : a(aVar, arrayList);
    }

    public static <T extends com.google.android.exoplayer2.h> T c(com.google.android.exoplayer2.h.a<T> aVar, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (T) aVar.e(bundle);
    }

    public static ArrayList d(AbstractCollection abstractCollection) {
        ArrayList arrayList = new ArrayList(abstractCollection.size());
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.google.android.exoplayer2.h) it.next()).toBundle());
        }
        return arrayList;
    }

    public static Bundle e(com.google.android.exoplayer2.h hVar) {
        if (hVar == null) {
            return null;
        }
        return hVar.toBundle();
    }
}
