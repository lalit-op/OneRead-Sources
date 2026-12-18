package da;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ka.z;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<List<y9.a>> f10351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Long> f10352b;

    public d(ArrayList arrayList, ArrayList arrayList2) {
        this.f10351a = arrayList;
        this.f10352b = arrayList2;
    }

    @Override // y9.f
    public final int a(long j10) {
        int i10;
        Long lValueOf = Long.valueOf(j10);
        int i11 = z.f13456a;
        List<Long> list = this.f10352b;
        int iBinarySearch = Collections.binarySearch(list, lValueOf);
        if (iBinarySearch < 0) {
            i10 = ~iBinarySearch;
        } else {
            int size = list.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (list.get(iBinarySearch).compareTo(lValueOf) == 0);
            i10 = iBinarySearch;
        }
        if (i10 < list.size()) {
            return i10;
        }
        return -1;
    }

    @Override // y9.f
    public final long b(int i10) {
        ka.a.c(i10 >= 0);
        List<Long> list = this.f10352b;
        ka.a.c(i10 < list.size());
        return list.get(i10).longValue();
    }

    @Override // y9.f
    public final List<y9.a> c(long j10) {
        int iD = z.d(this.f10352b, Long.valueOf(j10), false);
        return iD == -1 ? Collections.emptyList() : this.f10351a.get(iD);
    }

    @Override // y9.f
    public final int d() {
        return this.f10352b.size();
    }
}
