package wb;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzfx;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzft f18279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f18280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18281c;
    public final /* synthetic */ b d;

    public /* synthetic */ q7(b bVar) {
        this.d = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b4  */
    public final zzft a(zzft zzftVar, String str) throws Throwable {
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        String strZzh = zzftVar.zzh();
        List listZzi = zzftVar.zzi();
        b bVar = this.d;
        bVar.f18495b.K();
        Long l10 = (Long) f7.h(zzftVar, "_eid");
        if (l10 != null) {
            boolean zEquals = strZzh.equals("_ep");
            l4 l4Var = bVar.f18367a;
            d7 d7Var = bVar.f18495b;
            if (zEquals) {
                d7Var.K();
                String str2 = (String) f7.h(zzftVar, "_en");
                Cursor cursor = null;
                if (TextUtils.isEmpty(str2)) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18036g.b(l10, "Extra parameter without an event name. eventId");
                    return null;
                }
                if (this.f18279a == null || this.f18280b == null || l10.longValue() != this.f18280b.longValue()) {
                    j jVar = d7Var.f17928c;
                    d7.D(jVar);
                    l4 l4Var2 = jVar.f18367a;
                    jVar.b();
                    jVar.c();
                    try {
                        try {
                            cursorRawQuery = jVar.v().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l10.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((zzft) ((zzfs) f7.u(zzft.zze(), cursorRawQuery.getBlob(0))).zzaD(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e4) {
                                        i3 i3Var2 = l4Var2.f18131i;
                                        l4.g(i3Var2);
                                        i3Var2.f18035f.d("Failed to merge main event. appId, eventId", i3.l(str), l10, e4);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                                        i3 i3Var3 = l4Var.f18131i;
                                        l4.g(i3Var3);
                                        i3Var3.f18036g.c(str2, "Extra parameter without existing main event. eventName, eventId", l10);
                                        return null;
                                    }
                                    this.f18279a = (zzft) obj;
                                    this.f18281c = ((Long) pairCreate.second).longValue();
                                    d7Var.K();
                                    this.f18280b = (Long) f7.h(this.f18279a, "_eid");
                                } else {
                                    i3 i3Var4 = l4Var2.f18131i;
                                    l4.g(i3Var4);
                                    i3Var4.f18043n.a("Main event not found");
                                }
                            } catch (SQLiteException e10) {
                                e = e10;
                                i3 i3Var5 = l4Var2.f18131i;
                                l4.g(i3Var5);
                                i3Var5.f18035f.b(e, "Error selecting main event");
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                i3 i3Var6 = l4Var.f18131i;
                                l4.g(i3Var6);
                                i3Var6.f18036g.c(str2, "Extra parameter without existing main event. eventName, eventId", l10);
                                return null;
                            }
                        } catch (SQLiteException e11) {
                            e = e11;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = null;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                        cursorRawQuery.close();
                        pairCreate = null;
                        if (pairCreate != null) {
                        }
                        i3 i3Var7 = l4Var.f18131i;
                        l4.g(i3Var7);
                        i3Var7.f18036g.c(str2, "Extra parameter without existing main event. eventName, eventId", l10);
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                long j10 = this.f18281c - 1;
                this.f18281c = j10;
                if (j10 <= 0) {
                    j jVar2 = d7Var.f17928c;
                    d7.D(jVar2);
                    jVar2.b();
                    l4 l4Var3 = jVar2.f18367a;
                    i3 i3Var8 = l4Var3.f18131i;
                    l4.g(i3Var8);
                    i3Var8.f18043n.b(str, "Clearing complex main event info. appId");
                    try {
                        jVar2.v().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e12) {
                        i3 i3Var9 = l4Var3.f18131i;
                        l4.g(i3Var9);
                        i3Var9.f18035f.b(e12, "Error clearing complex main event");
                    }
                } else {
                    j jVar3 = d7Var.f17928c;
                    d7.D(jVar3);
                    jVar3.l(str, l10, this.f18281c, this.f18279a);
                }
                ArrayList arrayList = new ArrayList();
                for (zzfx zzfxVar : this.f18279a.zzi()) {
                    d7Var.K();
                    if (f7.g(zzftVar, zzfxVar.zzg()) == null) {
                        arrayList.add(zzfxVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    i3 i3Var10 = l4Var.f18131i;
                    l4.g(i3Var10);
                    i3Var10.f18036g.b(str2, "No unique parameters in main event. eventName");
                } else {
                    arrayList.addAll(listZzi);
                    listZzi = arrayList;
                }
                strZzh = str2;
            } else {
                this.f18280b = l10;
                this.f18279a = zzftVar;
                d7Var.K();
                Serializable serializableH = f7.h(zzftVar, "_epc");
                long jLongValue = ((Long) (serializableH != null ? serializableH : 0L)).longValue();
                this.f18281c = jLongValue;
                if (jLongValue <= 0) {
                    i3 i3Var11 = l4Var.f18131i;
                    l4.g(i3Var11);
                    i3Var11.f18036g.b(strZzh, "Complex event with zero extra param count. eventName");
                } else {
                    j jVar4 = d7Var.f17928c;
                    d7.D(jVar4);
                    jVar4.l(str, l10, this.f18281c, zzftVar);
                }
            }
        }
        zzfs zzfsVar = (zzfs) zzftVar.zzbB();
        zzfsVar.zzi(strZzh);
        zzfsVar.zzg();
        zzfsVar.zzd(listZzi);
        return (zzft) zzfsVar.zzaD();
    }
}
