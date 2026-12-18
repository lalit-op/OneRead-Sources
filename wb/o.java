package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18227c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f18231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f18232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f18233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f18234k;

    public o(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        com.google.android.gms.common.internal.l.b(j10 >= 0);
        com.google.android.gms.common.internal.l.b(j11 >= 0);
        com.google.android.gms.common.internal.l.b(j12 >= 0);
        com.google.android.gms.common.internal.l.b(j14 >= 0);
        this.f18225a = str;
        this.f18226b = str2;
        this.f18227c = j10;
        this.d = j11;
        this.f18228e = j12;
        this.f18229f = j13;
        this.f18230g = j14;
        this.f18231h = l10;
        this.f18232i = l11;
        this.f18233j = l12;
        this.f18234k = bool;
    }

    public final o a(Long l10, Long l11, Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
        }
        return new o(this.f18225a, this.f18226b, this.f18227c, this.d, this.f18228e, this.f18229f, this.f18230g, this.f18231h, l10, l11, bool);
    }

    public final o b(long j10, long j11) {
        return new o(this.f18225a, this.f18226b, this.f18227c, this.d, this.f18228e, this.f18229f, j10, Long.valueOf(j11), this.f18232i, this.f18233j, this.f18234k);
    }
}
