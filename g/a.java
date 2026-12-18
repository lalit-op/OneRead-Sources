package g;

import a.m;
import alldocumentreader.office.viewer.filereader.pages.list.i;
import android.content.Context;
import e0.d;
import fd.b;
import java.util.ArrayList;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f11389r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, ArrayList<d> arrayList, i.b bVar) {
        super(context, arrayList, bVar);
        f.f(context, b.t("B28jdAF4dA==", "MVjx1csg"));
        f.f(arrayList, b.t("FmEaYSlpKXQ=", "ivE5FgNr"));
        f.f(bVar, b.t("HmkddABuP3I=", "80YXsTmt"));
        this.f11389r = context;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i
    public final String f(d dVar) {
        b.t("FGkCZShvPmVs", "YJnaq4Rm");
        StringBuilder sb2 = new StringBuilder();
        long j10 = dVar.f10473c;
        Context context = this.f11389r;
        sb2.append(rb.a.D(context, j10));
        sb2.append(' ');
        sb2.append(m.U(context, dVar.f10477h));
        return sb2.toString();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i
    public final void k(d dVar) {
        b.t("FGkCZShvPmVs", "1zK0dI0r");
    }
}
