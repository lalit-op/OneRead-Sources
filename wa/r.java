package wa;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbcf;
import com.google.android.gms.internal.ads.zzbct;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f17766a;

    static {
        x0 v0Var = null;
        try {
            Object objNewInstance = q.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                    v0Var = iInterfaceQueryLocalInterface instanceof x0 ? (x0) iInterfaceQueryLocalInterface : new v0(iBinder);
                }
            } else {
                zzbza.zzj("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            zzbza.zzj("Failed to instantiate ClientApi class.");
        }
        f17766a = v0Var;
    }

    public abstract Object a();

    public abstract Object b(x0 x0Var);

    public abstract Object c();

    public final Object d(Context context, boolean z10) {
        boolean z11;
        Object objC;
        Object objB;
        if (!z10) {
            zzbyt zzbytVar = s.f17771f.f17772a;
            if (!zzbyt.zzt(context, 12451000)) {
                zzbza.zze("Google Play Services is not available.");
                z10 = true;
            }
        }
        boolean z12 = false;
        boolean z13 = !(DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) <= DynamiteModule.d(context, ModuleDescriptor.MODULE_ID, false));
        zzbar.zzc(context);
        if (((Boolean) zzbcf.zza.zze()).booleanValue()) {
            z11 = false;
        } else if (((Boolean) zzbcf.zzb.zze()).booleanValue()) {
            z11 = true;
            z12 = true;
        } else {
            z11 = z10 | z13;
        }
        x0 x0Var = f17766a;
        Object objB2 = null;
        if (z11) {
            if (x0Var != null) {
                try {
                    objB = b(x0Var);
                } catch (RemoteException e4) {
                    zzbza.zzk("Cannot invoke local loader using ClientApi class.", e4);
                    objB = null;
                }
                if (objB == null && !z12) {
                    try {
                        objB2 = c();
                    } catch (RemoteException e10) {
                        zzbza.zzk("Cannot invoke remote loader.", e10);
                    }
                    objB = objB2;
                }
            } else {
                zzbza.zzj("ClientApi class cannot be loaded.");
            }
            objB = null;
            if (objB == null) {
                objB2 = c();
                objB = objB2;
            }
        } else {
            try {
                objC = c();
            } catch (RemoteException e11) {
                zzbza.zzk("Cannot invoke remote loader.", e11);
                objC = null;
            }
            if (objC == null) {
                int iIntValue = ((Long) zzbct.zza.zze()).intValue();
                s sVar = s.f17771f;
                if (sVar.f17775e.nextInt(iIntValue) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    sVar.f17772a.zzo(context, sVar.d.zza, "gmob-apps", bundle, true);
                }
            }
            if (objC == null) {
                if (x0Var != null) {
                    try {
                        objB2 = b(x0Var);
                    } catch (RemoteException e12) {
                        zzbza.zzk("Cannot invoke local loader using ClientApi class.", e12);
                    }
                } else {
                    zzbza.zzj("ClientApi class cannot be loaded.");
                }
                objB = objB2;
            } else {
                objB = objC;
            }
        }
        return objB == null ? a() : objB;
    }
}
