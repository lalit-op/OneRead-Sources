package lb;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends nb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f13908c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f13905e = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new l();

    public b() {
        throw null;
    }

    public b(int i10) {
        this(1, i10, null, null);
    }

    public b(int i10, int i11, PendingIntent pendingIntent, String str) {
        this.f13906a = i10;
        this.f13907b = i11;
        this.f13908c = pendingIntent;
        this.d = str;
    }

    public static String s(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return a.j.h("UNKNOWN_ERROR_CODE(", i10, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13907b == bVar.f13907b && com.google.android.gms.common.internal.k.a(this.f13908c, bVar.f13908c) && com.google.android.gms.common.internal.k.a(this.d, bVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13907b), this.f13908c, this.d});
    }

    public final String toString() {
        com.google.android.gms.common.internal.k.a aVar = new com.google.android.gms.common.internal.k.a(this);
        aVar.a(s(this.f13907b), "statusCode");
        aVar.a(this.f13908c, "resolution");
        aVar.a(this.d, "message");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f13906a);
        a.m.I0(parcel, 2, this.f13907b);
        a.m.K0(parcel, 3, this.f13908c, i10);
        a.m.L0(parcel, 4, this.d);
        a.m.T0(parcel, iQ0);
    }

    public b(int i10, PendingIntent pendingIntent) {
        this(1, i10, pendingIntent, null);
    }
}
