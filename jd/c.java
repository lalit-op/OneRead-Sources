package jd;

import android.os.Bundle;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.measurement.zzja;
import com.google.android.gms.internal.measurement.zzjb;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f13166c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vb.a f13167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f13168b;

    public c(vb.a aVar) {
        l.h(aVar);
        this.f13167a = aVar;
        this.f13168b = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    @Override // jd.a
    public final void a(a.b bVar) {
        Throwable th2;
        ObjectInputStream objectInputStream;
        ObjectOutputStream objectOutputStream;
        zzjb zzjbVar = kd.a.f13469a;
        String str = bVar.f13152a;
        if (str == null || str.isEmpty()) {
            return;
        }
        Object obj = bVar.f13154c;
        if (obj != null) {
            Object obj2 = null;
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream.writeObject(obj);
                        objectOutputStream.flush();
                        objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                        try {
                            Object object = objectInputStream.readObject();
                            objectOutputStream.close();
                            objectInputStream.close();
                            obj2 = object;
                            if (obj2 == null) {
                                return;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (objectOutputStream != null) {
                                objectOutputStream.close();
                            }
                            if (objectInputStream == null) {
                                throw th2;
                            }
                            objectInputStream.close();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        objectInputStream = null;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    objectInputStream = null;
                    objectOutputStream = null;
                }
            } catch (IOException | ClassNotFoundException unused) {
            }
        }
        boolean z10 = true;
        if (!kd.a.f13471c.contains(str)) {
            String str2 = bVar.f13153b;
            if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
                if (!str.equals("fcm") && !str.equals("frc")) {
                    z10 = false;
                    break;
                }
            } else if ("_ln".equals(str2)) {
                if (!str.equals("fcm") && !str.equals("fiam")) {
                    z10 = false;
                    break;
                }
            } else {
                if (kd.a.f13472e.contains(str2)) {
                    z10 = false;
                    break;
                }
                zzja zzjaVar = kd.a.f13473f;
                int size = zzjaVar.size();
                int i10 = 0;
                while (i10 < size) {
                    boolean zMatches = str2.matches((String) zzjaVar.get(i10));
                    i10++;
                    if (zMatches) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10) {
                String str3 = bVar.f13161k;
                if (str3 != null) {
                    if (!kd.a.b(bVar.f13162l, str3)) {
                        return;
                    }
                    if (!kd.a.a(bVar.f13162l, str, bVar.f13161k)) {
                        return;
                    }
                }
                String str4 = bVar.f13158h;
                if (str4 != null) {
                    if (!kd.a.b(bVar.f13159i, str4)) {
                        return;
                    }
                    if (!kd.a.a(bVar.f13159i, str, bVar.f13158h)) {
                        return;
                    }
                }
                String str5 = bVar.f13156f;
                if (str5 != null) {
                    if (!kd.a.b(bVar.f13157g, str5)) {
                        return;
                    }
                    if (!kd.a.a(bVar.f13157g, str, bVar.f13156f)) {
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                String str6 = bVar.f13152a;
                if (str6 != null) {
                    bundle.putString("origin", str6);
                }
                String str7 = bVar.f13153b;
                if (str7 != null) {
                    bundle.putString("name", str7);
                }
                Object obj3 = bVar.f13154c;
                if (obj3 != null) {
                    a0.a.U(bundle, obj3);
                }
                String str8 = bVar.d;
                if (str8 != null) {
                    bundle.putString("trigger_event_name", str8);
                }
                bundle.putLong("trigger_timeout", bVar.f13155e);
                String str9 = bVar.f13156f;
                if (str9 != null) {
                    bundle.putString("timed_out_event_name", str9);
                }
                Bundle bundle2 = bVar.f13157g;
                if (bundle2 != null) {
                    bundle.putBundle("timed_out_event_params", bundle2);
                }
                String str10 = bVar.f13158h;
                if (str10 != null) {
                    bundle.putString("triggered_event_name", str10);
                }
                Bundle bundle3 = bVar.f13159i;
                if (bundle3 != null) {
                    bundle.putBundle("triggered_event_params", bundle3);
                }
                bundle.putLong("time_to_live", bVar.f13160j);
                String str11 = bVar.f13161k;
                if (str11 != null) {
                    bundle.putString("expired_event_name", str11);
                }
                Bundle bundle4 = bVar.f13162l;
                if (bundle4 != null) {
                    bundle.putBundle("expired_event_params", bundle4);
                }
                bundle.putLong("creation_timestamp", bVar.f13163m);
                bundle.putBoolean("active", bVar.f13164n);
                bundle.putLong("triggered_timestamp", bVar.f13165o);
                this.f13167a.f17181a.zzE(bundle);
            }
        }
    }

    @Override // jd.a
    public final Map<String, Object> b(boolean z10) {
        return this.f13167a.f17181a.zzr(null, null, z10);
    }

    @Override // jd.a
    public final void c(Bundle bundle, String str, String str2) {
        if ((!kd.a.f13471c.contains(str)) && kd.a.b(bundle, str2) && kd.a.a(bundle, str, str2)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f13167a.f17181a.zzz(str, str2, bundle);
        }
    }

    @Override // jd.a
    public final int d(String str) {
        return this.f13167a.f17181a.zza(str);
    }

    @Override // jd.a
    public final void e(String str) {
        this.f13167a.f17181a.zzw(str, null, null);
    }

    @Override // jd.a
    public final b f(String str, sd.b bVar) {
        Object eVar;
        if (!(!kd.a.f13471c.contains(str))) {
            return null;
        }
        boolean zIsEmpty = str.isEmpty();
        ConcurrentHashMap concurrentHashMap = this.f13168b;
        if ((zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) ? false : true) {
            return null;
        }
        boolean zEquals = "fiam".equals(str);
        vb.a aVar = this.f13167a;
        if (zEquals) {
            eVar = new kd.c(aVar, bVar);
        } else {
            eVar = "clx".equals(str) ? new kd.e(aVar, bVar) : null;
        }
        if (eVar == null) {
            return null;
        }
        concurrentHashMap.put(str, eVar);
        return new b();
    }

    @Override // jd.a
    public final ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f13167a.f17181a.zzq(str, "")) {
            zzjb zzjbVar = kd.a.f13469a;
            l.h(bundle);
            a.b bVar = new a.b();
            String str2 = (String) a0.a.S(bundle, "origin", String.class, null);
            l.h(str2);
            bVar.f13152a = str2;
            String str3 = (String) a0.a.S(bundle, "name", String.class, null);
            l.h(str3);
            bVar.f13153b = str3;
            bVar.f13154c = a0.a.S(bundle, "value", Object.class, null);
            bVar.d = (String) a0.a.S(bundle, "trigger_event_name", String.class, null);
            bVar.f13155e = ((Long) a0.a.S(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            bVar.f13156f = (String) a0.a.S(bundle, "timed_out_event_name", String.class, null);
            bVar.f13157g = (Bundle) a0.a.S(bundle, "timed_out_event_params", Bundle.class, null);
            bVar.f13158h = (String) a0.a.S(bundle, "triggered_event_name", String.class, null);
            bVar.f13159i = (Bundle) a0.a.S(bundle, "triggered_event_params", Bundle.class, null);
            bVar.f13160j = ((Long) a0.a.S(bundle, "time_to_live", Long.class, 0L)).longValue();
            bVar.f13161k = (String) a0.a.S(bundle, "expired_event_name", String.class, null);
            bVar.f13162l = (Bundle) a0.a.S(bundle, "expired_event_params", Bundle.class, null);
            bVar.f13164n = ((Boolean) a0.a.S(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            bVar.f13163m = ((Long) a0.a.S(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            bVar.f13165o = ((Long) a0.a.S(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(bVar);
        }
        return arrayList;
    }
}
