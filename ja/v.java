package ja;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ha.e f13117h = new ha.e(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a f13118i = new e.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13119a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13124g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a[] f13121c = new a[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<a> f13120b = new ArrayList<>();
    public int d = -1;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f13127c;
    }

    public v(int i10) {
        this.f13119a = i10;
    }

    public final void a(float f10, int i10) {
        a aVar;
        int i11 = this.d;
        ArrayList<a> arrayList = this.f13120b;
        if (i11 != 1) {
            Collections.sort(arrayList, f13117h);
            this.d = 1;
        }
        int i12 = this.f13124g;
        a[] aVarArr = this.f13121c;
        if (i12 > 0) {
            int i13 = i12 - 1;
            this.f13124g = i13;
            aVar = aVarArr[i13];
        } else {
            aVar = new a();
        }
        int i14 = this.f13122e;
        this.f13122e = i14 + 1;
        aVar.f13125a = i14;
        aVar.f13126b = i10;
        aVar.f13127c = f10;
        arrayList.add(aVar);
        this.f13123f += i10;
        while (true) {
            int i15 = this.f13123f;
            int i16 = this.f13119a;
            if (i15 <= i16) {
                return;
            }
            int i17 = i15 - i16;
            a aVar2 = arrayList.get(0);
            int i18 = aVar2.f13126b;
            if (i18 <= i17) {
                this.f13123f -= i18;
                arrayList.remove(0);
                int i19 = this.f13124g;
                if (i19 < 5) {
                    this.f13124g = i19 + 1;
                    aVarArr[i19] = aVar2;
                }
            } else {
                aVar2.f13126b = i18 - i17;
                this.f13123f -= i17;
            }
        }
    }

    public final float b() {
        int i10 = this.d;
        ArrayList<a> arrayList = this.f13120b;
        if (i10 != 0) {
            Collections.sort(arrayList, f13118i);
            this.d = 0;
        }
        float f10 = 0.5f * this.f13123f;
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            a aVar = arrayList.get(i12);
            i11 += aVar.f13126b;
            if (i11 >= f10) {
                return aVar.f13127c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return arrayList.get(arrayList.size() - 1).f13127c;
    }
}
