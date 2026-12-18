package u2;

import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import i2.h;
import i2.i;
import i2.k;
import n2.e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f16412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f16413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f16414c;
    public static i2.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h f16415e;

    public static int a(k kVar, r2.e eVar, int i10, byte b10, String str) {
        i2.b bVar;
        if (str == null || str.length() == 0) {
            h hVar = f16415e;
            if (hVar != null) {
                hVar.a(f16415e.d + "\n");
                int i11 = f16413b + 1;
                f16413b = i11;
                f16415e.f12265b = (long) i11;
            } else {
                f16415e = new h("\n");
                RunAttr.instance().setRunAttribute(f16412a, i10, null, f16415e.f12266c, d);
                h hVar2 = f16415e;
                int i12 = f16413b;
                hVar2.f12264a = i12;
                int i13 = i12 + 1;
                f16413b = i13;
                hVar2.f12265b = i13;
                f16414c.a(hVar2);
            }
            i iVar = f16414c;
            iVar.f12265b = f16413b;
            kVar.a(iVar);
            i iVar2 = new i();
            f16414c = iVar2;
            iVar2.f12264a = f16413b;
            bVar = new i2.b();
        } else {
            f16415e = new h(str);
            RunAttr.instance().setRunAttribute(f16412a, i10, null, f16415e.f12266c, d);
            h hVar3 = f16415e;
            int i14 = f16413b;
            hVar3.f12264a = i14;
            int length = str.length() + i14;
            f16413b = length;
            h hVar4 = f16415e;
            hVar4.f12265b = length;
            f16414c.a(hVar4);
            f16415e.a(f16415e.d + "\n");
            int i15 = f16413b + 1;
            f16413b = i15;
            long j10 = (long) i15;
            f16415e.f12265b = j10;
            i iVar3 = f16414c;
            iVar3.f12265b = j10;
            kVar.a(iVar3);
            i iVar4 = new i();
            f16414c = iVar4;
            iVar4.f12264a = f16413b;
            bVar = new i2.b();
        }
        d = bVar;
        ParaAttr.instance().setParaAttribute(eVar, f16414c.f12266c, d);
        ((i2.b) f16414c.f12266c).e(DataFormatRecord.sid, b10);
        f16415e = null;
        return f16413b;
    }

    public static void b(k kVar, r2.e eVar, String str, int i10, byte b10) {
        if (!str.contains("\n")) {
            f16415e = new h(str);
            RunAttr.instance().setRunAttribute(f16412a, i10, null, f16415e.f12266c, d);
            h hVar = f16415e;
            int i11 = f16413b;
            hVar.f12264a = i11;
            int length = str.length() + i11;
            f16413b = length;
            h hVar2 = f16415e;
            hVar2.f12265b = length;
            f16414c.a(hVar2);
            return;
        }
        while (true) {
            int iIndexOf = str.indexOf(10);
            if (iIndexOf < 0) {
                break;
            }
            f16413b = a(kVar, eVar, i10, b10, str.substring(0, iIndexOf));
            int i12 = iIndexOf + 1;
            if (i12 >= str.length()) {
                str = null;
                break;
            }
            str = str.substring(i12, str.length());
        }
        if (str != null) {
            f16413b = a(kVar, eVar, i10, b10, str);
        }
    }
}
