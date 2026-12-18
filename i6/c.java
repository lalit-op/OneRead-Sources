package i6;

import f6.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12373c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(ArrayList arrayList, int i10) {
        super(arrayList, 0);
        this.f12373c = i10;
    }

    @Override // i6.j
    public final f6.a e() {
        switch (this.f12373c) {
            case 0:
                return new f6.d((List) this.f12388b);
            default:
                return new n((List) this.f12388b);
        }
    }
}
