package fi;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Comparator<ei.f> {
    @Override // java.util.Comparator
    public final int compare(ei.f fVar, ei.f fVar2) {
        ei.f fVar3 = fVar;
        ei.f fVar4 = fVar2;
        if (fVar3.f10788l.equals(fVar4.f10788l)) {
            return 0;
        }
        return fVar3.x < fVar4.x ? -1 : 1;
    }
}
