package f3;

import androidx.appcompat.widget.wps.java.awt.Color;

/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Color f10849c;

    public c2(e3.c cVar) {
        this.f10847a = cVar.readInt();
        this.f10848b = cVar.readInt();
        this.f10849c = new Color(cVar.readShort() >> 8, cVar.readShort() >> 8, cVar.readShort() >> 8, cVar.readShort() >> 8);
    }

    public final String toString() {
        return "[" + this.f10847a + ", " + this.f10848b + "] " + this.f10849c;
    }
}
