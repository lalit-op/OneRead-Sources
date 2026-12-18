package y2;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18837a = -65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18838b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap<Integer, List<e>> f18839c = new HashMap<>();

    public final void a(Canvas canvas, int i10, float f10) {
        canvas.scale(f10, f10);
        List<e> list = this.f18839c.get(Integer.valueOf(i10));
        Paint paintA = b1.c.f4683c.a();
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                e eVar = list.get(i11);
                paintA.setStrokeWidth(eVar.f18842b);
                paintA.setColor(eVar.f18843c);
                canvas.drawPath(eVar.f18841a, paintA);
            }
        }
    }

    public final List<e> b(int i10, boolean z10) {
        if (z10 && this.f18839c.get(Integer.valueOf(i10)) == null) {
            this.f18839c.put(Integer.valueOf(i10), new ArrayList());
        }
        return this.f18839c.get(Integer.valueOf(i10));
    }
}
