package h;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f extends alldocumentreader.office.viewer.filereader.utils.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f11673l = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f11674k;

    public static final class a {
        public static f a(Activity activity, b bVar) {
            kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "ehBPWzoc"));
            f fVar = new f(activity, bVar);
            fVar.k();
            return fVar;
        }
    }

    public interface b {
        void a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Activity activity, b bVar) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("BWM5aRJpOXk=", "GeodRA6l"));
        this.f11674k = bVar;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f, b0.p, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        b bVar = this.f11674k;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.fb_dialog_feedback_thank;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        View viewFindViewById = findViewById(R.id.tv_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a.f(this, 4));
        }
        View viewFindViewById2 = findViewById(R.id.iv_close);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new a.g(this, 2));
        }
    }
}
