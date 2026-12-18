package u9;

import android.content.Context;
import com.my.target.o2;
import com.my.target.y4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16613c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(int i10, Object obj, Object obj2, Object obj3) {
        this.f16611a = i10;
        this.f16612b = obj;
        this.f16613c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f16611a;
        Object obj = this.d;
        Object obj2 = this.f16613c;
        Object obj3 = this.f16612b;
        switch (i10) {
            case 0:
                t.a aVar = (t.a) obj3;
                ((t) obj2).C(aVar.f16625a, aVar.f16626b, (k) obj);
                break;
            case 1:
                rd.g gVar = (rd.g) obj3;
                gVar.getClass();
                gVar.f15875a.execute(new alldocumentreader.office.viewer.filereader.main.a(10, (Runnable) obj2, (rd.h.b) obj));
                break;
            case 2:
                ((com.my.target.l) obj3).b((y4) obj2, (Context) obj);
                break;
            default:
                ((o2) obj3).c((y4) obj2, (Context) obj);
                break;
        }
    }
}
