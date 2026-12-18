package ie;

import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f12622a;

    public d(e eVar) {
        this.f12622a = eVar;
    }

    public final void a(Object obj, Writer writer) {
        e eVar = this.f12622a;
        f fVar = new f(writer, eVar.f12627a, eVar.f12628b, eVar.f12629c, eVar.d);
        fVar.g(obj);
        fVar.i();
        fVar.f12632b.flush();
    }
}
