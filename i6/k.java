package i6;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12388b;

    public k(int i10) {
        this.f12387a = i10;
        if (i10 == 2) {
            this.f12388b = new HashSet();
        } else if (i10 != 3) {
            char[] cArr = w7.j.f17576a;
            this.f12388b = new ArrayDeque(20);
        }
    }

    public abstract d7.k a();

    public final d7.k b() {
        d7.k kVar = (d7.k) ((Queue) this.f12388b).poll();
        return kVar == null ? a() : kVar;
    }

    public final void c(d7.k kVar) {
        if (((Queue) this.f12388b).size() < 20) {
            ((Queue) this.f12388b).offer(kVar);
        }
    }

    @Override // i6.j
    public final List f() {
        return (List) this.f12388b;
    }

    @Override // i6.j
    public final boolean g() {
        if (((List) this.f12388b).isEmpty()) {
            return true;
        }
        return ((List) this.f12388b).size() == 1 && ((n6.a) ((List) this.f12388b).get(0)).c();
    }

    public String toString() {
        switch (this.f12387a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                if (!((List) this.f12388b).isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(((List) this.f12388b).toArray()));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Float f10) {
        this(Collections.singletonList(new n6.a(f10)), 0);
        this.f12387a = 0;
    }

    public /* synthetic */ k(Object obj, int i10) {
        this.f12387a = i10;
        this.f12388b = obj;
    }
}
