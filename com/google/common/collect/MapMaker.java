package com.google.common.collect;

import com.google.common.base.Equivalence;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class MapMaker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8281b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8282c = -1;

    @CheckForNull
    public MapMakerInternalMap.Strength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @CheckForNull
    public MapMakerInternalMap.Strength f8283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @CheckForNull
    public Equivalence<Object> f8284f;

    public enum Dummy {
        VALUE
    }

    public final MapMakerInternalMap.Strength a() {
        return (MapMakerInternalMap.Strength) com.google.common.base.d.a(this.d, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength b() {
        return (MapMakerInternalMap.Strength) com.google.common.base.d.a(this.f8283e, MapMakerInternalMap.Strength.STRONG);
    }

    public final <K, V> ConcurrentMap<K, V> c() {
        if (this.f8280a) {
            return MapMakerInternalMap.create(this);
        }
        int i10 = this.f8281b;
        if (i10 == -1) {
            i10 = 16;
        }
        int i11 = this.f8282c;
        if (i11 == -1) {
            i11 = 4;
        }
        return new ConcurrentHashMap(i10, 0.75f, i11);
    }

    public final void d(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.d;
        com.google.common.base.f.k(strength2 == null, "Key strength was already set to %s", strength2);
        strength.getClass();
        this.d = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f8280a = true;
        }
    }

    public final String toString() {
        com.google.common.base.d.a aVar = new com.google.common.base.d.a(MapMaker.class.getSimpleName());
        int i10 = this.f8281b;
        if (i10 != -1) {
            String strValueOf = String.valueOf(i10);
            com.google.common.base.d.a.C0087a c0087a = new com.google.common.base.d.a.C0087a();
            aVar.f8164c.f8167c = c0087a;
            aVar.f8164c = c0087a;
            c0087a.f8166b = strValueOf;
            c0087a.f8165a = "initialCapacity";
        }
        int i11 = this.f8282c;
        if (i11 != -1) {
            String strValueOf2 = String.valueOf(i11);
            com.google.common.base.d.a.C0087a c0087a2 = new com.google.common.base.d.a.C0087a();
            aVar.f8164c.f8167c = c0087a2;
            aVar.f8164c = c0087a2;
            c0087a2.f8166b = strValueOf2;
            c0087a2.f8165a = "concurrencyLevel";
        }
        MapMakerInternalMap.Strength strength = this.d;
        if (strength != null) {
            String strQ = a0.a.Q(strength.toString());
            com.google.common.base.d.a.b bVar = new com.google.common.base.d.a.b();
            aVar.f8164c.f8167c = bVar;
            aVar.f8164c = bVar;
            bVar.f8166b = strQ;
            bVar.f8165a = "keyStrength";
        }
        MapMakerInternalMap.Strength strength2 = this.f8283e;
        if (strength2 != null) {
            String strQ2 = a0.a.Q(strength2.toString());
            com.google.common.base.d.a.b bVar2 = new com.google.common.base.d.a.b();
            aVar.f8164c.f8167c = bVar2;
            aVar.f8164c = bVar2;
            bVar2.f8166b = strQ2;
            bVar2.f8165a = "valueStrength";
        }
        if (this.f8284f != null) {
            com.google.common.base.d.a.b bVar3 = new com.google.common.base.d.a.b();
            aVar.f8164c.f8167c = bVar3;
            aVar.f8164c = bVar3;
            bVar3.f8166b = "keyEquivalence";
        }
        return aVar.toString();
    }
}
