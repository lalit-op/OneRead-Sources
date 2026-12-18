package r1;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import wb.i3;
import wb.l4;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l8.b, ud.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15681a;

    public b(int i10) {
        if (i10 != 3) {
            this.f15681a = new ArrayList();
        } else {
            this.f15681a = new SparseArray();
        }
    }

    public /* synthetic */ b(l4 l4Var) {
        this.f15681a = l4Var;
    }

    public final boolean a() {
        if (!TextUtils.isEmpty(((l4) this.f15681a).f18125b)) {
            return false;
        }
        i3 i3Var = ((l4) this.f15681a).f18131i;
        l4.g(i3Var);
        return Log.isLoggable(i3Var.p(), 3);
    }

    @Override // ud.a
    public final void e(Bundle bundle) {
        ((jd.a) this.f15681a).c(bundle, "clx", "_ae");
    }

    @Override // dh.a
    public final Object get() {
        s8.a aVar = (s8.a) ((dh.a) this.f15681a).get();
        HashMap map = new HashMap();
        Priority priority = Priority.DEFAULT;
        com.google.android.datatransport.runtime.scheduling.jobscheduling.b.a aVar2 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.b.a();
        Set<SchedulerConfig.Flag> setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        aVar2.f5790c = setEmptySet;
        aVar2.f5788a = 30000L;
        aVar2.f5789b = 86400000L;
        map.put(priority, aVar2.a());
        Priority priority2 = Priority.HIGHEST;
        com.google.android.datatransport.runtime.scheduling.jobscheduling.b.a aVar3 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.b.a();
        Set<SchedulerConfig.Flag> setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        aVar3.f5790c = setEmptySet2;
        aVar3.f5788a = 1000L;
        aVar3.f5789b = 86400000L;
        map.put(priority2, aVar3.a());
        Priority priority3 = Priority.VERY_LOW;
        com.google.android.datatransport.runtime.scheduling.jobscheduling.b.a aVar4 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.b.a();
        Set<SchedulerConfig.Flag> setEmptySet3 = Collections.emptySet();
        if (setEmptySet3 == null) {
            throw new NullPointerException("Null flags");
        }
        aVar4.f5790c = setEmptySet3;
        aVar4.f5788a = 86400000L;
        aVar4.f5789b = 86400000L;
        Set<SchedulerConfig.Flag> setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig.Flag.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        aVar4.f5790c = setUnmodifiableSet;
        map.put(priority3, aVar4.a());
        if (aVar == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (map.keySet().size() < Priority.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(aVar, map);
    }

    public /* synthetic */ b(Object obj) {
        this.f15681a = obj;
    }
}
