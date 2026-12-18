package yc;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f19267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f19268b;

    public h(com.google.android.material.textfield.b bVar, AutoCompleteTextView autoCompleteTextView) {
        this.f19268b = bVar;
        this.f19267a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 1) {
            com.google.android.material.textfield.b bVar = this.f19268b;
            bVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f8108k;
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 300) {
                z10 = false;
            }
            if (z10) {
                bVar.f8106i = false;
            }
            com.google.android.material.textfield.b.e(bVar, this.f19267a);
        }
        return false;
    }
}
