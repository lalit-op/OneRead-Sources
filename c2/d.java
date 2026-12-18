package c2;

import androidx.appcompat.widget.wps.java.awt.Dimension;
import i2.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Dimension f4841c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f4843f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4842e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f4839a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4840b = new ArrayList();
    public ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4844g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4845h = false;

    public final synchronized void a() {
        j jVar = this.f4839a;
        if (jVar != null) {
            jVar.dispose();
            this.f4839a = null;
        }
        ArrayList arrayList = this.f4840b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d();
            }
            this.f4840b.clear();
            this.f4840b = null;
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((f) it2.next()).d();
            }
            this.d.clear();
            this.d = null;
        }
        HashMap map = this.f4843f;
        if (map != null) {
            map.clear();
            this.f4843f = null;
        }
    }

    public final f b(int i10) {
        if (i10 < 0 || i10 >= this.f4840b.size()) {
            return null;
        }
        return (f) this.f4840b.get(i10);
    }

    public final f c(int i10) {
        if (i10 < 0 || i10 >= this.d.size()) {
            return null;
        }
        return (f) this.d.get(i10);
    }
}
