package va;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.zzapw;

/* JADX INFO: loaded from: classes.dex */
public final class m implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f17143a;

    public m(p pVar) {
        this.f17143a = pVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zzapw zzapwVar = this.f17143a.f17156h;
        if (zzapwVar == null) {
            return false;
        }
        zzapwVar.zzd(motionEvent);
        return false;
    }
}
