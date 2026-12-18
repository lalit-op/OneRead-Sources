package c2;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.HashMap;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rectangle f4859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i2.e f4860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f4861c = new HashMap();
    public Hashtable d;

    public final void a() {
        this.f4859a = null;
        i2.e eVar = this.f4860b;
        if (eVar != null) {
            i2.b bVar = (i2.b) eVar;
            bVar.f12268b = null;
            bVar.f12269c = null;
            this.f4860b = null;
        }
        HashMap map = this.f4861c;
        if (map != null) {
            map.clear();
            this.f4861c = null;
        }
        Hashtable hashtable = this.d;
        if (hashtable != null) {
            hashtable.clear();
            this.d = null;
        }
    }

    public final int b(int i10) {
        Integer num;
        if (this.f4861c.isEmpty() || (num = (Integer) this.f4861c.get(Integer.valueOf(i10))) == null) {
            return -1;
        }
        return num.intValue();
    }
}
