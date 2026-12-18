package com.google.common.base;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f8163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f8164c;

        /* JADX INFO: renamed from: com.google.common.base.d$a$a, reason: collision with other inner class name */
        public static final class C0087a extends b {
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @CheckForNull
            public String f8165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @CheckForNull
            public Object f8166b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @CheckForNull
            public b f8167c;
        }

        public a(String str) {
            b bVar = new b();
            this.f8163b = bVar;
            this.f8164c = bVar;
            this.f8162a = str;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f8162a);
            sb2.append('{');
            b bVar = this.f8163b.f8167c;
            String str = "";
            while (bVar != null) {
                Object obj = bVar.f8166b;
                boolean z10 = bVar instanceof C0087a;
                sb2.append(str);
                String str2 = bVar.f8165a;
                if (str2 != null) {
                    sb2.append(str2);
                    sb2.append('=');
                }
                if (obj == null || !obj.getClass().isArray()) {
                    sb2.append(obj);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                bVar = bVar.f8167c;
                str = ", ";
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static <T> T a(@CheckForNull T t, T t10) {
        if (t != null) {
            return t;
        }
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
