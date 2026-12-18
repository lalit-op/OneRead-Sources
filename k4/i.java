package k4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements m4.a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13236a;

    public i(String str) {
        this.f13236a = str;
    }

    @Override // m4.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(j.a aVar) {
        synchronized (j.f13239c) {
            t3.h<String, ArrayList<m4.a<j.a>>> hVar = j.d;
            ArrayList<m4.a<j.a>> orDefault = hVar.getOrDefault(this.f13236a, null);
            if (orDefault == null) {
                return;
            }
            hVar.remove(this.f13236a);
            for (int i10 = 0; i10 < orDefault.size(); i10++) {
                orDefault.get(i10).accept(aVar);
            }
        }
    }
}
