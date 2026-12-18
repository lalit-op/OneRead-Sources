package f4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f11026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f11027b;

    public e(int i10, int i11) {
        this.f11026a = new int[]{i10, i11};
        this.f11027b = new float[]{0.0f, 1.0f};
    }

    public e(int i10, int i11, int i12) {
        this.f11026a = new int[]{i10, i11, i12};
        this.f11027b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public e(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f11026a = new int[size];
        this.f11027b = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            this.f11026a[i10] = ((Integer) arrayList.get(i10)).intValue();
            this.f11027b[i10] = ((Float) arrayList2.get(i10)).floatValue();
        }
    }
}
