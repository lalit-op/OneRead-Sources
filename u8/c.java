package u8;

import android.graphics.Point;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.my.target.b0;
import com.my.target.m4;
import com.my.target.n2;
import com.my.target.r2;
import com.my.target.s9;
import java.util.Date;
import ka.z;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements ka.l.a, ia.d.g.a, me.a.InterfaceC0164a, zb.a, com.my.target.l.b, b0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16492c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f16490a = i10;
        this.f16491b = obj;
        this.f16492c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    @Override // ia.d.g.a
    public final ImmutableList a(int i10, e0 e0Var, int[] iArr) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Point point;
        ia.d.c cVar = (ia.d.c) this.f16491b;
        int[] iArr2 = (int[]) this.f16492c;
        Ordering<Integer> ordering = ia.d.d;
        int i17 = iArr2[i10];
        int i18 = cVar.f12562i;
        int i19 = -1;
        if (i18 == Integer.MAX_VALUE || (i13 = cVar.f12563j) == Integer.MAX_VALUE) {
            i11 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        } else {
            int i20 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            for (int i21 = 0; i21 < e0Var.f16567a; i21++) {
                j0 j0Var = e0Var.f16569c[i21];
                int i22 = j0Var.f6188q;
                if (i22 > 0 && (i14 = j0Var.f6189r) > 0) {
                    if (!cVar.f12564k) {
                        i15 = i18;
                        i16 = i13;
                    } else if ((i22 > i14) != (i18 > i13)) {
                        i16 = i18;
                        i15 = i13;
                    } else {
                        i15 = i18;
                        i16 = i13;
                    }
                    int i23 = i22 * i16;
                    int i24 = i14 * i15;
                    if (i23 >= i24) {
                        int i25 = z.f13456a;
                        point = new Point(i15, ((i24 + i22) - 1) / i22);
                    } else {
                        int i26 = z.f13456a;
                        point = new Point(((i23 + i14) - 1) / i14, i16);
                    }
                    int i27 = j0Var.f6188q;
                    int i28 = i27 * i14;
                    if (i27 >= ((int) (point.x * 0.98f)) && i14 >= ((int) (point.y * 0.98f)) && i28 < i20) {
                        i20 = i28;
                    }
                }
            }
            i11 = i20;
        }
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        int i29 = 0;
        while (i29 < e0Var.f16567a) {
            j0 j0Var2 = e0Var.f16569c[i29];
            int i30 = j0Var2.f6188q;
            int i31 = (i30 == i19 || (i12 = j0Var2.f6189r) == i19) ? -1 : i30 * i12;
            aVarBuilder.c(new ia.d.h(i10, e0Var, i29, cVar, iArr[i29], i17, i11 == Integer.MAX_VALUE || (i31 != i19 && i31 <= i11)));
            i29++;
            i19 = -1;
        }
        return aVarBuilder.f();
    }

    @Override // com.my.target.b0.d
    public final void a() {
        ((s9) this.f16491b).e((String) this.f16492c);
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        ((n2) this.f16491b).b((m4) this.f16492c, (r2) oVar, str);
    }

    @Override // me.a.InterfaceC0164a
    public final void d(me.b bVar) {
        me.a.InterfaceC0164a interfaceC0164a = (me.a.InterfaceC0164a) this.f16491b;
        me.a.InterfaceC0164a interfaceC0164a2 = (me.a.InterfaceC0164a) this.f16492c;
        interfaceC0164a.d(bVar);
        interfaceC0164a2.d(bVar);
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        switch (this.f16490a) {
            case 0:
                ((b) obj).g();
                break;
            case 1:
                ((b) obj).R();
                break;
            case 2:
                ((b) obj).S();
                break;
            case 3:
                la.p pVar = (la.p) this.f16492c;
                b bVar = (b) obj;
                bVar.o0();
                int i10 = pVar.f13900a;
                bVar.W();
                break;
            default:
                ((b) obj).l();
                break;
        }
    }

    @Override // zb.a
    public final Object then(zb.g gVar) {
        ConfigFetchHandler configFetchHandler = (ConfigFetchHandler) this.f16491b;
        Date date = (Date) this.f16492c;
        int[] iArr = ConfigFetchHandler.f8530j;
        configFetchHandler.getClass();
        if (gVar.o()) {
            com.google.firebase.remoteconfig.internal.b bVar = configFetchHandler.f8536g;
            synchronized (bVar.f8561b) {
                bVar.f8560a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
            }
        } else {
            Exception excK = gVar.k();
            if (excK != null) {
                boolean z10 = excK instanceof FirebaseRemoteConfigFetchThrottledException;
                com.google.firebase.remoteconfig.internal.b bVar2 = configFetchHandler.f8536g;
                if (z10) {
                    bVar2.g();
                } else {
                    bVar2.f();
                }
            }
        }
        return gVar;
    }
}
