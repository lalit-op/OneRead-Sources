package com.google.common.collect;

import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ordering<T> implements Comparator<T> {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static class IncomparableValueException extends ClassCastException {
        private static final long serialVersionUID = 0;
        final Object value;

        public IncomparableValueException(Object obj) {
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Cannot compare value: ");
            sb2.append(strValueOf);
            super(sb2.toString());
            this.value = obj;
        }
    }

    public static class a extends Ordering<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f8326a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractMap f8327b;

        public a() {
            MapMaker mapMaker = new MapMaker();
            mapMaker.d(MapMakerInternalMap.Strength.WEAK);
            this.f8327b = (AbstractMap) mapMaker.c();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, java.util.Map, java.util.concurrent.ConcurrentMap] */
        public final Integer a(Object obj) {
            ?? r0 = this.f8327b;
            Integer num = (Integer) r0.get(obj);
            if (num != null) {
                return num;
            }
            Integer numValueOf = Integer.valueOf(this.f8326a.getAndIncrement());
            Integer num2 = (Integer) r0.putIfAbsent(obj, numValueOf);
            return num2 != null ? num2 : numValueOf;
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public final int compare(@CheckForNull Object obj, @CheckForNull Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            int iIdentityHashCode = System.identityHashCode(obj);
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode != iIdentityHashCode2) {
                return iIdentityHashCode < iIdentityHashCode2 ? -1 : 1;
            }
            int iCompareTo = a(obj).compareTo(a(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        public final String toString() {
            return "Ordering.arbitrary()";
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8328a = new a();
    }

    public static Ordering<Object> allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static Ordering<Object> arbitrary() {
        return b.f8328a;
    }

    public static <T> Ordering<T> compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    public static <T> Ordering<T> explicit(T t, T... tArr) {
        return explicit(new Lists.OnePlusArrayList(t, tArr));
    }

    public static <T> Ordering<T> explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    @Deprecated
    public static <T> Ordering<T> from(Ordering<T> ordering) {
        ordering.getClass();
        return ordering;
    }

    public static <T> Ordering<T> from(Comparator<T> comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    public static <C extends Comparable> Ordering<C> natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static Ordering<Object> usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<? extends T> list, T t) {
        return Collections.binarySearch(list, t, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t, T t10);

    public <U extends T> Ordering<U> compound(Comparator<? super U> comparator) {
        comparator.getClass();
        return new CompoundOrdering(this, comparator);
    }

    public <E extends T> List<E> greatestOf(Iterable<E> iterable, int i10) {
        return reverse().leastOf(iterable, i10);
    }

    public <E extends T> List<E> greatestOf(Iterator<E> it, int i10) {
        return reverse().leastOf(it, i10);
    }

    public <E extends T> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E extends T> List<E> leastOf(Iterable<E> iterable, int i10) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i10) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i10) {
                    array = Arrays.copyOf(array, i10);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i10);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[LOOP:1: B:50:0x00dc->B:105:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.Object] */
    public <E extends T> List<E> leastOf(Iterator<E> it, int i10) {
        int iNumberOfLeadingZeros;
        int i11;
        int i12;
        int i13;
        int i14;
        defpackage.a aVar;
        int i15;
        int i16;
        it.getClass();
        rb.a.j(i10, "k");
        if (i10 == 0 || !it.hasNext()) {
            return Collections.emptyList();
        }
        if (i10 >= 1073741823) {
            ArrayList arrayList = new ArrayList();
            Iterators.a(arrayList, it);
            Collections.sort(arrayList, this);
            if (arrayList.size() > i10) {
                arrayList.subList(i10, arrayList.size()).clear();
            }
            arrayList.trimToSize();
            return Collections.unmodifiableList(arrayList);
        }
        g0 g0Var = new g0(i10, this);
        while (true) {
            boolean zHasNext = it.hasNext();
            int iMax = 0;
            Comparator<? super T> comparator = g0Var.f8361b;
            T[] tArr = g0Var.f8362c;
            int i17 = g0Var.f8360a;
            if (!zHasNext) {
                Arrays.sort(tArr, 0, g0Var.d, comparator);
                if (g0Var.d > i17) {
                    Arrays.fill(tArr, i17, tArr.length, (Object) null);
                    g0Var.d = i17;
                    g0Var.f8363e = (T) tArr[i17 - 1];
                }
                return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(tArr, g0Var.d)));
            }
            E next = it.next();
            if (i17 != 0) {
                int i18 = g0Var.d;
                if (i18 == 0) {
                    tArr[0] = next;
                    g0Var.f8363e = next;
                    g0Var.d = 1;
                } else if (i18 < i17) {
                    g0Var.d = i18 + 1;
                    tArr[i18] = next;
                    if (comparator.compare(next, g0Var.f8363e) > 0) {
                        g0Var.f8363e = next;
                    }
                } else if (comparator.compare(next, g0Var.f8363e) < 0) {
                    int i19 = g0Var.d;
                    int i20 = i19 + 1;
                    g0Var.d = i20;
                    tArr[i19] = next;
                    int i21 = i17 * 2;
                    if (i20 == i21) {
                        int i22 = i21 - 1;
                        int i23 = i22 + 0;
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        if (i23 <= 0) {
                            StringBuilder sb2 = new StringBuilder(27);
                            sb2.append("x (");
                            sb2.append(i23);
                            sb2.append(") must be > 0");
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        switch (dd.a.f10392a[roundingMode.ordinal()]) {
                            case 1:
                                if (!((i23 > 0) & (((i23 + (-1)) & i23) == 0))) {
                                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                                }
                            case 2:
                            case 3:
                                iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i23);
                                i11 = iNumberOfLeadingZeros * 3;
                                i12 = 0;
                                i13 = 0;
                                while (iMax < i22) {
                                    int i24 = ((iMax + i22) + 1) >>> 1;
                                    aVar = (Object) tArr[i24];
                                    tArr[i24] = tArr[i22];
                                    i15 = iMax;
                                    i16 = i15;
                                    while (i15 < i22) {
                                        if (comparator.compare((Object) tArr[i15], aVar) < 0) {
                                            Object[] objArr = tArr[i16];
                                            tArr[i16] = tArr[i15];
                                            tArr[i15] = objArr;
                                            i16++;
                                        }
                                        i15++;
                                    }
                                    tArr[i22] = tArr[i16];
                                    tArr[i16] = aVar;
                                    if (i16 <= i17) {
                                        if (i16 < i17) {
                                            iMax = Math.max(i16, iMax + 1);
                                            i13 = i16;
                                        }
                                        g0Var.d = i17;
                                        g0Var.f8363e = (T) tArr[i13];
                                        for (i14 = i13 + 1; i14 < i17; i14++) {
                                            if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                                g0Var.f8363e = (T) tArr[i14];
                                            }
                                        }
                                    } else {
                                        i22 = i16 - 1;
                                    }
                                    i12++;
                                    if (i12 >= i11) {
                                        Arrays.sort(tArr, iMax, i22 + 1, comparator);
                                        g0Var.d = i17;
                                        g0Var.f8363e = (T) tArr[i13];
                                        while (i14 < i17) {
                                            if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                                g0Var.f8363e = (T) tArr[i14];
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                                g0Var.d = i17;
                                g0Var.f8363e = (T) tArr[i13];
                                while (i14 < i17) {
                                    if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                        g0Var.f8363e = (T) tArr[i14];
                                    }
                                }
                                break;
                            case 4:
                            case 5:
                                iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(i23 - 1);
                                i11 = iNumberOfLeadingZeros * 3;
                                i12 = 0;
                                i13 = 0;
                                while (iMax < i22) {
                                    int i25 = ((iMax + i22) + 1) >>> 1;
                                    aVar = (Object) tArr[i25];
                                    tArr[i25] = tArr[i22];
                                    i15 = iMax;
                                    i16 = i15;
                                    while (i15 < i22) {
                                        if (comparator.compare((Object) tArr[i15], aVar) < 0) {
                                            Object[] objArr2 = tArr[i16];
                                            tArr[i16] = tArr[i15];
                                            tArr[i15] = objArr2;
                                            i16++;
                                        }
                                        i15++;
                                    }
                                    tArr[i22] = tArr[i16];
                                    tArr[i16] = aVar;
                                    if (i16 <= i17) {
                                        if (i16 < i17) {
                                            iMax = Math.max(i16, iMax + 1);
                                            i13 = i16;
                                        }
                                        g0Var.d = i17;
                                        g0Var.f8363e = (T) tArr[i13];
                                        while (i14 < i17) {
                                            if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                                g0Var.f8363e = (T) tArr[i14];
                                            }
                                        }
                                    } else {
                                        i22 = i16 - 1;
                                    }
                                    i12++;
                                    if (i12 >= i11) {
                                        Arrays.sort(tArr, iMax, i22 + 1, comparator);
                                        g0Var.d = i17;
                                        g0Var.f8363e = (T) tArr[i13];
                                        while (i14 < i17) {
                                            if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                                g0Var.f8363e = (T) tArr[i14];
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                                g0Var.d = i17;
                                g0Var.f8363e = (T) tArr[i13];
                                while (i14 < i17) {
                                    if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                        g0Var.f8363e = (T) tArr[i14];
                                    }
                                }
                                break;
                            case 6:
                            case 7:
                            case 8:
                                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i23);
                                iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros2) - i23))) >>> 31);
                                i11 = iNumberOfLeadingZeros * 3;
                                i12 = 0;
                                i13 = 0;
                                while (iMax < i22) {
                                    int i26 = ((iMax + i22) + 1) >>> 1;
                                    aVar = (Object) tArr[i26];
                                    tArr[i26] = tArr[i22];
                                    i15 = iMax;
                                    i16 = i15;
                                    while (i15 < i22) {
                                        if (comparator.compare((Object) tArr[i15], aVar) < 0) {
                                            Object[] objArr3 = tArr[i16];
                                            tArr[i16] = tArr[i15];
                                            tArr[i15] = objArr3;
                                            i16++;
                                        }
                                        i15++;
                                    }
                                    tArr[i22] = tArr[i16];
                                    tArr[i16] = aVar;
                                    if (i16 <= i17) {
                                        if (i16 < i17) {
                                            iMax = Math.max(i16, iMax + 1);
                                            i13 = i16;
                                        }
                                        g0Var.d = i17;
                                        g0Var.f8363e = (T) tArr[i13];
                                        while (i14 < i17) {
                                            if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                                g0Var.f8363e = (T) tArr[i14];
                                            }
                                        }
                                    } else {
                                        i22 = i16 - 1;
                                    }
                                    i12++;
                                    if (i12 >= i11) {
                                        Arrays.sort(tArr, iMax, i22 + 1, comparator);
                                        g0Var.d = i17;
                                        g0Var.f8363e = (T) tArr[i13];
                                        while (i14 < i17) {
                                            if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                                g0Var.f8363e = (T) tArr[i14];
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                }
                                g0Var.d = i17;
                                g0Var.f8363e = (T) tArr[i13];
                                while (i14 < i17) {
                                    if (comparator.compare((Object) tArr[i14], g0Var.f8363e) > 0) {
                                        g0Var.f8363e = (T) tArr[i14];
                                    }
                                }
                                break;
                            default:
                                throw new AssertionError();
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public <S extends T> Ordering<Iterable<S>> lexicographical() {
        return new LexicographicalOrdering(this);
    }

    public <E extends T> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E max(E e4, E e10) {
        return compare(e4, e10) >= 0 ? e4 : e10;
    }

    public <E extends T> E max(E e4, E e10, E e11, E... eArr) {
        E e12 = (E) max(max(e4, e10), e11);
        for (E e13 : eArr) {
            e12 = (E) max(e12, e13);
        }
        return e12;
    }

    public <E extends T> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E extends T> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends T> E min(E e4, E e10) {
        return compare(e4, e10) <= 0 ? e4 : e10;
    }

    public <E extends T> E min(E e4, E e10, E e11, E... eArr) {
        E e12 = (E) min(min(e4, e10), e11);
        for (E e13 : eArr) {
            e12 = (E) min(e12, e13);
        }
        return e12;
    }

    public <E extends T> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <S extends T> Ordering<S> nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S extends T> Ordering<S> nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2 extends T> Ordering<Map.Entry<T2, ?>> onKeys() {
        return (Ordering<Map.Entry<T2, ?>>) onResultOf(Maps.EntryFunction.KEY);
    }

    public <F> Ordering<F> onResultOf(com.google.common.base.c<F, ? extends T> cVar) {
        return new ByFunctionOrdering(cVar, this);
    }

    public <S extends T> Ordering<S> reverse() {
        return new ReverseOrdering(this);
    }

    public <E extends T> List<E> sortedCopy(Iterable<E> iterable) {
        Collection collection;
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator<E> it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            Iterators.a(arrayList, it);
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        Arrays.sort(array, this);
        return Lists.a(Arrays.asList(array));
    }
}
