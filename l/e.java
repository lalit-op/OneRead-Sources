package l;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.f;
import android.app.Activity;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f13705k = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Activity activity) {
        super(activity);
        kotlin.jvm.internal.f.f(activity, fd.b.t("L2MiaS9pTHk=", "9uNVY88u"));
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final int g() {
        return R.layout.bottom_dialog_thanks_rate_us;
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void h() {
    }

    @Override // alldocumentreader.office.viewer.filereader.utils.f
    public final void i() {
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.tv_content);
        if (appCompatTextView != null) {
            appCompatTextView.setText(getContext().getString(R.string.thanks_for_love, getContext().getString(R.string.one_read)));
        }
        View viewFindViewById = findViewById(R.id.tv_bt_positive);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 12));
        }
    }
}
