package yb;

import android.os.Parcel;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import mb.n0;
import wa.u2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends zab implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                break;
            case 4:
            case 6:
                break;
            case 5:
            default:
                return false;
            case 7:
                break;
            case 8:
                l lVar = (l) zac.zaa(parcel, l.CREATOR);
                n0 n0Var = (n0) this;
                n0Var.f14528b.post(new u2(2, n0Var, lVar));
                break;
            case 9:
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
