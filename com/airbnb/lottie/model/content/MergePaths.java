package com.airbnb.lottie.model.content;

import c6.k;
import j6.b;
import m6.c;

/* JADX INFO: loaded from: classes.dex */
public final class MergePaths implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MergePathsMode f5222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5223b;

    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z10) {
        this.f5222a = mergePathsMode;
        this.f5223b = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        if (kVar.f4941l) {
            return new e6.k(this);
        }
        c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f5222a + '}';
    }
}
