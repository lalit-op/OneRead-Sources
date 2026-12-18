package i6;

import f6.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12372c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(ArrayList arrayList, int i10) {
        super(arrayList, 0);
        this.f12372c = i10;
    }

    @Override // i6.j
    public final f6.a e() {
        switch (this.f12372c) {
            case 0:
                return new f6.b((List) this.f12388b);
            default:
                return new l((List) this.f12388b);
        }
    }
}
