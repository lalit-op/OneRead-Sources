package fh;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class c extends fd.b {
    public static final int Y(Iterable iterable) {
        kotlin.jvm.internal.f.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
