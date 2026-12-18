package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import l5.a;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object objL = remoteActionCompat.f3550a;
        if (aVar.h(1)) {
            objL = aVar.l();
        }
        remoteActionCompat.f3550a = (IconCompat) objL;
        CharSequence charSequenceG = remoteActionCompat.f3551b;
        if (aVar.h(2)) {
            charSequenceG = aVar.g();
        }
        remoteActionCompat.f3551b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.f3552c;
        if (aVar.h(3)) {
            charSequenceG2 = aVar.g();
        }
        remoteActionCompat.f3552c = charSequenceG2;
        Parcelable parcelableJ = remoteActionCompat.d;
        if (aVar.h(4)) {
            parcelableJ = aVar.j();
        }
        remoteActionCompat.d = (PendingIntent) parcelableJ;
        boolean zE = remoteActionCompat.f3553e;
        if (aVar.h(5)) {
            zE = aVar.e();
        }
        remoteActionCompat.f3553e = zE;
        boolean zE2 = remoteActionCompat.f3554f;
        if (aVar.h(6)) {
            zE2 = aVar.e();
        }
        remoteActionCompat.f3554f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f3550a;
        aVar.m(1);
        aVar.t(iconCompat);
        CharSequence charSequence = remoteActionCompat.f3551b;
        aVar.m(2);
        aVar.p(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f3552c;
        aVar.m(3);
        aVar.p(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.d;
        aVar.m(4);
        aVar.r(pendingIntent);
        boolean z10 = remoteActionCompat.f3553e;
        aVar.m(5);
        aVar.n(z10);
        boolean z11 = remoteActionCompat.f3554f;
        aVar.m(6);
        aVar.n(z11);
    }
}
