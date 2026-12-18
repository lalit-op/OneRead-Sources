package ka;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13383a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13384b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<E> f13385c = Collections.emptySet();
    public List<E> d = Collections.emptyList();

    public final void a(E e4) {
        synchronized (this.f13383a) {
            Integer num = (Integer) this.f13384b.get(e4);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(e4);
            this.d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f13384b.remove(e4);
                HashSet hashSet = new HashSet(this.f13385c);
                hashSet.remove(e4);
                this.f13385c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f13384b.put(e4, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public final int count(E e4) {
        int iIntValue;
        synchronized (this.f13383a) {
            iIntValue = this.f13384b.containsKey(e4) ? ((Integer) this.f13384b.get(e4)).intValue() : 0;
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f13383a) {
            it = this.d.iterator();
        }
        return it;
    }
}
