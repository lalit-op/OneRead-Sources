package z;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f19618a = 0;

        /* JADX INFO: renamed from: z.b$a$a, reason: collision with other inner class name */
        public static class C0238a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f19619a;

            public C0238a(IBinder iBinder) {
                this.f19619a = iBinder;
            }

            @Override // z.b
            public final boolean G() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeLong(0L);
                    if (!this.f19619a.transact(2, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f19618a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f19619a;
            }

            @Override // z.b
            public final boolean u(q3.a aVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
                    parcelObtain.writeStrongBinder(aVar);
                    if (!this.f19619a.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f19618a;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    boolean G();

    boolean u(q3.a aVar);
}
