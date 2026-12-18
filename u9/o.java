package u9;

import android.content.Context;
import com.my.target.y8;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16609c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f16610e;

    public /* synthetic */ o(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f16607a = i10;
        this.f16608b = obj;
        this.f16609c = obj2;
        this.d = obj3;
        this.f16610e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f16607a;
        Object obj = this.f16610e;
        Object obj2 = this.d;
        Object obj3 = this.f16609c;
        Object obj4 = this.f16608b;
        switch (i10) {
            case 0:
                t.a aVar = (t.a) obj4;
                ((t) obj3).q(aVar.f16625a, aVar.f16626b, (h) obj2, (k) obj);
                break;
            default:
                ((y8) obj4).a((List) obj3, (Map) obj2, (Context) obj);
                break;
        }
    }
}
