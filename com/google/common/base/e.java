package com.google.common.base;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static boolean a(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
