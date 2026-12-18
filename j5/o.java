package j5;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f12825b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f12824a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<h> f12826c = new ArrayList<>();

    @Deprecated
    public o() {
    }

    public o(View view) {
        this.f12825b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f12825b == oVar.f12825b && this.f12824a.equals(oVar.f12824a);
    }

    public final int hashCode() {
        return this.f12824a.hashCode() + (this.f12825b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbK = a.a.k("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbK.append(this.f12825b);
        sbK.append("\n");
        String strH = androidx.appcompat.widget.wps.fc.codec.a.h(sbK.toString(), "    values:");
        HashMap map = this.f12824a;
        for (String str : map.keySet()) {
            strH = strH + "    " + str + ": " + map.get(str) + "\n";
        }
        return strH;
    }
}
