package hc;

import android.R;
import android.content.res.TypedArray;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.a f12239a;

    public c(com.google.android.material.bottomsheet.a aVar) {
        this.f12239a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.google.android.material.bottomsheet.a aVar = this.f12239a;
        if (aVar.f7574e && aVar.isShowing()) {
            if (!aVar.f7576g) {
                TypedArray typedArrayObtainStyledAttributes = aVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                aVar.f7575f = typedArrayObtainStyledAttributes.getBoolean(0, true);
                typedArrayObtainStyledAttributes.recycle();
                aVar.f7576g = true;
            }
            if (aVar.f7575f) {
                aVar.cancel();
            }
        }
    }
}
