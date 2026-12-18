package p5;

import android.net.Uri;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f15201a = new HashSet();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f15202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15203b;

        public a(Uri uri, boolean z10) {
            this.f15202a = uri;
            this.f15203b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15203b == aVar.f15203b && this.f15202a.equals(aVar.f15202a);
        }

        public final int hashCode() {
            return (this.f15202a.hashCode() * 31) + (this.f15203b ? 1 : 0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f15201a.equals(((c) obj).f15201a);
    }

    public final int hashCode() {
        return this.f15201a.hashCode();
    }
}
