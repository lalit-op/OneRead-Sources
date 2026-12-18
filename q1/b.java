package q1;

import j2.h;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractMap f15381b;

    public b(int i10) {
        this.f15380a = i10;
        if (i10 != 1) {
            this.f15381b = new HashMap();
        } else {
            this.f15381b = new TreeMap();
        }
    }

    public final void a() {
        switch (this.f15380a) {
            case 0:
                AbstractMap abstractMap = this.f15381b;
                if (abstractMap != null) {
                    abstractMap.clear();
                    this.f15381b = null;
                }
                break;
            default:
                for (Object obj : this.f15381b.values()) {
                    if (obj instanceof t1.a) {
                        ((t1.a) obj).f16146b = null;
                    } else if (obj instanceof h) {
                        ((h) obj).dispose();
                    }
                }
                break;
        }
    }

    public final void b(short s10, Object obj) {
        this.f15381b.put(Short.valueOf(s10), obj);
    }
}
