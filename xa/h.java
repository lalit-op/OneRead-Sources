package xa;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public final class h extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ya.o f18755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18756b;

    public h(Activity activity, String str, String str2, String str3) {
        super(activity);
        ya.o oVar = new ya.o(activity);
        oVar.f19194c = str;
        this.f18755a = oVar;
        oVar.f19195e = str2;
        oVar.d = str3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f18756b) {
            return false;
        }
        this.f18755a.a(motionEvent);
        return false;
    }
}
