package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b extends SchedulerConfig.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<SchedulerConfig.Flag> f5787c;

    public static final class a extends SchedulerConfig.a.AbstractC0054a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f5788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f5789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<SchedulerConfig.Flag> f5790c;

        public final b a() {
            String strH = this.f5788a == null ? " delta" : "";
            if (this.f5789b == null) {
                strH = strH.concat(" maxAllowedDelay");
            }
            if (this.f5790c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " flags");
            }
            if (strH.isEmpty()) {
                return new b(this.f5788a.longValue(), this.f5789b.longValue(), this.f5790c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public b(long j10, long j11, Set set) {
        this.f5785a = j10;
        this.f5786b = j11;
        this.f5787c = set;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.a
    public final long a() {
        return this.f5785a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.a
    public final Set<SchedulerConfig.Flag> b() {
        return this.f5787c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.a
    public final long c() {
        return this.f5786b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.a)) {
            return false;
        }
        SchedulerConfig.a aVar = (SchedulerConfig.a) obj;
        return this.f5785a == aVar.a() && this.f5786b == aVar.c() && this.f5787c.equals(aVar.b());
    }

    public final int hashCode() {
        long j10 = this.f5785a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f5786b;
        return this.f5787c.hashCode() ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f5785a + ", maxAllowedDelay=" + this.f5786b + ", flags=" + this.f5787c + "}";
    }
}
