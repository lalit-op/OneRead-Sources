package j2;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Comparator<e> {
    @Override // java.util.Comparator
    public final int compare(e eVar, e eVar2) {
        return eVar.b() <= eVar2.r() ? -1 : 1;
    }
}
