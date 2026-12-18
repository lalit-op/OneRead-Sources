package s2;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15983a = new HashMap(5);

    public final r2.e a(int i10) {
        if (i10 < 0) {
            return null;
        }
        HashMap map = this.f15983a;
        if (i10 < map.size()) {
            return (r2.e) map.get(Integer.valueOf(i10));
        }
        return null;
    }
}
