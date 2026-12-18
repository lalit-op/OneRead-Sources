package h9;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface d0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f11920b;

        public a(String str, byte[] bArr) {
            this.f11919a = str;
            this.f11920b = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<a> f11922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f11923c;

        public b(int i10, String str, ArrayList arrayList, byte[] bArr) {
            this.f11921a = str;
            this.f11922b = arrayList == null ? Collections.emptyList() : Collections.unmodifiableList(arrayList);
            this.f11923c = bArr;
        }
    }

    public interface c {
        d0 a(int i10, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11926c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f11927e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        public d(int i10, int i11, int i12) {
            String string;
            if (i10 != Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(i10);
                sb2.append(PackagingURIHelper.FORWARD_SLASH_STRING);
                string = sb2.toString();
            } else {
                string = "";
            }
            this.f11924a = string;
            this.f11925b = i11;
            this.f11926c = i12;
            this.d = Integer.MIN_VALUE;
            this.f11927e = "";
        }

        public final void a() {
            int i10 = this.d;
            int i11 = i10 == Integer.MIN_VALUE ? this.f11925b : i10 + this.f11926c;
            this.d = i11;
            String str = this.f11924a;
            this.f11927e = alldocumentreader.office.viewer.filereader.utils.d.a(a.j.f(str, 11), str, i11);
        }

        public final void b() {
            if (this.d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }

    void a();

    void b(ka.w wVar, y8.j jVar, d dVar);

    void c(int i10, ka.q qVar);
}
