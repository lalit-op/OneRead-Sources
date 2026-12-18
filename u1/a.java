package u1;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f16386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f16387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16388c;

    public final void a(String str) {
        byte b10;
        if (str.equalsIgnoreCase("emf")) {
            b10 = 2;
        } else if (str.equalsIgnoreCase("wmf")) {
            b10 = 3;
        } else if (str.equalsIgnoreCase("pict")) {
            b10 = 4;
        } else if (str.equalsIgnoreCase(ContentTypes.EXTENSION_JPG_2)) {
            b10 = 5;
        } else if (str.equalsIgnoreCase(ContentTypes.EXTENSION_PNG)) {
            b10 = 6;
        } else if (str.equalsIgnoreCase("dib")) {
            b10 = 7;
        } else if (!str.equalsIgnoreCase(ContentTypes.EXTENSION_GIF)) {
            return;
        } else {
            b10 = 8;
        }
        this.f16386a = b10;
    }
}
