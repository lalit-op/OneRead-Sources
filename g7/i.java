package g7;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<h>> f11500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map<String, String> f11501c;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Map<String, List<h>> f11502b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, List<h>> f11503a = f11502b;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb2 = new StringBuilder(property.length());
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = property.charAt(i10);
                    if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                        cCharAt = '?';
                    }
                    sb2.append(cCharAt);
                }
                property = sb2.toString();
            }
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                map.put("User-Agent", Collections.singletonList(new b(property)));
            }
            f11502b = Collections.unmodifiableMap(map);
        }
    }

    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11504a;

        public b(String str) {
            this.f11504a = str;
        }

        @Override // g7.h
        public final String a() {
            return this.f11504a;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f11504a.equals(((b) obj).f11504a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f11504a.hashCode();
        }

        public final String toString() {
            return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("StringHeaderFactory{value='"), this.f11504a, "'}");
        }
    }

    public i(Map<String, List<h>> map) {
        this.f11500b = Collections.unmodifiableMap(map);
    }

    @Override // g7.g
    public final Map<String, String> a() {
        if (this.f11501c == null) {
            synchronized (this) {
                if (this.f11501c == null) {
                    this.f11501c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f11501c;
    }

    public final HashMap b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<h>> entry : this.f11500b.entrySet()) {
            List<h> value = entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = value.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strA = value.get(i10).a();
                if (!TextUtils.isEmpty(strA)) {
                    sb2.append(strA);
                    if (i10 != value.size() - 1) {
                        sb2.append(',');
                    }
                }
            }
            String string = sb2.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f11500b.equals(((i) obj).f11500b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11500b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f11500b + '}';
    }
}
