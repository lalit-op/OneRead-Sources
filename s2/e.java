package s2;

import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f15984k = {"accent1", "accent2", "accent3", "accent4", "accent5", "accent6"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f15985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f15986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f15987c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f15988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f15989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f15990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f15991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f15992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f15993j;

    public static int a(Map map, int i10) {
        int i11 = i10 % 7;
        if (i11 == 1) {
            return -16777216;
        }
        return ((Integer) map.get(f15984k[((i11 - 2) + 7) % 7])).intValue();
    }

    public final c b(int i10) {
        b bVar;
        c cVar;
        if (this.f15991h == null) {
            this.f15991h = new c();
            b bVar2 = new b(-16777216);
            bVar2.f15974b = -1;
            bVar2.b(-1);
            this.f15991h.f15981g = bVar2;
            int i11 = i10 & 16777215;
            b bVar3 = new b(i11 == 0 ? Color.rgb(a0.b.f(0.15000000596046448d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.15000000596046448d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.15000000596046448d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)) : Color.rgb(a0.b.f(-0.5d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
            bVar3.f15974b = -1;
            bVar3.b(-1);
            this.f15991h.f15982h = bVar3;
            b bVar4 = new b(i11 == 0 ? Color.rgb(a0.b.f(0.25d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.25d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.25d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)) : Color.rgb(a0.b.f(-0.25d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.25d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.25d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
            bVar4.f15974b = -1;
            c cVar2 = this.f15991h;
            cVar2.f15976a = bVar4;
            cVar2.f15978c = bVar4;
            if (i11 == 0) {
                i10 = Color.rgb(a0.b.f(0.5d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.5d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.5d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            bVar = new b(i10);
            bVar.f15974b = -1;
            cVar = this.f15991h;
        } else {
            int i12 = i10 & 16777215;
            int iRgb = i12 == 0 ? Color.rgb(a0.b.f(0.15000000596046448d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.15000000596046448d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.15000000596046448d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)) : Color.rgb(a0.b.f(-0.5d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.5d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            b bVar5 = this.f15991h.f15982h;
            bVar5.c(iRgb);
            this.f15991h.f15982h = bVar5;
            int iRgb2 = i12 == 0 ? Color.rgb(a0.b.f(0.25d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.25d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.25d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)) : Color.rgb(a0.b.f(-0.25d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.25d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(-0.25d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            b bVar6 = this.f15991h.f15976a;
            bVar6.c(iRgb2);
            c cVar3 = this.f15991h;
            cVar3.f15976a = bVar6;
            cVar3.f15978c = bVar6;
            if (i12 == 0) {
                i10 = Color.rgb(a0.b.f(0.5d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.5d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.5d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            }
            bVar = this.f15991h.f15977b;
            bVar.c(i10);
            cVar = this.f15991h;
        }
        cVar.f15977b = bVar;
        cVar.d = bVar;
        return this.f15991h;
    }

    public final c c() {
        if (this.f15992i == null) {
            this.f15992i = new c();
            b bVar = new b(-16777216);
            bVar.f15974b = -1;
            this.f15992i.f15981g = bVar;
            b bVar2 = new b(-5921371);
            c cVar = this.f15992i;
            cVar.f15976a = bVar2;
            cVar.f15978c = bVar2;
            b bVar3 = new b(-2565928);
            c cVar2 = this.f15992i;
            cVar2.f15977b = bVar3;
            cVar2.d = bVar3;
        }
        return this.f15992i;
    }

    public final c d(int i10, int i11) {
        b bVar;
        c cVar = this.f15993j;
        if (cVar == null) {
            this.f15993j = new c();
            b bVar2 = new b(i10);
            bVar2.f15974b = -1;
            this.f15993j.f15981g = bVar2;
            b bVar3 = new b(a0.b.k(0.6000000238418579d, i11));
            c cVar2 = this.f15993j;
            cVar2.f15976a = bVar3;
            cVar2.f15978c = bVar3;
            bVar = new b(a0.b.k(0.800000011920929d, i11));
        } else {
            b bVar4 = cVar.f15981g;
            bVar4.c(i10);
            this.f15993j.f15981g = bVar4;
            int iK = a0.b.k(0.6000000238418579d, i11);
            b bVar5 = this.f15993j.f15976a;
            bVar5.c(iK);
            c cVar3 = this.f15993j;
            cVar3.f15976a = bVar5;
            cVar3.f15978c = bVar5;
            int iK2 = a0.b.k(0.800000011920929d, i11);
            bVar = this.f15993j.f15977b;
            bVar.c(iK2);
        }
        c cVar4 = this.f15993j;
        cVar4.f15977b = bVar;
        cVar4.d = bVar;
        return this.f15993j;
    }

    public final c e(int i10) {
        b bVar;
        c cVar;
        c cVar2 = this.f15987c;
        if (cVar2 == null) {
            this.f15987c = new c();
            b bVar2 = new b(-1);
            bVar2.b(i10);
            c cVar3 = this.f15987c;
            cVar3.f15981g = bVar2;
            cVar3.f15982h = bVar2;
            b bVar3 = new b(Color.rgb(a0.b.f(0.800000011920929d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
            bVar3.b(i10);
            c cVar4 = this.f15987c;
            cVar4.f15976a = bVar3;
            cVar4.f15978c = bVar3;
            bVar = new b(-1);
            bVar.b(i10);
            cVar = this.f15987c;
        } else {
            b bVar4 = cVar2.f15981g;
            bVar4.b(i10);
            c cVar5 = this.f15987c;
            cVar5.f15981g = bVar4;
            cVar5.f15982h = bVar4;
            int iRgb = Color.rgb(a0.b.f(0.800000011920929d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            b bVar5 = this.f15987c.f15976a;
            bVar5.c(iRgb);
            bVar5.b(i10);
            c cVar6 = this.f15987c;
            cVar6.f15976a = bVar5;
            cVar6.f15978c = bVar5;
            bVar = cVar6.f15977b;
            bVar.b(i10);
            cVar = this.f15987c;
        }
        cVar.f15977b = bVar;
        cVar.d = bVar;
        return this.f15987c;
    }

    public final c f(int i10) {
        c cVar = this.f15985a;
        if (cVar == null) {
            this.f15985a = new c();
            b bVar = new b(-1);
            bVar.f15974b = i10;
            bVar.b(i10);
            c cVar2 = this.f15985a;
            cVar2.f15981g = bVar;
            cVar2.f15982h = bVar;
            b bVar2 = new b(Color.rgb(a0.b.f(0.800000011920929d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
            bVar2.f15974b = i10;
            c cVar3 = this.f15985a;
            cVar3.f15976a = bVar2;
            cVar3.f15978c = bVar2;
            b bVar3 = new b(-1);
            bVar3.f15974b = i10;
            c cVar4 = this.f15985a;
            cVar4.f15977b = bVar3;
            cVar4.d = bVar3;
        } else {
            b bVar4 = cVar.f15981g;
            bVar4.f15974b = i10;
            bVar4.b(i10);
            c cVar5 = this.f15985a;
            cVar5.f15981g = bVar4;
            cVar5.f15982h = bVar4;
            int iRgb = Color.rgb(a0.b.f(0.800000011920929d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            b bVar5 = this.f15985a.f15976a;
            bVar5.c(iRgb);
            bVar5.f15974b = i10;
            c cVar6 = this.f15985a;
            cVar6.f15976a = bVar5;
            cVar6.f15978c = bVar5;
            b bVar6 = cVar6.f15977b;
            bVar6.f15974b = i10;
            cVar6.f15977b = bVar6;
            cVar6.d = bVar6;
        }
        return this.f15985a;
    }

    public final c g(int i10) {
        b bVar;
        c cVar;
        c cVar2 = this.f15986b;
        if (cVar2 == null) {
            this.f15986b = new c();
            b bVar2 = new b(i10);
            bVar2.f15974b = -1;
            bVar2.b(i10);
            this.f15986b.f15981g = bVar2;
            bVar = new b(-1);
            bVar.b(i10);
            cVar = this.f15986b;
            cVar.f15982h = bVar;
            cVar.f15976a = bVar;
            cVar.f15978c = bVar;
        } else {
            b bVar3 = cVar2.f15981g;
            bVar3.c(i10);
            bVar3.b(i10);
            c cVar3 = this.f15986b;
            cVar3.f15981g = bVar3;
            bVar = cVar3.f15976a;
            bVar.b(i10);
            cVar = this.f15986b;
            cVar.f15982h = bVar;
            cVar.f15976a = bVar;
            cVar.f15978c = bVar;
        }
        cVar.f15977b = bVar;
        cVar.d = bVar;
        return this.f15986b;
    }

    public final c h(int i10) {
        c cVar = this.f15989f;
        if (cVar == null) {
            this.f15989f = new c();
            b bVar = new b(i10);
            bVar.f15974b = -1;
            c cVar2 = this.f15989f;
            cVar2.f15981g = bVar;
            cVar2.f15979e = bVar;
            cVar2.f15980f = bVar;
            b bVar2 = new b(-2565928);
            c cVar3 = this.f15989f;
            cVar3.f15976a = bVar2;
            cVar3.f15978c = bVar2;
            b bVar3 = new b(-1);
            c cVar4 = this.f15989f;
            cVar4.f15977b = bVar3;
            cVar4.d = bVar3;
        } else {
            b bVar4 = cVar.f15981g;
            bVar4.c(i10);
            c cVar5 = this.f15989f;
            cVar5.f15979e = bVar4;
            cVar5.f15980f = bVar4;
        }
        return this.f15989f;
    }

    public final c i(int i10) {
        b bVar;
        c cVar;
        c cVar2 = this.d;
        if (cVar2 == null) {
            this.d = new c();
            b bVar2 = new b(i10);
            bVar2.f15974b = -1;
            bVar2.b(i10);
            this.d.f15981g = bVar2;
            b bVar3 = new b(Color.rgb(a0.b.f(0.800000011920929d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
            bVar3.b(i10);
            c cVar3 = this.d;
            cVar3.f15976a = bVar3;
            cVar3.f15978c = bVar3;
            bVar = new b(-1);
            bVar.b(i10);
            cVar = this.d;
        } else {
            b bVar4 = cVar2.f15981g;
            bVar4.c(i10);
            bVar4.b(i10);
            bVar4.f15974b = -1;
            this.d.f15981g = bVar4;
            int iRgb = Color.rgb(a0.b.f(0.800000011920929d, Color.red(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.green(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(0.800000011920929d, Color.blue(i10) & FunctionEval.FunctionID.EXTERNAL_FUNC));
            b bVar5 = this.d.f15976a;
            bVar5.c(iRgb);
            bVar5.b(i10);
            c cVar4 = this.d;
            cVar4.f15976a = bVar5;
            cVar4.f15978c = bVar5;
            bVar = cVar4.f15977b;
            bVar.b(i10);
            cVar = this.d;
        }
        cVar.f15977b = bVar;
        cVar.d = bVar;
        return this.d;
    }

    public final c j(int i10) {
        b bVar;
        if (this.f15990g == null) {
            this.f15990g = new c();
            b bVar2 = new b(a0.b.k(0.6000000238418579d, i10));
            bVar2.b(i10);
            c cVar = this.f15990g;
            cVar.f15976a = bVar2;
            cVar.f15978c = bVar2;
            bVar = new b(a0.b.k(0.800000011920929d, i10));
        } else {
            int iK = a0.b.k(0.6000000238418579d, i10);
            b bVar3 = this.f15990g.f15976a;
            bVar3.c(iK);
            bVar3.b(i10);
            c cVar2 = this.f15990g;
            cVar2.f15976a = bVar3;
            cVar2.f15978c = bVar3;
            int iK2 = a0.b.k(0.800000011920929d, i10);
            bVar = this.f15990g.f15981g;
            bVar.c(iK2);
        }
        bVar.b(i10);
        c cVar3 = this.f15990g;
        cVar3.f15981g = bVar;
        cVar3.f15982h = bVar;
        cVar3.f15977b = bVar;
        cVar3.d = bVar;
        return this.f15990g;
    }

    public final c k(int i10) {
        b bVar;
        c cVar = this.f15988e;
        if (cVar == null) {
            this.f15988e = new c();
            b bVar2 = new b(i10);
            bVar2.b(-1);
            bVar2.f15974b = -1;
            c cVar2 = this.f15988e;
            cVar2.f15981g = bVar2;
            cVar2.f15979e = bVar2;
            cVar2.f15980f = bVar2;
            cVar2.f15982h = bVar2;
            b bVar3 = new b(a0.b.k(0.6000000238418579d, i10));
            bVar3.b(-1);
            c cVar3 = this.f15988e;
            cVar3.f15976a = bVar3;
            cVar3.f15978c = bVar3;
            bVar = new b(a0.b.k(0.800000011920929d, i10));
        } else {
            b bVar4 = cVar.f15981g;
            bVar4.c(i10);
            bVar4.b(-1);
            bVar4.f15974b = -1;
            c cVar4 = this.f15988e;
            cVar4.f15981g = bVar4;
            cVar4.f15979e = bVar4;
            cVar4.f15980f = bVar4;
            cVar4.f15982h = bVar4;
            int iK = a0.b.k(0.6000000238418579d, i10);
            b bVar5 = this.f15988e.f15976a;
            bVar5.c(iK);
            bVar5.b(-1);
            c cVar5 = this.f15988e;
            cVar5.f15976a = bVar5;
            cVar5.f15978c = bVar5;
            int iK2 = a0.b.k(0.800000011920929d, i10);
            bVar = this.f15988e.f15977b;
            bVar.c(iK2);
        }
        bVar.b(-1);
        c cVar6 = this.f15988e;
        cVar6.f15977b = bVar;
        cVar6.d = bVar;
        return this.f15988e;
    }
}
