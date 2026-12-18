package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import oa.k;
import oa.l;
import oa.m;
import oa.n;
import oa.q;
import wa.b3;
import wa.e2;
import wa.l1;
import wa.n1;
import wa.n3;
import wa.o1;
import wa.y2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqk extends db.a {
    private final zzbfu zza;
    private final zzbqj zzc;
    private final db.a.AbstractC0099a zzd;
    private final List zzb = new ArrayList();
    private final List zze = new ArrayList();

    public zzbqk(zzbfu zzbfuVar) {
        zzbqj zzbqjVar;
        this.zza = zzbfuVar;
        zzbqh zzbqhVar = null;
        try {
            List listZzu = zzbfuVar.zzu();
            if (listZzu != null) {
                for (Object obj : listZzu) {
                    zzbdx zzbdxVarZzg = obj instanceof IBinder ? zzbdw.zzg((IBinder) obj) : null;
                    if (zzbdxVarZzg != null) {
                        this.zzb.add(new zzbqj(zzbdxVarZzg));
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
                        this.zze.add(new o1(n1VarR));
                    }
                }
            }
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
        try {
            zzbdx zzbdxVarZzk = this.zza.zzk();
            zzbqjVar = zzbdxVarZzk != null ? new zzbqj(zzbdxVarZzk) : null;
        } catch (RemoteException e11) {
            zzbza.zzh("", e11);
        }
        this.zzc = zzbqjVar;
        try {
            if (this.zza.zzi() != null) {
                zzbqhVar = new zzbqh(this.zza.zzi());
            }
        } catch (RemoteException e12) {
            zzbza.zzh("", e12);
        }
        this.zzd = zzbqhVar;
    }

    @Override // db.a
    public final void cancelUnconfirmedClick() {
        try {
            this.zza.zzw();
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to cancelUnconfirmedClick", e4);
        }
    }

    @Override // db.a
    public final void destroy() {
        try {
            this.zza.zzx();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // db.a
    public final void enableCustomClickGesture() {
        try {
            this.zza.zzC();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // db.a
    public final db.a.AbstractC0099a getAdChoicesInfo() {
        return this.zzd;
    }

    @Override // db.a
    public final String getAdvertiser() {
        try {
            return this.zza.zzn();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // db.a
    public final String getBody() {
        try {
            return this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // db.a
    public final String getCallToAction() {
        try {
            return this.zza.zzp();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // db.a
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

    @Override // db.a
    public final String getHeadline() {
        try {
            return this.zza.zzq();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // db.a
    public final db.a.b getIcon() {
        return this.zzc;
    }

    @Override // db.a
    public final List<db.a.b> getImages() {
        return this.zzb;
    }

    @Override // db.a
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

    @Override // db.a
    public final List<m> getMuteThisAdReasons() {
        return this.zze;
    }

    @Override // db.a
    public final String getPrice() {
        try {
            return this.zza.zzs();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // db.a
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

    @Override // db.a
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

    @Override // db.a
    public final String getStore() {
        try {
            return this.zza.zzt();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }

    @Override // db.a
    public final boolean isCustomClickGestureEnabled() {
        try {
            return this.zza.zzG();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }

    @Override // db.a
    public final boolean isCustomMuteThisAdEnabled() {
        try {
            return this.zza.zzH();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }

    @Override // db.a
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

    @Override // db.a
    public final void performClick(Bundle bundle) {
        try {
            this.zza.zzz(bundle);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // db.a
    public final void recordCustomClickGesture() {
        try {
            this.zza.zzA();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // db.a
    public final boolean recordImpression(Bundle bundle) {
        try {
            return this.zza.zzI(bundle);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return false;
        }
    }

    @Override // db.a
    public final void reportTouchEvent(Bundle bundle) {
        try {
            this.zza.zzB(bundle);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // db.a
    public final void setMuteThisAdListener(l lVar) {
        try {
            this.zza.zzD(new l1());
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // db.a
    public final void setOnPaidEventListener(n nVar) {
        try {
            this.zza.zzE(new n3(nVar));
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to setOnPaidEventListener", e4);
        }
    }

    @Override // db.a
    public final void setUnconfirmedClickListener(db.a.d dVar) {
        try {
            this.zza.zzF(new zzbqs(dVar));
        } catch (RemoteException e4) {
            zzbza.zzh("Failed to setUnconfirmedClickListener", e4);
        }
    }

    @Override // db.a
    public final /* bridge */ /* synthetic */ Object zza() {
        try {
            return this.zza.zzm();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
            return null;
        }
    }
}
