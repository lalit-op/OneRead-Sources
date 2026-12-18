package l0;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[PHI: r8
  0x0036: PHI (r8v8 android.database.Cursor) = (r8v7 android.database.Cursor), (r8v9 android.database.Cursor) binds: [B:19:0x0034, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x003f  */
    public static String a(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Exception e4;
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Throwable th2) {
                        cursor = cursorQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (Exception e10) {
                    e4 = e10;
                    e4.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e11) {
            e4 = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:64:0x0166  */
    /* JADX WARN: Code duplicated, block: B:66:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x0179  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0 A[Catch: Exception -> 0x01cc, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cc, blocks: (B:72:0x0183, B:76:0x01a0, B:80:0x01bb), top: B:92:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bb A[Catch: Exception -> 0x01cc, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cc, blocks: (B:72:0x0183, B:76:0x01a0, B:80:0x01bb), top: B:92:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x01a0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x01bb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static String b(Context context, Uri uri) throws Throwable {
        ?? file;
        ?? r10;
        String absolutePath;
        String str;
        Uri uri2;
        String documentId;
        String[] strArrSplit;
        String strReplaceFirst = null;
        if (uri != null) {
            if (uri.getScheme().equals("file")) {
                file = new File(uri.getPath());
            } else if (uri.getScheme().equals("content")) {
                ContentResolver contentResolver = context.getContentResolver();
                ?? sb2 = new StringBuilder();
                sb2.append(Math.round((Math.random() + 1.0d) * 1000.0d) + System.currentTimeMillis());
                sb2.append(".");
                ?? extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(contentResolver.getType(uri));
                sb2.append(extensionFromMimeType);
                String string = sb2.toString();
                try {
                    try {
                        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                        try {
                            extensionFromMimeType = new File(context.getExternalCacheDir().getAbsolutePath(), string);
                            FileOutputStream fileOutputStream = new FileOutputStream((File) extensionFromMimeType);
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i10 = inputStreamOpenInputStream.read(bArr);
                                if (i10 == -1) {
                                    try {
                                        break;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                inputStreamOpenInputStream.close();
                                            } catch (Throwable th3) {
                                                th.addSuppressed(th3);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                fileOutputStream.write(bArr, 0, i10);
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                throw th;
                            }
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            r10 = extensionFromMimeType;
                            file = r10;
                        } catch (Throwable th4) {
                            th = th4;
                            extensionFromMimeType = 0;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        e.printStackTrace();
                        r10 = extensionFromMimeType;
                        file = r10;
                        if (file == 0) {
                            absolutePath = null;
                        } else {
                            absolutePath = file.getAbsolutePath();
                        }
                        if (absolutePath == null) {
                        }
                        try {
                            if (DocumentsContract.isDocumentUri(context, uri)) {
                                if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                                    strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                                    if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                                        strReplaceFirst = "file:///" + Environment.getExternalStorageDirectory() + PackagingURIHelper.FORWARD_SLASH_STRING + strArrSplit[1];
                                    }
                                } else if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                                    documentId = DocumentsContract.getDocumentId(uri);
                                    if (!TextUtils.isEmpty(documentId)) {
                                        if (documentId.startsWith("raw:")) {
                                            strReplaceFirst = documentId.replaceFirst("raw:", "");
                                        } else {
                                            try {
                                                strReplaceFirst = "file:///" + a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)), null, null);
                                            } catch (NumberFormatException unused) {
                                            }
                                        }
                                    }
                                } else if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                                    str = strArrSplit2[0];
                                    if ("image".equals(str)) {
                                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                    } else if ("video".equals(str)) {
                                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                    } else if ("audio".equals(str)) {
                                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                                    } else {
                                        uri2 = null;
                                    }
                                    strReplaceFirst = "file:///" + a(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                                }
                            } else if ("content".equalsIgnoreCase(uri.getScheme())) {
                                strReplaceFirst = "file:///" + a(context, uri, null, null);
                            } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                                strReplaceFirst = "file:///" + uri.getPath();
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        return strReplaceFirst;
                    }
                } catch (IOException e11) {
                    e = e11;
                    extensionFromMimeType = 0;
                    e.printStackTrace();
                    r10 = extensionFromMimeType;
                }
            } else {
                file = 0;
            }
            if (file == 0) {
                absolutePath = null;
            } else {
                absolutePath = file.getAbsolutePath();
            }
        } else {
            absolutePath = null;
        }
        if (absolutePath == null && !absolutePath.isEmpty()) {
            return absolutePath;
        }
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    strReplaceFirst = "file:///" + Environment.getExternalStorageDirectory() + PackagingURIHelper.FORWARD_SLASH_STRING + strArrSplit[1];
                }
            } else if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                documentId = DocumentsContract.getDocumentId(uri);
                if (!TextUtils.isEmpty(documentId)) {
                    if (documentId.startsWith("raw:")) {
                        strReplaceFirst = documentId.replaceFirst("raw:", "");
                    } else {
                        strReplaceFirst = "file:///" + a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId)), null, null);
                    }
                }
            } else if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                String[] strArrSplit3 = DocumentsContract.getDocumentId(uri).split(":");
                str = strArrSplit3[0];
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                } else {
                    uri2 = null;
                }
                strReplaceFirst = "file:///" + a(context, uri2, "_id=?", new String[]{strArrSplit3[1]});
            }
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            strReplaceFirst = "file:///" + a(context, uri, null, null);
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            strReplaceFirst = "file:///" + uri.getPath();
        }
        return strReplaceFirst;
    }
}
