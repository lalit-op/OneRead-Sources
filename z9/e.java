package z9;

import java.util.Collections;
import java.util.List;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f19906b;

    public e(List list, int i10) {
        this.f19905a = i10;
        if (i10 != 1) {
            this.f19906b = list;
        } else {
            this.f19906b = Collections.unmodifiableList(list);
        }
    }

    @Override // y9.f
    public final int a(long j10) {
        switch (this.f19905a) {
            case 0:
                return j10 < 0 ? 0 : -1;
            default:
                return j10 < 0 ? 0 : -1;
        }
    }

    @Override // y9.f
    public final long b(int i10) {
        switch (this.f19905a) {
            case 0:
                ka.a.c(i10 == 0);
                break;
            default:
                ka.a.c(i10 == 0);
                break;
        }
        return 0L;
    }

    @Override // y9.f
    public final List c(long j10) {
        int i10 = this.f19905a;
        List list = this.f19906b;
        switch (i10) {
            case 0:
                return j10 >= 0 ? list : Collections.emptyList();
            default:
                return j10 >= 0 ? list : Collections.emptyList();
        }
    }

    @Override // y9.f
    public final int d() {
        return 1;
    }
}
