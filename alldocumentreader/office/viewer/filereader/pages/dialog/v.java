package alldocumentreader.office.viewer.filereader.pages.dialog;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class v implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f714a;

    public v(u uVar) {
        this.f714a = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z10;
        u uVar = this.f714a;
        View view = uVar.f708m0;
        if (view != null) {
            if (editable != null) {
                z10 = editable.length() == 0;
            }
            view.setVisibility(z10 ? 4 : 0);
        }
        View view2 = uVar.f709n0;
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
