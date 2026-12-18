package androidx.appcompat.widget.wps.fc.openxml4j.opc;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidFormatException;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidOperationException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class PackagingURIHelper {
    public static final PackagePartName CORE_PROPERTIES_PART_NAME;
    public static final URI CORE_PROPERTIES_URI;
    public static final char FORWARD_SLASH_CHAR = '/';
    public static final String FORWARD_SLASH_STRING = "/";
    public static final String PACKAGE_CORE_PROPERTIES_NAME = "core.xml";
    public static final String PACKAGE_PROPERTIES_SEGMENT_NAME = "docProps";
    public static final PackagePartName PACKAGE_RELATIONSHIPS_ROOT_PART_NAME;
    public static final URI PACKAGE_RELATIONSHIPS_ROOT_URI;
    public static final PackagePartName PACKAGE_ROOT_PART_NAME;
    public static final URI PACKAGE_ROOT_URI;
    public static final String RELATIONSHIP_PART_EXTENSION_NAME = ".rels";
    public static final String RELATIONSHIP_PART_SEGMENT_NAME = "_rels";
    private static final char[] hexDigits;
    private static URI packageRootUri;

    static {
        URI uri;
        URI uri2;
        URI uri3;
        PackagePartName packagePartNameCreatePartName;
        PackagePartName packagePartNameCreatePartName2;
        PackagePartName packagePartName = null;
        try {
            uri = new URI(FORWARD_SLASH_STRING);
            try {
                uri2 = new URI("/_rels/.rels");
                try {
                    packageRootUri = new URI(FORWARD_SLASH_STRING);
                    uri3 = new URI('/' + PACKAGE_PROPERTIES_SEGMENT_NAME + '/' + PACKAGE_CORE_PROPERTIES_NAME);
                } catch (URISyntaxException unused) {
                    uri3 = null;
                }
            } catch (URISyntaxException unused2) {
                uri2 = null;
            }
        } catch (URISyntaxException unused3) {
            uri = null;
            uri2 = null;
        }
        PACKAGE_ROOT_URI = uri;
        PACKAGE_RELATIONSHIPS_ROOT_URI = uri2;
        CORE_PROPERTIES_URI = uri3;
        try {
            packagePartNameCreatePartName2 = createPartName(uri2);
            try {
                packagePartNameCreatePartName = createPartName(uri3);
                try {
                    packagePartName = new PackagePartName(uri, false);
                } catch (InvalidFormatException unused4) {
                }
            } catch (InvalidFormatException unused5) {
                packagePartNameCreatePartName = null;
            }
        } catch (InvalidFormatException unused6) {
            packagePartNameCreatePartName = null;
            packagePartNameCreatePartName2 = null;
        }
        PACKAGE_RELATIONSHIPS_ROOT_PART_NAME = packagePartNameCreatePartName2;
        CORE_PROPERTIES_PART_NAME = packagePartNameCreatePartName;
        PACKAGE_ROOT_PART_NAME = packagePartName;
        hexDigits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
    /* JADX WARN: Code duplicated, block: B:9:0x0046  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007a, code lost:
    
        if (r4.startsWith("" + r2) == false) goto L15;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0058, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x006a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:7:0x0034, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0046, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String combine(java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            char r2 = androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper.FORWARD_SLASH_CHAR
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r3.endsWith(r0)
            if (r0 != 0) goto L34
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r4.startsWith(r0)
            if (r0 != 0) goto L34
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            r0.append(r2)
            goto L80
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r3.endsWith(r0)
            if (r0 != 0) goto L58
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r4.startsWith(r0)
            if (r0 != 0) goto L7c
        L58:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r3.endsWith(r0)
            if (r0 == 0) goto L88
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = r4.startsWith(r0)
            if (r0 != 0) goto L88
        L7c:
            java.lang.StringBuilder r0 = a.a.h(r3)
        L80:
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            return r3
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper.combine(java.lang.String, java.lang.String):java.lang.String");
    }

    public static URI combine(URI uri, URI uri2) {
        try {
            return new URI(combine(uri.getPath(), uri2.getPath()));
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException("Prefix and suffix can't be combine !");
        }
    }

    public static PackagePartName createPartName(String str) throws InvalidFormatException {
        try {
            return createPartName(toURI(str));
        } catch (URISyntaxException e4) {
            throw new InvalidFormatException(e4.getMessage());
        }
    }

    public static PackagePartName createPartName(String str, PackagePart packagePart) throws InvalidFormatException {
        try {
            return createPartName(resolvePartUri(packagePart.getPartName().getURI(), new URI(str)));
        } catch (URISyntaxException e4) {
            throw new InvalidFormatException(e4.getMessage());
        }
    }

    public static PackagePartName createPartName(URI uri) {
        if (uri != null) {
            return new PackagePartName(uri, true);
        }
        throw new IllegalArgumentException("partName");
    }

    public static PackagePartName createPartName(URI uri, PackagePart packagePart) {
        return createPartName(resolvePartUri(packagePart.getPartName().getURI(), uri));
    }

    public static String decodeURI(URI uri) {
        StringBuffer stringBuffer = new StringBuffer();
        String aSCIIString = uri.toASCIIString();
        int i10 = 0;
        while (i10 < aSCIIString.length()) {
            char cCharAt = aSCIIString.charAt(i10);
            if (cCharAt != '%') {
                stringBuffer.append(cCharAt);
            } else {
                if (aSCIIString.length() - i10 < 2) {
                    throw new IllegalArgumentException(a.i("The uri ", aSCIIString, " contain invalid encoded character !"));
                }
                stringBuffer.append((char) Integer.parseInt(aSCIIString.substring(i10 + 1, i10 + 3), 16));
                i10 += 2;
            }
            i10++;
        }
        return stringBuffer.toString();
    }

    public static String encode(String str) {
        char c4;
        if (str.length() == 0) {
            return str;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder();
            while (byteBufferWrap.hasRemaining()) {
                int i10 = byteBufferWrap.get() & 255;
                if (isUnsafe(i10)) {
                    sb2.append('%');
                    char[] cArr = hexDigits;
                    sb2.append(cArr[(i10 >> 4) & 15]);
                    c4 = cArr[(i10 >> 0) & 15];
                } else {
                    c4 = (char) i10;
                }
                sb2.append(c4);
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static String getFilename(URI uri) {
        if (uri == null) {
            return "";
        }
        String path = uri.getPath();
        int length = path.length();
        int i10 = length;
        do {
            i10--;
            if (i10 < 0) {
                return "";
            }
        } while (path.charAt(i10) != FORWARD_SLASH_CHAR);
        return path.substring(i10 + 1, length);
    }

    public static String getFilenameWithoutExtension(URI uri) {
        String filename = getFilename(uri);
        int iLastIndexOf = filename.lastIndexOf(".");
        return iLastIndexOf == -1 ? filename : filename.substring(0, iLastIndexOf);
    }

    public static URI getPackageRootUri() {
        return packageRootUri;
    }

    public static URI getPath(URI uri) {
        if (uri != null) {
            String path = uri.getPath();
            int length = path.length();
            do {
                length--;
                if (length >= 0) {
                }
            } while (path.charAt(length) != FORWARD_SLASH_CHAR);
            return new URI(path.substring(0, length));
        }
        return null;
    }

    public static PackagePartName getRelationshipPartName(PackagePartName packagePartName) {
        if (packagePartName == null) {
            throw new IllegalArgumentException("partName");
        }
        if (PACKAGE_ROOT_URI.getPath().equals(packagePartName.getURI().getPath())) {
            return PACKAGE_RELATIONSHIPS_ROOT_PART_NAME;
        }
        if (packagePartName.isRelationshipPartURI()) {
            throw new InvalidOperationException("Can't be a relationship part");
        }
        String path = packagePartName.getURI().getPath();
        String filename = getFilename(packagePartName.getURI());
        StringBuilder sbH = a.a.h(combine(combine(path.substring(0, path.length() - filename.length()), RELATIONSHIP_PART_SEGMENT_NAME), filename));
        sbH.append(RELATIONSHIP_PART_EXTENSION_NAME);
        try {
            return createPartName(sbH.toString());
        } catch (InvalidFormatException unused) {
            return null;
        }
    }

    public static URI getSourcePartUriFromRelationshipPartUri(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        if (!isRelationshipPartURI(uri)) {
            throw new IllegalArgumentException("Must be a relationship part");
        }
        if (uri.compareTo(PACKAGE_RELATIONSHIPS_ROOT_URI) == 0) {
            return PACKAGE_ROOT_URI;
        }
        String path = uri.getPath();
        String filenameWithoutExtension = getFilenameWithoutExtension(uri);
        String strSubstring = path.substring(0, (path.length() - filenameWithoutExtension.length()) - RELATIONSHIP_PART_EXTENSION_NAME.length());
        return getURIFromPath(combine(strSubstring.substring(0, (strSubstring.length() - RELATIONSHIP_PART_SEGMENT_NAME.length()) - 1), filenameWithoutExtension));
    }

    public static URI getURIFromPath(String str) {
        try {
            return toURI(str);
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException("path");
        }
    }

    public static boolean isRelationshipPartURI(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("partUri");
        }
        return uri.getPath().matches(".*" + RELATIONSHIP_PART_SEGMENT_NAME + ".*" + RELATIONSHIP_PART_EXTENSION_NAME + "$");
    }

    private static boolean isUnsafe(int i10) {
        return i10 > 128 || " ".indexOf(i10) >= 0;
    }

    public static boolean isValidPartName(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("partUri");
        }
        try {
            createPartName(uri);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static URI relativizeURI(URI uri, URI uri2) {
        return relativizeURI(uri, uri2, false);
    }

    public static URI relativizeURI(URI uri, URI uri2, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        String[] strArrSplit = uri.getPath().split(FORWARD_SLASH_STRING, -1);
        String[] strArrSplit2 = uri2.getPath().split(FORWARD_SLASH_STRING, -1);
        if (strArrSplit.length == 0) {
            throw new IllegalArgumentException("Can't relativize an empty source URI !");
        }
        if (strArrSplit2.length == 0) {
            throw new IllegalArgumentException("Can't relativize an empty target URI !");
        }
        if (uri.toString().equals(FORWARD_SLASH_STRING)) {
            String path = uri2.getPath();
            if (!z10 || path.length() <= 0 || path.charAt(0) != '/') {
                return uri2;
            }
            try {
                return new URI(path.substring(1));
            } catch (Exception unused) {
                return null;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < strArrSplit.length && i11 < strArrSplit2.length && strArrSplit[i11].equals(strArrSplit2[i11]); i11++) {
            i10++;
        }
        if ((i10 == 0 || i10 == 1) && strArrSplit[0].equals("") && strArrSplit2[0].equals("")) {
            for (int i12 = 0; i12 < strArrSplit.length - 2; i12++) {
                sb2.append("../");
            }
            for (int i13 = 0; i13 < strArrSplit2.length; i13++) {
                if (!strArrSplit2[i13].equals("")) {
                    sb2.append(strArrSplit2[i13]);
                    if (i13 != strArrSplit2.length - 1) {
                        sb2.append(FORWARD_SLASH_STRING);
                    }
                }
            }
            try {
                return new URI(sb2.toString());
            } catch (Exception unused2) {
                return null;
            }
        }
        if (i10 != strArrSplit.length || i10 != strArrSplit2.length) {
            if (i10 == 1) {
                sb2.append(FORWARD_SLASH_STRING);
            } else {
                for (int i14 = i10; i14 < strArrSplit.length - 1; i14++) {
                    sb2.append("../");
                }
            }
            while (i10 < strArrSplit2.length) {
                if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) != '/') {
                    sb2.append(FORWARD_SLASH_STRING);
                }
                sb2.append(strArrSplit2[i10]);
                i10++;
            }
        } else if (uri.equals(uri2)) {
            sb2.append(strArrSplit[strArrSplit.length - 1]);
        } else {
            sb2.append("");
        }
        String rawFragment = uri2.getRawFragment();
        if (rawFragment != null) {
            sb2.append("#");
            sb2.append(rawFragment);
        }
        try {
            return new URI(sb2.toString());
        } catch (Exception unused3) {
            return null;
        }
    }

    public static URI resolvePartUri(URI uri, URI uri2) {
        if (uri == null || uri.isAbsolute()) {
            throw new IllegalArgumentException("sourcePartUri invalid - " + uri);
        }
        if (uri2 != null && !uri2.isAbsolute()) {
            return uri.resolve(uri2);
        }
        throw new IllegalArgumentException("targetUri invalid - " + uri2);
    }

    public static URI toURI(String str) {
        if (str.indexOf("\\") != -1) {
            str = str.replace('\\', '/');
        }
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            StringBuilder sbK = a.a.k(strSubstring, "#");
            sbK.append(encode(strSubstring2));
            str = sbK.toString();
        }
        return new URI(str);
    }
}
