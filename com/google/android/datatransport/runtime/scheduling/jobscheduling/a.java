package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s8.a f5783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Priority, SchedulerConfig.a> f5784b;

    public a(s8.a aVar, Map<Priority, SchedulerConfig.a> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f5783a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f5784b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public final s8.a a() {
        return this.f5783a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public final Map<Priority, SchedulerConfig.a> c() {
        return this.f5784b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f5783a.equals(schedulerConfig.a()) && this.f5784b.equals(schedulerConfig.c());
    }

    public final int hashCode() {
        return ((this.f5783a.hashCode() ^ 1000003) * 1000003) ^ this.f5784b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f5783a + ", values=" + this.f5784b + "}";
    }
}
