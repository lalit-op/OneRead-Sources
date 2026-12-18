package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    @AutoValue
    public static abstract class a {

        /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$a$a, reason: collision with other inner class name */
        @AutoValue.Builder
        public static abstract class AbstractC0054a {
        }

        public abstract long a();

        public abstract Set<Flag> b();

        public abstract long c();
    }

    public abstract s8.a a();

    public final long b(Priority priority, long j10, int i10) {
        long jA = j10 - a().a();
        a aVar = c().get(priority);
        long jA2 = aVar.a();
        int i11 = i10 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i11) * jA2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((jA2 > 1 ? jA2 : 2L) * ((long) i11)))), jA), aVar.c());
    }

    public abstract Map<Priority, a> c();
}
