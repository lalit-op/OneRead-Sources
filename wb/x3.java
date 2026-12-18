package wb;

import android.content.ContentValues;
import android.content.ServiceConnection;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.IInterface;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzfx;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class x3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18453a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IInterface f18454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18455c;
    public final /* synthetic */ Object d;

    public x3(y3 y3Var, zzbr zzbrVar, ServiceConnection serviceConnection) {
        this.d = y3Var;
        this.f18454b = zzbrVar;
        this.f18455c = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        int i10 = this.f18453a;
        IInterface iInterface = this.f18454b;
        Object obj = this.d;
        switch (i10) {
            case 0:
                y3 y3Var = (y3) obj;
                zzbr zzbrVar = (zzbr) iInterface;
                l4 l4Var = y3Var.f18468b.f18499a;
                k4 k4Var = l4Var.f18132j;
                i3 i3Var = l4Var.f18131i;
                l4.g(k4Var);
                k4Var.b();
                Bundle bundle = new Bundle();
                bundle.putString("package_name", y3Var.f18467a);
                try {
                    if (zzbrVar.zzd(bundle) == null) {
                        l4.g(i3Var);
                        i3Var.f18035f.a("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e4) {
                    l4.g(i3Var);
                    i3Var.f18035f.b(e4.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                k4 k4Var2 = l4Var.f18132j;
                l4.g(k4Var2);
                k4Var2.b();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                String str = (String) this.f18455c;
                Bundle bundle2 = (Bundle) obj;
                j jVar = ((u4) iInterface).f18345a.f17928c;
                d7.D(jVar);
                jVar.b();
                jVar.c();
                com.google.android.gms.common.internal.l.e(str);
                com.google.android.gms.common.internal.l.e("dep");
                TextUtils.isEmpty("");
                l4 l4Var2 = jVar.f18367a;
                if (bundle2 == null || bundle2.isEmpty()) {
                    qVar = new q(new Bundle());
                } else {
                    Bundle bundle3 = new Bundle(bundle2);
                    Iterator<String> it = bundle3.keySet().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (next == null) {
                            i3 i3Var2 = l4Var2.f18131i;
                            l4.g(i3Var2);
                            i3Var2.f18035f.a("Param name can't be null");
                        } else {
                            k7 k7Var = l4Var2.f18134l;
                            l4.e(k7Var);
                            Object objG = k7Var.g(bundle3.get(next), next);
                            if (objG == null) {
                                i3 i3Var3 = l4Var2.f18131i;
                                l4.g(i3Var3);
                                i3Var3.f18038i.b(l4Var2.f18135m.e(next), "Param value can't be null");
                            } else {
                                k7 k7Var2 = l4Var2.f18134l;
                                l4.e(k7Var2);
                                k7Var2.u(bundle3, next, objG);
                            }
                        }
                        it.remove();
                    }
                    qVar = new q(bundle3);
                }
                f7 f7Var = jVar.f18495b.f17931g;
                d7.D(f7Var);
                zzfs zzfsVarZze = zzft.zze();
                zzfsVarZze.zzl(0L);
                Bundle bundle4 = qVar.f18268a;
                for (String str2 : bundle4.keySet()) {
                    zzfw zzfwVarZze = zzfx.zze();
                    zzfwVarZze.zzj(str2);
                    Object obj2 = bundle4.get(str2);
                    com.google.android.gms.common.internal.l.h(obj2);
                    f7Var.A(zzfwVarZze, obj2);
                    zzfsVarZze.zze(zzfwVarZze);
                }
                byte[] bArrZzbx = ((zzft) zzfsVarZze.zzaD()).zzbx();
                i3 i3Var4 = l4Var2.f18131i;
                l4.g(i3Var4);
                g3 g3Var = i3Var4.f18035f;
                i3Var4.f18043n.c(l4Var2.f18135m.d(str), "Saving default event parameters, appId, data size", Integer.valueOf(bArrZzbx.length));
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str);
                contentValues.put("parameters", bArrZzbx);
                try {
                    if (jVar.v().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        l4.g(i3Var4);
                        g3Var.b(i3.l(str), "Failed to insert default event parameters (got -1). appId");
                        return;
                    }
                    return;
                } catch (SQLiteException e10) {
                    l4.g(i3Var4);
                    g3Var.c(i3.l(str), "Error storing default event parameters. appId", e10);
                    return;
                }
        }
    }

    public /* synthetic */ x3(u4 u4Var, String str, Bundle bundle) {
        this.f18454b = u4Var;
        this.f18455c = str;
        this.d = bundle;
    }
}
