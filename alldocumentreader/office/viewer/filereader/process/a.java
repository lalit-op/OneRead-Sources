package alldocumentreader.office.viewer.filereader.process;

import eh.d;
import kotlin.jvm.internal.Ref$ObjectRef;
import lh.l;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class a implements w.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef<ZjPDFCore> f923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef<w.b> f924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<String, d> f925c;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Ref$ObjectRef<ZjPDFCore> ref$ObjectRef, Ref$ObjectRef<w.b> ref$ObjectRef2, l<? super String, d> lVar) {
        this.f923a = ref$ObjectRef;
        this.f924b = ref$ObjectRef2;
        this.f925c = lVar;
    }

    @Override // w.b.a
    public final void a() {
        w.b bVar = this.f924b.element;
        if (bVar != null) {
            bVar.u0();
        }
    }

    @Override // w.b.a
    public final void b(String str) {
        boolean zAuthenticatePassword;
        fd.b.t("AmEdcxJvKGQ=", "KAZ09H76");
        b bVar = b.f926a;
        ZjPDFCore zjPDFCore = this.f923a.element;
        bVar.getClass();
        try {
            zAuthenticatePassword = zjPDFCore.authenticatePassword(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            zAuthenticatePassword = false;
        }
        Ref$ObjectRef<w.b> ref$ObjectRef = this.f924b;
        if (zAuthenticatePassword) {
            w.b bVar2 = ref$ObjectRef.element;
            if (bVar2 != null) {
                bVar2.u0();
            }
            this.f925c.invoke(str);
            return;
        }
        w.b bVar3 = ref$ObjectRef.element;
        if (bVar3 != null) {
            bVar3.A0();
        }
    }
}
