package alldocumentreader.office.viewer.filereader.utils.debug;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f996a;

    public h(g gVar) {
        this.f996a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z10;
        g gVar = this.f996a;
        View view = gVar.f992m0;
        if (view != null) {
            if (editable != null) {
                z10 = editable.length() == 0;
            }
            view.setVisibility(z10 ? 4 : 0);
        }
        View view2 = gVar.f993n0;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
