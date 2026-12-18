package ia;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.Ints;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f12548b = new k(ImmutableMap.of());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a5.a f12549c = new a5.a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap<e0, a> f12550a;

    public static final class a implements com.google.android.exoplayer2.h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a5.b f12551c = new a5.b(16);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e0 f12552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ImmutableList<Integer> f12553b;

        public a(e0 e0Var) {
            this.f12552a = e0Var;
            ImmutableList.a aVar = new ImmutableList.a();
            for (int i10 = 0; i10 < e0Var.f16567a; i10++) {
                aVar.c(Integer.valueOf(i10));
            }
            this.f12553b = aVar.f();
        }

        public a(e0 e0Var, List<Integer> list) {
            if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= e0Var.f16567a)) {
                throw new IndexOutOfBoundsException();
            }
            this.f12552a = e0Var;
            this.f12553b = ImmutableList.copyOf((Collection) list);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12552a.equals(aVar.f12552a) && this.f12553b.equals(aVar.f12553b);
        }

        public final int hashCode() {
            return (this.f12553b.hashCode() * 31) + this.f12552a.hashCode();
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(Integer.toString(0, 36), this.f12552a.toBundle());
            bundle.putIntArray(Integer.toString(1, 36), Ints.K(this.f12553b));
            return bundle;
        }
    }

    public k(ImmutableMap immutableMap) {
        this.f12550a = ImmutableMap.copyOf((Map) immutableMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return this.f12550a.equals(((k) obj).f12550a);
    }

    public final int hashCode() {
        return this.f12550a.hashCode();
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(Integer.toString(0, 36), ka.b.d(this.f12550a.values()));
        return bundle;
    }
}
