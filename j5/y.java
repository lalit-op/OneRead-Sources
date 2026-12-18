package j5;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public final class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f12849a;

    public y(View view) {
        this.f12849a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y) && ((y) obj).f12849a.equals(this.f12849a);
    }

    public final int hashCode() {
        return this.f12849a.hashCode();
    }
}
