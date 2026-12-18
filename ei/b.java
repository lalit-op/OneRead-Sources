package ei;

import java.util.List;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends i6.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10780c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CompressionMethod f10781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f10788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public EncryptionMethod f10790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f10792p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f10793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<e> f10795s;
    public boolean t;

    public b() {
        super(3);
        this.f10783g = 0L;
        this.f10784h = 0L;
        this.f10785i = 0L;
        this.f10790n = EncryptionMethod.NONE;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            return this.f10788l.equals(((b) obj).f10788l);
        }
        return false;
    }
}
