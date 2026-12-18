package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import oa.k;
import oa.l;
import oa.m;
import oa.n;
import oa.q;
import oa.s;
import ra.h;
import wa.b3;
import wa.e2;
import wa.l1;
import wa.n1;
import wa.n3;
import wa.o1;
import wa.y2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfv extends h {
    private final zzbfu zza;
    private final zzbdy zzc;
    private final ra.b zze;
    private final List zzb = new ArrayList();
    private final s zzd = new s();
    private final List zzf = new ArrayList();

    public zzbfv(zzbfu zzbfuVar) {
        zzbdy zzbdyVar;
        zzbdx zzbdvVar;
        IBinder iBinder;
        this.zza = zzbfuVar;
        zzbdq zzbdqVar = null;
        try {
            List listZzu = zzbfuVar.zzu();
            if (listZzu != null) {
                for (Object obj : listZzu) {
                    if (!(obj instanceof IBinder) || (iBinder = (IBinder) obj) == null) {
                        zzbdvVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzbdvVar = iInterfaceQueryLocalInterface instanceof zzbdx ? (zzbdx) iInterfaceQueryLocalInterface : new zzbdv(iBinder);
                    }
                    if (zzbdvVar != null) {
                        this.zzb.add(new zzbdy(zzbdvVar));
                    }
                }
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        try {
            List listZzv = this.zza.zzv();
            if (listZzv != null) {
                for (Object obj2 : listZzv) {
                    n1 n1VarR = obj2 instanceof IBinder ? y2.r((IBinder) obj2) : null;
                    if (n1VarR != null) {
                        this.zzf.add(new o1(n1VarR));
                    }
                }
            }
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
        try {
            zzbdx zzbdxVarZzk = this.zza.zzk();
            zzbdyVar = zzbdxVarZzk != null ? new zzbdy(zzbdxVarZzk) : null;
        } catch (RemoteException e11) {
            zzbza.zzh("", e11);
        }
        this.zzc = zzbdyVar;
        try {
            if (this.zza.zzi() != null) {
                zzbdqVar = new zzbdq(this.zza.zzi());
            }
        } catch (RemoteException e12) {
            zzbza.zzh("", e12);
        }
        this.zze = zzbdqVar;
    }

    @Override // ra.h
    public final void cancelUnconfirmedClick() {
        try {
            this.zza.zzw();
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to cancelUnconfirmedClick", e4);
        }
    }

    @Override // ra.h
    public final void destroy() {
        try {
            this.zza.zzx();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ra.h
    public final void enableCustomClickGesture() {
        try {
            this.zza.zzC();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ra.h
    public final ra.b getAdChoicesInfo() {
        return this.zze;
    }

    @Override // ra.h
    public final String getAdvertiser() {
        try {
            return this.zza.zzn();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final String getBody() {
        try {
            return this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final String getCallToAction() {
        try {
            return this.zza.zzp();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final Bundle getExtras() {
        try {
            Bundle bundleZzf = this.zza.zzf();
            if (bundleZzf != null) {
                return bundleZzf;
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        return new Bundle();
    }

    @Override // ra.h
    public final String getHeadline() {
        try {
            return this.zza.zzq();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final ra.c getIcon() {
        return this.zzc;
    }

    @Override // ra.h
    public final List<ra.c> getImages() {
        return this.zzb;
    }

    @Override // ra.h
    public final k getMediaContent() {
        try {
            if (this.zza.zzj() != null) {
                return new b3(this.zza.zzj(), null);
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        return null;
    }

    @Override // ra.h
    public final String getMediationAdapterClassName() {
        try {
            return this.zza.zzr();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final List<m> getMuteThisAdReasons() {
        return this.zzf;
    }

    @Override // ra.h
    public final String getPrice() {
        try {
            return this.zza.zzs();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final q getResponseInfo() {
        e2 e2VarZzg;
        try {
            e2VarZzg = this.zza.zzg();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            e2VarZzg = null;
        }
        if (e2VarZzg != null) {
            return new q(e2VarZzg);
        }
        return null;
    }

    @Override // ra.h
    public final Double getStarRating() {
        try {
            double dZze = this.zza.zze();
            if (dZze == -1.0d) {
                return null;
            }
            return Double.valueOf(dZze);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final String getStore() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // ra.h
    public final s getVideoController() {
        try {
            if (this.zza.zzh() != null) {
                this.zzd.b(this.zza.zzh());
            }
        } catch (RemoteException e4) {
            zzbza.zzh("Exception occurred while getting video controller", e4);
        }
        return this.zzd;
    }

    @Override // ra.h
    public final boolean isCustomClickGestureEnabled() {
        try {
            return this.zza.zzG();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }

    @Override // ra.h
    public final boolean isCustomMuteThisAdEnabled() {
        try {
            return this.zza.zzH();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }

    @Override // ra.h
    public final void muteThisAd(m mVar) {
        try {
            try {
                if (this.zza.zzH()) {
                    if (mVar == null) {
                        this.zza.zzy(null);
                        return;
                    } else if (mVar instanceof o1) {
                        this.zza.zzy(((o1) mVar).f17736b);
                        return;
                    } else {
                        zzbza.zzg("Use mute reason from UnifiedNativeAd.getMuteThisAdReasons() or null");
                        return;
                    }
                }
            } catch (RemoteException e4) {
                zzbza.zzh("", e4);
            }
            zzbza.zzg("Ad is not custom mute enabled");
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
    }

    @Override // ra.h
    public final void performClick(Bundle bundle) {
        try {
            this.zza.zzz(bundle);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ra.h
    public final void recordCustomClickGesture() {
        try {
            this.zza.zzA();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ra.h
    public final boolean recordImpression(Bundle bundle) {
        try {
            return this.zza.zzI(bundle);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }

    @Override // ra.h
    public final void reportTouchEvent(Bundle bundle) {
        try {
            this.zza.zzB(bundle);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ra.h
    public final void setMuteThisAdListener(l lVar) {
        try {
            this.zza.zzD(new l1());
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ra.h
    public final void setOnPaidEventListener(n nVar) {
        try {
            this.zza.zzE(new n3(nVar));
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to setOnPaidEventListener", e4);
        }
    }

    @Override // ra.h
    public final void setUnconfirmedClickListener(h.b bVar) {
        try {
            this.zza.zzF(new zzbgg(bVar));
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to setUnconfirmedClickListener", e4);
        }
    }

    @Override // ra.h
    public final Object zza() {
        try {
            sb.a aVarZzl = this.zza.zzl();
            if (aVarZzl != null) {
                return sb.b.I(aVarZzl);
            }
            return null;
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }
}
