package g2;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f11415a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11416b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f11417c = new Rectangle();
    public boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f11418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f11419f;

    /* JADX INFO: renamed from: g2.a$a, reason: collision with other inner class name */
    public class C0118a implements Comparator<b> {
        @Override // java.util.Comparator
        public final int compare(b bVar, b bVar2) {
            return bVar.f11420a < bVar2.f11420a ? -1 : 0;
        }
    }

    public a(d dVar) {
        this.f11418e = dVar;
        Paint paint = new Paint(1);
        this.f11419f = paint;
        paint.setColor(x1.b.f18680f);
    }

    @Override // g2.c
    public final String a() {
        int i10;
        if (!h() || (i10 = this.f11416b) < 0) {
            return "";
        }
        ArrayList<b> arrayList = this.f11415a;
        if (i10 >= arrayList.size()) {
            return "";
        }
        b bVar = arrayList.get(this.f11416b);
        return this.f11418e.getDocument().b(bVar.f11420a, bVar.f11421b);
    }

    @Override // g2.c
    public final long b() {
        int i10 = this.f11416b;
        if (i10 < 0) {
            return 0L;
        }
        ArrayList<b> arrayList = this.f11415a;
        if (i10 < arrayList.size()) {
            return arrayList.get(this.f11416b).f11420a;
        }
        return 0L;
    }

    @Override // g2.c
    public final void c() {
        this.f11416b = -1;
        this.f11415a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0166  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [androidx.appcompat.widget.wps.java.awt.Rectangle] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [g2.d] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.appcompat.widget.wps.java.awt.Rectangle] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // g2.c
    public final void d(Canvas canvas, j2.e eVar, int i10, long j10, long j11, float f10) {
        Rectangle rectangle;
        int i11;
        long j12;
        ?? r10;
        Paint paint;
        int iP;
        a aVar = this;
        if (!h() || !aVar.d) {
            return;
        }
        Rectangle rectangle2 = new Rectangle();
        ?? r11 = 0;
        long j13 = j10;
        int i12 = 0;
        while (true) {
            ArrayList<b> arrayList = aVar.f11415a;
            if (i12 >= arrayList.size()) {
                return;
            }
            b bVar = arrayList.get(i12);
            long j14 = bVar.f11420a;
            if (j11 > j14) {
                long j15 = bVar.f11421b;
                if (j13 < j15) {
                    int i13 = aVar.f11416b;
                    Paint paint2 = aVar.f11419f;
                    paint2.setColor(i12 == i13 ? x1.b.f18679e : x1.b.f18680f);
                    long jMax = Math.max(j13, j14);
                    j2.e eVarV = eVar.v(jMax, 7, r11);
                    if (eVarV == null) {
                        return;
                    }
                    ?? r14 = aVar.f11417c;
                    r14.setBounds(r11, r11, r11, r11);
                    ?? r12 = aVar.f11418e;
                    r12.b(jMax, r14);
                    long jB = eVarV.b();
                    long jMin = Math.min(j11, j15);
                    int i14 = r14.x;
                    int width = eVarV.getWidth();
                    if (jMax == j14) {
                        rectangle2.setBounds(0, 0, 0, 0);
                        for (j2.e eVarH = eVarV; eVarH != null && eVarH.getType() != 0; eVarH = eVarH.h()) {
                            rectangle2.x = eVarH.getX() + rectangle2.x;
                            rectangle2.f2535y = eVarH.getY() + rectangle2.f2535y;
                        }
                        if (r12.getEditType() == 2 && r12.getTextBox() != null) {
                            rectangle2.x += r12.getTextBox().getBounds().x;
                            rectangle2.f2535y += r12.getTextBox().getBounds().f2535y;
                        }
                        width -= r14.x - rectangle2.x;
                    }
                    int iA = eVar.a((byte) 1);
                    j2.e eVarH2 = eVar.h();
                    if (eVarH2 != null) {
                        if (eVar.A() == null) {
                            iP = (int) (i10 - (eVarH2.p() * f10));
                            iA += eVarH2.p();
                        } else {
                            iP = i10;
                        }
                        if (eVar.l() == null) {
                            iA += eVarH2.t();
                        }
                        i11 = iP;
                        i14 = i14;
                    } else {
                        i11 = i10;
                    }
                    while (true) {
                        if (jB > jMin) {
                            rectangle = rectangle2;
                            j12 = jMax;
                            r10 = r14;
                            paint = paint2;
                            break;
                        }
                        float f11 = i14 * f10;
                        rectangle = rectangle2;
                        float f12 = i11;
                        i14 += width;
                        j12 = jMax;
                        r10 = r14;
                        paint = paint2;
                        canvas.drawRect(f11, f12, i14 * f10, (iA * f10) + f12, paint);
                        eVarV = eVarV.l();
                        if (eVarV == null) {
                            break;
                        }
                        width = eVarV.getWidth();
                        jB = eVarV.b();
                        r14 = r10;
                        paint2 = paint;
                        rectangle2 = rectangle;
                        jMax = j12;
                    }
                    if (j11 >= j15) {
                        r10.setBounds(0, 0, 0, 0);
                        r12.b(j15, r10);
                        int i15 = r10.x;
                        if (i15 > i14) {
                            float f13 = i14 * f10;
                            float f14 = i11;
                            canvas.drawRect(f13, f14, i15 * f10, (iA * f10) + f14, paint);
                        }
                    }
                    j13 = j12;
                } else {
                    rectangle = rectangle2;
                }
            } else {
                rectangle = rectangle2;
            }
            i12++;
            aVar = this;
            rectangle2 = rectangle;
            r11 = 0;
        }
    }

    @Override // g2.c
    public final void e(boolean z10) {
        this.d = z10;
    }

    @Override // g2.c
    public final void f(long j10, long j11, boolean z10) {
        ArrayList<b> arrayList = this.f11415a;
        if (z10) {
            this.f11416b = arrayList.size();
        }
        arrayList.add(new b(j10, j11));
    }

    @Override // g2.c
    public final long g() {
        int i10 = this.f11416b;
        if (i10 < 0) {
            return 0L;
        }
        ArrayList<b> arrayList = this.f11415a;
        if (i10 < arrayList.size()) {
            return arrayList.get(this.f11416b).f11421b;
        }
        return 0L;
    }

    @Override // g2.c
    public final boolean h() {
        return !this.f11415a.isEmpty();
    }

    @Override // g2.c
    public final boolean i() {
        return this.f11416b != -1;
    }

    @Override // g2.c
    public final boolean j() {
        int i10 = this.f11416b;
        if (i10 - 1 < 0) {
            return false;
        }
        this.f11416b = i10 - 1;
        return true;
    }

    @Override // g2.c
    public final void k() {
        Collections.sort(this.f11415a, new C0118a());
    }

    public final void l() {
        this.f11415a.clear();
        this.f11416b = -1;
    }

    @Override // g2.c
    public final boolean next() {
        if (this.f11416b + 1 >= this.f11415a.size()) {
            return false;
        }
        this.f11416b++;
        return true;
    }
}
