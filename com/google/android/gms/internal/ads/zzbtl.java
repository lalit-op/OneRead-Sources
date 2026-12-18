package com.google.android.gms.internal.ads;

import a.m;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import qb.g;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtl extends nb.a {
    public static final Parcelable.Creator<zzbtl> CREATOR = new zzbtm();
    ParcelFileDescriptor zza;
    private Parcelable zzb = null;
    private boolean zzc = true;

    public zzbtl(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        final ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        if (this.zza == null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                this.zzb.writeToParcel(parcelObtain, 0);
                final byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                ParcelFileDescriptor parcelFileDescriptor = null;
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                    autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
                    try {
                        zzbzn.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtk
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                OutputStream outputStream = autoCloseOutputStream;
                                byte[] bArr = bArrMarshall;
                                Parcelable.Creator<zzbtl> creator = zzbtl.CREATOR;
                                DataOutputStream dataOutputStream = null;
                                try {
                                    try {
                                        DataOutputStream dataOutputStream2 = new DataOutputStream(outputStream);
                                        try {
                                            dataOutputStream2.writeInt(bArr.length);
                                            dataOutputStream2.write(bArr);
                                            g.a(dataOutputStream2);
                                        } catch (IOException e4) {
                                            e = e4;
                                            dataOutputStream = dataOutputStream2;
                                            zzbza.zzh("Error transporting the ad response", e);
                                            q.B.f17163g.zzu(e, "LargeParcelTeleporter.pipeData.1");
                                            if (dataOutputStream == null) {
                                                g.a(outputStream);
                                            } else {
                                                g.a(dataOutputStream);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            dataOutputStream = dataOutputStream2;
                                            if (dataOutputStream == null) {
                                                g.a(outputStream);
                                            } else {
                                                g.a(dataOutputStream);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                }
                            }
                        });
                        parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
                    } catch (IOException e4) {
                        e = e4;
                        zzbza.zzh("Error transporting the ad response", e);
                        q.B.f17163g.zzu(e, "LargeParcelTeleporter.pipeData.2");
                        g.a(autoCloseOutputStream);
                    }
                } catch (IOException e10) {
                    e = e10;
                    autoCloseOutputStream = null;
                }
                this.zza = parcelFileDescriptor;
            } catch (Throwable th2) {
                parcelObtain.recycle();
                throw th2;
            }
        }
        int iQ0 = m.Q0(parcel, 20293);
        m.K0(parcel, 2, this.zza, i10);
        m.T0(parcel, iQ0);
    }

    public final nb.b zza(Parcelable.Creator creator) {
        if (this.zzc) {
            if (this.zza == null) {
                zzbza.zzg("File descriptor is empty, returning null.");
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zza));
            try {
                try {
                    int i10 = dataInputStream.readInt();
                    byte[] bArr = new byte[i10];
                    dataInputStream.readFully(bArr, 0, i10);
                    g.a(dataInputStream);
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.unmarshall(bArr, 0, i10);
                        parcelObtain.setDataPosition(0);
                        this.zzb = (Parcelable) creator.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        this.zzc = false;
                    } catch (Throwable th2) {
                        parcelObtain.recycle();
                        throw th2;
                    }
                } catch (IOException e4) {
                    zzbza.zzh("Could not read from parcel file descriptor", e4);
                    g.a(dataInputStream);
                    return null;
                }
            } catch (Throwable th3) {
                g.a(dataInputStream);
                throw th3;
            }
        }
        return (nb.b) this.zzb;
    }
}
