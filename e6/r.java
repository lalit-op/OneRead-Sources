package e6;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r implements b, f6.a.InterfaceC0111a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10697b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ShapeTrimPath.Type f10698c;
    public final f6.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f6.c f10699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f6.c f10700f;

    public r(com.airbnb.lottie.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.getClass();
        this.f10696a = shapeTrimPath.f5251e;
        this.f10698c = shapeTrimPath.f5248a;
        f6.a<Float, Float> aVarE = shapeTrimPath.f5249b.e();
        this.d = (f6.c) aVarE;
        f6.a<Float, Float> aVarE2 = shapeTrimPath.f5250c.e();
        this.f10699e = (f6.c) aVarE2;
        f6.a<Float, Float> aVarE3 = shapeTrimPath.d.e();
        this.f10700f = (f6.c) aVarE3;
        aVar.d(aVarE);
        aVar.d(aVarE2);
        aVar.d(aVarE3);
        aVarE.a(this);
        aVarE2.a(this);
        aVarE3.a(this);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f10697b;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((f6.a.InterfaceC0111a) arrayList.get(i10)).a();
            i10++;
        }
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
    }

    public final void d(f6.a.InterfaceC0111a interfaceC0111a) {
        this.f10697b.add(interfaceC0111a);
    }
}
