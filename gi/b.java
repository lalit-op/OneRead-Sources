package gi;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.util.HashSet;
import java.util.Set;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f11648a = {0, 0, -92, -127};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f11649b = {0, 0, -19, Field.SECTION};

    public static void a(byte b10, int i10, HashSet hashSet, PosixFilePermission posixFilePermission) {
        if (rb.a.L(b10, i10)) {
            hashSet.add(posixFilePermission);
        }
    }

    public static String b(File file, String str) {
        if (rb.a.N(str)) {
            return str;
        }
        return h(file) ? file.toPath().toRealPath(LinkOption.NOFOLLOW_LINKS).getFileName().toString() : file.getName();
    }

    public static byte[] c(Path path) {
        byte[] bArr = new byte[4];
        try {
            Set setPermissions = ((PosixFileAttributeView) Files.getFileAttributeView(path, PosixFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).readAttributes().permissions();
            bArr[3] = l(Files.isRegularFile(path, new LinkOption[0]), bArr[3], 7);
            bArr[3] = l(Files.isDirectory(path, new LinkOption[0]), bArr[3], 6);
            bArr[3] = l(Files.isSymbolicLink(path), bArr[3], 5);
            bArr[3] = l(setPermissions.contains(PosixFilePermission.OWNER_READ), bArr[3], 0);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.OWNER_WRITE), bArr[2], 7);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.OWNER_EXECUTE), bArr[2], 6);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.GROUP_READ), bArr[2], 5);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.GROUP_WRITE), bArr[2], 4);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.GROUP_EXECUTE), bArr[2], 3);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.OTHERS_READ), bArr[2], 2);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.OTHERS_WRITE), bArr[2], 1);
            bArr[2] = l(setPermissions.contains(PosixFilePermission.OTHERS_EXECUTE), bArr[2], 0);
        } catch (IOException unused) {
        }
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x012c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x0146 A[RETURN] */
    public static String d(File file, ZipParameters zipParameters) throws ZipException {
        String strB;
        StringBuilder sb2;
        String strReplaceAll;
        String string;
        String strSubstring;
        String str = zipParameters.f14900h;
        try {
            String canonicalPath = file.getCanonicalPath();
            if (!rb.a.N(str)) {
                File file2 = new File(canonicalPath);
                strB = b(file2, zipParameters.f14901i);
                if (file2.isDirectory()) {
                    sb2 = new StringBuilder();
                }
                strReplaceAll = zipParameters.f14906n;
                if (rb.a.N(strReplaceAll)) {
                    if (!strReplaceAll.endsWith("\\")) {
                        StringBuilder sbH = a.a.h(strReplaceAll);
                        sbH.append(c.f11650a);
                        strReplaceAll = sbH.toString();
                    }
                    strReplaceAll = strReplaceAll.replaceAll("\\\\", PackagingURIHelper.FORWARD_SLASH_STRING);
                    strB = androidx.appcompat.widget.wps.fc.codec.a.h(strReplaceAll, strB);
                }
                if (rb.a.N(strB)) {
                    return strB;
                }
                StringBuilder sbL = a.a.l("fileName to add to zip is empty or null. fileName: '", strB, "' DefaultFolderPath: '", str, "' FileNameInZip: ");
                sbL.append(zipParameters.f14901i);
                string = sbL.toString();
                if (h(file)) {
                    string = androidx.appcompat.widget.wps.fc.codec.a.h(string, "isSymlink: true ");
                }
                if (rb.a.N(strReplaceAll)) {
                    string = androidx.appcompat.widget.wps.fc.codec.a.i("rootFolderNameInZip: '", strReplaceAll, "' ");
                }
                throw new ZipException(string);
            }
            String canonicalPath2 = new File(str).getCanonicalPath();
            String str2 = c.f11650a;
            if (!canonicalPath2.endsWith(str2)) {
                canonicalPath2 = canonicalPath2 + str2;
            }
            if (h(file)) {
                strSubstring = new File(file.getParentFile().getCanonicalFile().getPath() + File.separator + file.getCanonicalFile().getName()).getPath().substring(canonicalPath2.length());
            } else {
                strSubstring = canonicalPath.substring(canonicalPath2.length());
            }
            if (strSubstring.startsWith(System.getProperty("file.separator"))) {
                strSubstring = strSubstring.substring(1);
            }
            File file3 = new File(canonicalPath);
            if (file3.isDirectory()) {
                strB = strSubstring.replaceAll("\\\\", PackagingURIHelper.FORWARD_SLASH_STRING);
                sb2 = new StringBuilder();
            } else {
                String strReplaceAll2 = strSubstring.substring(0, strSubstring.lastIndexOf(file3.getName())).replaceAll("\\\\", PackagingURIHelper.FORWARD_SLASH_STRING);
                sb2 = new StringBuilder();
                sb2.append(strReplaceAll2);
                sb2.append(b(file3, zipParameters.f14901i));
            }
            strB = sb2.toString();
            strReplaceAll = zipParameters.f14906n;
            if (rb.a.N(strReplaceAll)) {
                if (!strReplaceAll.endsWith("\\") && !strReplaceAll.endsWith(PackagingURIHelper.FORWARD_SLASH_STRING)) {
                    StringBuilder sbH2 = a.a.h(strReplaceAll);
                    sbH2.append(c.f11650a);
                    strReplaceAll = sbH2.toString();
                }
                strReplaceAll = strReplaceAll.replaceAll("\\\\", PackagingURIHelper.FORWARD_SLASH_STRING);
                strB = androidx.appcompat.widget.wps.fc.codec.a.h(strReplaceAll, strB);
            }
            if (rb.a.N(strB)) {
                return strB;
            }
            StringBuilder sbL2 = a.a.l("fileName to add to zip is empty or null. fileName: '", strB, "' DefaultFolderPath: '", str, "' FileNameInZip: ");
            sbL2.append(zipParameters.f14901i);
            string = sbL2.toString();
            if (h(file)) {
                string = androidx.appcompat.widget.wps.fc.codec.a.h(string, "isSymlink: true ");
            }
            if (rb.a.N(strReplaceAll)) {
                string = androidx.appcompat.widget.wps.fc.codec.a.i("rootFolderNameInZip: '", strReplaceAll, "' ");
            }
            throw new ZipException(string);
            sb2.append(strB);
            sb2.append(PackagingURIHelper.FORWARD_SLASH_STRING);
            strB = sb2.toString();
            strReplaceAll = zipParameters.f14906n;
            if (rb.a.N(strReplaceAll)) {
                if (!strReplaceAll.endsWith("\\")) {
                    StringBuilder sbH3 = a.a.h(strReplaceAll);
                    sbH3.append(c.f11650a);
                    strReplaceAll = sbH3.toString();
                }
                strReplaceAll = strReplaceAll.replaceAll("\\\\", PackagingURIHelper.FORWARD_SLASH_STRING);
                strB = androidx.appcompat.widget.wps.fc.codec.a.h(strReplaceAll, strB);
            }
            if (rb.a.N(strB)) {
                return strB;
            }
            StringBuilder sbL3 = a.a.l("fileName to add to zip is empty or null. fileName: '", strB, "' DefaultFolderPath: '", str, "' FileNameInZip: ");
            sbL3.append(zipParameters.f14901i);
            string = sbL3.toString();
            if (h(file)) {
                string = androidx.appcompat.widget.wps.fc.codec.a.h(string, "isSymlink: true ");
            }
            if (rb.a.N(strReplaceAll)) {
                string = androidx.appcompat.widget.wps.fc.codec.a.i("rootFolderNameInZip: '", strReplaceAll, "' ");
            }
            throw new ZipException(string);
        } catch (IOException e4) {
            throw new ZipException(e4);
        }
    }

    public static byte[] e(Path path) {
        byte[] bArr = new byte[4];
        try {
            DosFileAttributes attributes = ((DosFileAttributeView) Files.getFileAttributeView(path, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).readAttributes();
            bArr[0] = l(attributes.isArchive(), l(attributes.isDirectory(), l(attributes.isSystem(), l(attributes.isHidden(), l(attributes.isReadOnly(), (byte) 0, 0), 1), 2), 4), 5);
        } catch (IOException unused) {
        }
        return bArr;
    }

    public static String f(String str) {
        if (!rb.a.N(str)) {
            throw new ZipException("zip file name is empty or null, cannot determine zip file name");
        }
        if (str.contains(System.getProperty("file.separator"))) {
            str = str.substring(str.lastIndexOf(System.getProperty("file.separator")) + 1);
        }
        return str.endsWith(".zip") ? str.substring(0, str.lastIndexOf(".")) : str;
    }

    public static boolean g() {
        return System.getProperty("os.name").toLowerCase().contains("mac");
    }

    public static boolean h(File file) {
        try {
            return Files.isSymbolicLink(file.toPath());
        } catch (Error | Exception unused) {
            return false;
        }
    }

    public static boolean i() {
        return System.getProperty("os.name").toLowerCase().contains("nux");
    }

    public static boolean j() {
        return System.getProperty("os.name").toLowerCase().contains("win");
    }

    public static boolean k(String str) {
        return str.endsWith(PackagingURIHelper.FORWARD_SLASH_STRING) || str.endsWith("\\");
    }

    public static byte l(boolean z10, byte b10, int i10) {
        return z10 ? (byte) ((1 << i10) | b10) : b10;
    }

    public static void m(Path path, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            if (j()) {
                if (bArr[0] == 0) {
                    return;
                }
                DosFileAttributeView dosFileAttributeView = (DosFileAttributeView) Files.getFileAttributeView(path, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
                dosFileAttributeView.setReadOnly(rb.a.L(bArr[0], 0));
                dosFileAttributeView.setHidden(rb.a.L(bArr[0], 1));
                dosFileAttributeView.setSystem(rb.a.L(bArr[0], 2));
                dosFileAttributeView.setArchive(rb.a.L(bArr[0], 5));
            } else {
                if (!g() && !i()) {
                    return;
                }
                if (bArr[2] == 0 && bArr[3] == 0) {
                    return;
                }
                HashSet hashSet = new HashSet();
                a(bArr[3], 0, hashSet, PosixFilePermission.OWNER_READ);
                a(bArr[2], 7, hashSet, PosixFilePermission.OWNER_WRITE);
                a(bArr[2], 6, hashSet, PosixFilePermission.OWNER_EXECUTE);
                a(bArr[2], 5, hashSet, PosixFilePermission.GROUP_READ);
                a(bArr[2], 4, hashSet, PosixFilePermission.GROUP_WRITE);
                a(bArr[2], 3, hashSet, PosixFilePermission.GROUP_EXECUTE);
                a(bArr[2], 2, hashSet, PosixFilePermission.OTHERS_READ);
                a(bArr[2], 1, hashSet, PosixFilePermission.OTHERS_WRITE);
                a(bArr[2], 0, hashSet, PosixFilePermission.OTHERS_EXECUTE);
                Files.setPosixFilePermissions(path, hashSet);
            }
        } catch (IOException unused) {
        }
    }
}
