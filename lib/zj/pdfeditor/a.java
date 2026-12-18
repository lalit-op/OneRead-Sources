package lib.zj.pdfeditor;

import java.util.Objects;
import lib.zj.pdfeditor.ZjPDFCore.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<Params, Result> implements th.c<Params, Result> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZjPDFCore.b f14206a;

    public a(ZjPDFCore zjPDFCore) {
        try {
            Objects.requireNonNull(zjPDFCore);
            this.f14206a = zjPDFCore.new b();
        } catch (RuntimeException e4) {
            fd.b.P("PDFCancellableTaskDefinition cookie init error", e4);
        }
    }

    public abstract Boolean a(ZjPDFCore.b bVar, Object... objArr);
}
