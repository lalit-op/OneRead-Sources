package oa;

import com.google.android.gms.internal.ads.zzbza;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f15057e = Arrays.asList("MA", "T", "PG", "G");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f15060c;
    public final List d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15061a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15062b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f15063c = null;
        public final ArrayList d = new ArrayList();

        public final void a(@Nullable String str) {
            if (str == null || "".equals(str)) {
                str = null;
            } else if (!"G".equals(str) && !"PG".equals(str) && !"T".equals(str) && !"MA".equals(str)) {
                zzbza.zzj("Invalid value passed to setMaxAdContentRating: ".concat(str));
                return;
            }
            this.f15063c = str;
        }

        public final void b(int i10) {
            if (i10 == -1 || i10 == 0 || i10 == 1) {
                this.f15061a = i10;
                return;
            }
            zzbza.zzj("Invalid value passed to setTagForChildDirectedTreatment: " + i10);
        }
    }

    public /* synthetic */ p(int i10, int i11, String str, ArrayList arrayList) {
        this.f15058a = i10;
        this.f15059b = i11;
        this.f15060c = str;
        this.d = arrayList;
    }
}
