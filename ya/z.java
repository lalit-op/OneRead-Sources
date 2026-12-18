package ya;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f19242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double[] f19243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f19244c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19245e;

    public z(k8.h hVar) {
        Object obj = hVar.f13359b;
        int size = ((List) obj).size();
        this.f19242a = (String[]) ((List) hVar.f13358a).toArray(new String[size]);
        List list = (List) obj;
        int size2 = list.size();
        double[] dArr = new double[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            dArr[i10] = ((Double) list.get(i10)).doubleValue();
        }
        this.f19243b = dArr;
        List list2 = (List) hVar.f13360c;
        int size3 = list2.size();
        double[] dArr2 = new double[size3];
        for (int i11 = 0; i11 < size3; i11++) {
            dArr2[i11] = ((Double) list2.get(i11)).doubleValue();
        }
        this.f19244c = dArr2;
        this.d = new int[size];
        this.f19245e = 0;
    }
}
