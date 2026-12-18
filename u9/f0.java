package u9;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements com.google.android.exoplayer2.h {
    public static final f0 d = new f0(new e0[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList<e0> f16572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16573c;

    static {
        new a5.a(10);
    }

    public f0(e0... e0VarArr) {
        this.f16572b = ImmutableList.copyOf(e0VarArr);
        this.f16571a = e0VarArr.length;
        int i10 = 0;
        while (true) {
            ImmutableList<e0> immutableList = this.f16572b;
            if (i10 >= immutableList.size()) {
                return;
            }
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < immutableList.size(); i12++) {
                if (immutableList.get(i10).equals(immutableList.get(i12))) {
                    ka.a.g("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public final e0 a(int i10) {
        return this.f16572b.get(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f16571a == f0Var.f16571a && this.f16572b.equals(f0Var.f16572b);
    }

    public final int hashCode() {
        if (this.f16573c == 0) {
            this.f16573c = this.f16572b.hashCode();
        }
        return this.f16573c;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(Integer.toString(0, 36), ka.b.d(this.f16572b));
        return bundle;
    }
}
