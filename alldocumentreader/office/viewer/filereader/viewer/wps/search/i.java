package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class i implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchHelper f1588a;

    public i(SearchHelper searchHelper) {
        this.f1588a = searchHelper;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        androidx.appcompat.widget.wps.system.i iVarF;
        if (editable != null) {
            SearchHelper searchHelper = this.f1588a;
            AppCompatImageView appCompatImageView = searchHelper.f1553e;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(TextUtils.isEmpty(j.p0(editable.toString()).toString()) ^ true ? 0 : 8);
            }
            searchHelper.g(false);
            if (!TextUtils.isEmpty(j.p0(editable.toString()).toString()) || (iVarF = searchHelper.f()) == null) {
                return;
            }
            iVarF.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
