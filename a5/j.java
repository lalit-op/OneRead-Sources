package a5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface j extends IInterface {

    public static abstract class a extends Binder implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f126a = 0;

        /* JADX INFO: renamed from: a5.j$a$a, reason: collision with other inner class name */
        public static class C0000a implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f127a;

            public C0000a(IBinder iBinder) {
                this.f127a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f127a;
            }

            @Override // a5.j
            public final void d(String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    parcelObtain.writeStringArray(strArr);
                    if (!this.f127a.transact(1, parcelObtain, null, 1)) {
                        int i10 = a.f126a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    void d(String[] strArr);
}
