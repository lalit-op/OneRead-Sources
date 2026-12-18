package com.google.android.exoplayer2.upstream;

import alldocumentreader.office.viewer.filereader.utils.d;
import ja.j;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    public final String responseMessage;

    public HttpDataSource$InvalidResponseCodeException(int i10, String str, IOException iOException, Map<String, List<String>> map, j jVar, byte[] bArr) {
        super(d.a(26, "Response code: ", i10), iOException, jVar, 2004, 1);
        this.responseCode = i10;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i10, String str, Map<String, List<String>> map, j jVar) {
        this(i10, str, null, map, jVar, z.f13460f);
    }

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i10, Map<String, List<String>> map, j jVar) {
        this(i10, null, null, map, jVar, z.f13460f);
    }
}
