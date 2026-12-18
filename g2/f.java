package g2;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<e> f11426a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11427b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f11428c = new Rectangle();
    public boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f11429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f11430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w1.g f11431g;

    public class a implements Comparator<e> {
        @Override // java.util.Comparator
        public final int compare(e eVar, e eVar2) {
            return eVar.f11422a < eVar2.f11422a ? -1 : 0;
        }
    }

    public f(d dVar) {
        this.f11429e = dVar;
        Paint paint = new Paint(1);
        this.f11430f = paint;
        paint.setColor(x1.b.f18680f);
    }

    @Override // g2.c
    public final String a() {
        return "";
    }

    @Override // g2.c
    public final long b() {
        int i10 = this.f11427b;
        if (i10 < 0) {
            return 0L;
        }
        ArrayList<e> arrayList = this.f11426a;
        if (i10 < arrayList.size()) {
            return arrayList.get(this.f11427b).d;
        }
        return 0L;
    }

    @Override // g2.c
    public final void c() {
        this.f11427b = -1;
        this.f11426a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x016e  */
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
        f fVar = this;
        if (!h() || !fVar.d) {
            return;
        }
        Rectangle rectangle2 = new Rectangle();
        ?? r11 = 0;
        long j13 = j10;
        int i12 = 0;
        while (true) {
            ArrayList<e> arrayList = fVar.f11426a;
            if (i12 >= arrayList.size()) {
                return;
            }
            e eVar2 = arrayList.get(i12);
            if (eVar2.f11424c != fVar.f11431g) {
                rectangle = rectangle2;
            } else {
                long j14 = eVar2.d;
                if (j11 > j14) {
                    long j15 = eVar2.f11425e;
                    if (j13 < j15) {
                        int i13 = fVar.f11427b;
                        Paint paint2 = fVar.f11430f;
                        paint2.setColor(i12 == i13 ? x1.b.f18679e : x1.b.f18680f);
                        long jMax = Math.max(j13, j14);
                        j2.e eVarV = eVar.v(jMax, 7, r11);
                        if (eVarV == null) {
                            return;
                        }
                        ?? r14 = fVar.f11428c;
                        r14.setBounds(r11, r11, r11, r11);
                        ?? r12 = fVar.f11429e;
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
            }
            i12++;
            fVar = this;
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
    }

    @Override // g2.c
    public final long g() {
        int i10 = this.f11427b;
        if (i10 < 0) {
            return 0L;
        }
        ArrayList<e> arrayList = this.f11426a;
        if (i10 < arrayList.size()) {
            return arrayList.get(this.f11427b).f11425e;
        }
        return 0L;
    }

    @Override // g2.c
    public final boolean h() {
        return !this.f11426a.isEmpty();
    }

    @Override // g2.c
    public final boolean i() {
        return this.f11427b != -1;
    }

    @Override // g2.c
    public final boolean j() {
        int i10 = this.f11427b;
        if (i10 - 1 < 0) {
            return false;
        }
        this.f11427b = i10 - 1;
        return true;
    }

    @Override // g2.c
    public final void k() {
        Collections.sort(this.f11426a, new a());
    }

    @Override // g2.c
    public final boolean next() {
        if (this.f11427b + 1 >= this.f11426a.size()) {
            return false;
        }
        this.f11427b++;
        return true;
    }
}
