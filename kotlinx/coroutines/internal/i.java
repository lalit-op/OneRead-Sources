package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f13595a;

    static {
        String property;
        Object next;
        int i10 = n.f13598a;
        t0 t0VarB = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        Iterator itJ = androidx.appcompat.widget.wps.fc.codec.a.j();
        kotlin.jvm.internal.f.f(itJ, "<this>");
        rh.h hVar = new rh.h(itJ);
        List<? extends h> listV = rh.f.V(hVar instanceof rh.a ? hVar : new rh.a(hVar));
        Iterator it = listV.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iC = ((h) next).c();
                do {
                    Object next2 = it.next();
                    int iC2 = ((h) next2).c();
                    if (iC < iC2) {
                        next = next2;
                        iC = iC2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        h hVar2 = (h) next;
        if (hVar2 == null) {
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        }
        try {
            t0VarB = hVar2.b(listV);
        } catch (Throwable unused2) {
            hVar2.a();
        }
        if (t0VarB != null) {
            f13595a = t0VarB;
            return;
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        throw th;
    }
}
