package q5;

import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p5.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f15413j = p5.h.e("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f15414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExistingWorkPolicy f15416c;
    public final List<? extends p5.m> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f15417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f15418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<f> f15419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f15421i;

    public f() {
        throw null;
    }

    public f(j jVar, List<? extends p5.m> list) {
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.KEEP;
        this.f15414a = jVar;
        this.f15415b = null;
        this.f15416c = existingWorkPolicy;
        this.d = list;
        this.f15419g = null;
        this.f15417e = new ArrayList(list.size());
        this.f15418f = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String string = list.get(i10).f15213a.toString();
            this.f15417e.add(string);
            this.f15418f.add(string);
        }
    }

    public static boolean a(f fVar, HashSet hashSet) {
        hashSet.addAll(fVar.f15417e);
        HashSet hashSetB = b(fVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetB.contains((String) it.next())) {
                return true;
            }
        }
        List<f> list = fVar.f15419g;
        if (list != null && !list.isEmpty()) {
            Iterator<f> it2 = list.iterator();
            while (it2.hasNext()) {
                if (a(it2.next(), hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(fVar.f15417e);
        return false;
    }

    public static HashSet b(f fVar) {
        HashSet hashSet = new HashSet();
        List<f> list = fVar.f15419g;
        if (list != null && !list.isEmpty()) {
            Iterator<f> it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().f15417e);
            }
        }
        return hashSet;
    }
}
