package ha;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class j implements y9.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<d> f12226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f12227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f12228c;

    public j(ArrayList arrayList) {
        this.f12226a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f12227b = new long[arrayList.size() * 2];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            d dVar = (d) arrayList.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f12227b;
            jArr[i11] = dVar.f12198b;
            jArr[i11 + 1] = dVar.f12199c;
        }
        long[] jArr2 = this.f12227b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f12228c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // y9.f
    public final int a(long j10) {
        long[] jArr = this.f12228c;
        int iB = z.b(jArr, j10, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y9.f
    public final long b(int i10) {
        ka.a.c(i10 >= 0);
        long[] jArr = this.f12228c;
        ka.a.c(i10 < jArr.length);
        return jArr[i10];
    }

    @Override // y9.f
    public final List<y9.a> c(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (true) {
            List<d> list = this.f12226a;
            if (i10 >= list.size()) {
                break;
            }
            int i11 = i10 * 2;
            long[] jArr = this.f12227b;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = list.get(i10);
                y9.a aVar = dVar.f12197a;
                if (aVar.f19052e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
            i10++;
        }
        Collections.sort(arrayList2, new i(0));
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            y9.a aVar2 = ((d) arrayList2.get(i12)).f12197a;
            aVar2.getClass();
            arrayList.add(new y9.a(aVar2.f19049a, aVar2.f19050b, aVar2.f19051c, aVar2.d, (-1) - i12, 1, aVar2.f19054g, aVar2.f19055h, aVar2.f19056i, aVar2.f19061n, aVar2.f19062o, aVar2.f19057j, aVar2.f19058k, aVar2.f19059l, aVar2.f19060m, aVar2.f19063p, aVar2.f19064q));
        }
        return arrayList;
    }

    @Override // y9.f
    public final int d() {
        return this.f12228c.length;
    }
}
