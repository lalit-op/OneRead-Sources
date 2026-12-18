package com.google.common.base;

import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f8158a = Charset.forName(CharEncoding.US_ASCII);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f8159b = Charset.forName(CharEncoding.ISO_8859_1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f8160c = Charset.forName("UTF-8");
    public static final Charset d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f8161e;

    static {
        Charset.forName(CharEncoding.UTF_16BE);
        d = Charset.forName(CharEncoding.UTF_16LE);
        f8161e = Charset.forName(CharEncoding.UTF_16);
    }
}
