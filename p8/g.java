package p8;

import android.util.SparseArray;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.my.target.a6;
import com.my.target.nativeads.NativeAdLoader;
import com.my.target.o;
import java.util.Map;
import u8.w;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements r8.a.InterfaceC0188a, ka.l.a, ka.l.b, com.my.target.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15270c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f15268a = i10;
        this.f15269b = obj;
        this.f15270c = obj2;
    }

    @Override // com.my.target.l.b
    public final void a(o oVar, String str) {
        ((NativeAdLoader) this.f15269b).lambda$load$0((com.my.target.l) this.f15270c, (a6) oVar, str);
    }

    @Override // ka.l.b
    public final void a(Object obj, ka.h hVar) {
        u8.b bVar = (u8.b) obj;
        SparseArray<u8.b.a> sparseArray = ((w) this.f15269b).f16509e;
        SparseArray sparseArray2 = new SparseArray(hVar.b());
        for (int i10 = 0; i10 < hVar.b(); i10++) {
            int iA = hVar.a(i10);
            u8.b.a aVar = sparseArray.get(iA);
            aVar.getClass();
            sparseArray2.append(iA, aVar);
        }
        bVar.L();
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        i iVar = (i) this.f15269b;
        Map map = (Map) this.f15270c;
        iVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            iVar.f15281i.m(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        switch (this.f15268a) {
            case 1:
                ((u8.b) obj).j0();
                break;
            default:
                ((u8.b) obj).O();
                break;
        }
    }
}
