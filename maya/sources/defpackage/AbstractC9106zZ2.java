package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: zZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9106zZ2 {
    public static String a(String str) {
        String i0 = AbstractC1564Pa2.i0(str, "://", str);
        String l0 = AbstractC1564Pa2.l0(i0, '/', i0);
        String l02 = AbstractC1564Pa2.l0(l0, '?', l0);
        String l03 = AbstractC1564Pa2.l0(l02, '#', l02);
        String j0 = AbstractC1564Pa2.j0(l03, '@', l03);
        return AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(j0, ':', j0)).toString().toLowerCase(Locale.ROOT);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        return "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) {
        String i0 = AbstractC1564Pa2.i0(str, "://", str);
        int length = i0.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char charAt = i0.charAt(i);
            if (charAt == '/' || charAt == '?' || charAt == '#') {
                break;
            }
            i++;
        }
        return AbstractC1564Pa2.v0(i0.substring(i), '/');
    }

    public static String c(String str) {
        String e = e(str);
        String i0 = AbstractC1564Pa2.i0(str, "://", str);
        String l0 = AbstractC1564Pa2.l0(i0, '/', i0);
        String l02 = AbstractC1564Pa2.l0(l0, '?', l0);
        String l03 = AbstractC1564Pa2.l0(l02, '#', l02);
        String j0 = AbstractC1564Pa2.j0(l03, '@', l03);
        String j02 = AbstractC1564Pa2.y(j0, ':') ? AbstractC1564Pa2.j0(j0, ':', j0) : "";
        return j02.length() == 0 ? "" : (e.equals("https") && j02.equals("443")) ? "" : (e.equals("http") && j02.equals("80")) ? "" : j02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x003f, code lost:
    
        if (r4 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        return 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0044, code lost:
    
        if (r4 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(int i, boolean z) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i / 100 == 2) {
            return 7;
        }
        if (i == 429) {
            return 3;
        }
        if (i < 500) {
            i2 = 6;
            if (i == 409) {
                if (!z) {
                    return 5;
                }
            } else if (i != 401 && i != 403) {
                if (i != 400 && i != 404 && i != 410 && i != 422) {
                    return 8;
                }
            }
        }
        return i2;
    }

    public static String e(String str) {
        int L = AbstractC1564Pa2.L(str, "://", 0, false, 6);
        return L <= 0 ? "" : str.substring(0, L).toLowerCase(Locale.ROOT);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject f(Context context, List list) {
        Uri uri;
        Object rk1;
        String str;
        String str2;
        Object rk12;
        String str3;
        String str4;
        int P;
        int length;
        int i;
        String lowerCase;
        int i2;
        String concat;
        InputStream openInputStream;
        boolean z;
        Throwable th;
        File file = new File(context.getCacheDir(), "shared_audio");
        file.mkdirs();
        long currentTimeMillis = System.currentTimeMillis() - 3600000;
        int i3 = 0;
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isFile() && file2.lastModified() < currentTimeMillis) {
                        file2.delete();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        JSONArray jSONArray = new JSONArray();
        List l0 = SK.l0(list, 5);
        long currentTimeMillis2 = System.currentTimeMillis();
        int i4 = 0;
        for (Object obj : l0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                TK.s();
                throw null;
            }
            Uri uri2 = (Uri) obj;
            try {
                uri = uri2;
                try {
                    Cursor query = context.getContentResolver().query(uri2, null, null, null, null);
                    if (query != null) {
                        try {
                            int columnIndex = query.getColumnIndex("_display_name");
                            rk1 = (columnIndex < 0 || !query.moveToFirst()) ? null : query.getString(columnIndex);
                            PZ2.s(query, null);
                        } finally {
                            try {
                                break;
                            } catch (Throwable th2) {
                            }
                        }
                    } else {
                        rk1 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    rk1 = new RK1(th);
                    if (rk1 instanceof RK1) {
                    }
                    str = (String) rk1;
                    if (str != null) {
                    }
                    str = null;
                    if (str == null) {
                    }
                    str2 = str;
                    rk12 = context.getContentResolver().getType(uri);
                    if (rk12 instanceof RK1) {
                    }
                    str3 = (String) rk12;
                    str4 = "";
                    if (str3 == null) {
                    }
                    JSONObject A = AbstractC8195vw.A("name", str2, "mime", str3);
                    P = AbstractC1564Pa2.P(str2, '.', i3, 6);
                    if (1 <= P) {
                        str4 = str2.substring(P + 1);
                    }
                    StringBuilder sb = new StringBuilder();
                    length = str4.length();
                    while (i < length) {
                    }
                    lowerCase = AbstractC1564Pa2.p0(5, sb.toString()).toLowerCase(Locale.ROOT);
                    if (AbstractC2396Xa2.p(lowerCase)) {
                    }
                    File file3 = new File(file, currentTimeMillis2 + "_" + i4 + "." + lowerCase);
                    openInputStream = context.getContentResolver().openInputStream(uri);
                    if (openInputStream != null) {
                    }
                    if (concat == null) {
                    }
                    jSONArray.put(A);
                    i4 = i5;
                    i3 = i2;
                }
            } catch (Throwable th4) {
                th = th4;
                uri = uri2;
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            str = (String) rk1;
            if (str != null || !(!AbstractC2396Xa2.p(str))) {
                str = null;
            }
            if (str == null) {
                str = "voice note";
            }
            str2 = str;
            try {
                rk12 = context.getContentResolver().getType(uri);
            } catch (Throwable th5) {
                rk12 = new RK1(th5);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            str3 = (String) rk12;
            str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            JSONObject A2 = AbstractC8195vw.A("name", str2, "mime", str3);
            P = AbstractC1564Pa2.P(str2, '.', i3, 6);
            if (1 <= P && P < str2.length() - 1) {
                str4 = str2.substring(P + 1);
            }
            StringBuilder sb2 = new StringBuilder();
            length = str4.length();
            for (i = 0; i < length; i++) {
                char charAt = str4.charAt(i);
                if (Character.isLetterOrDigit(charAt)) {
                    sb2.append(charAt);
                }
            }
            lowerCase = AbstractC1564Pa2.p0(5, sb2.toString()).toLowerCase(Locale.ROOT);
            if (AbstractC2396Xa2.p(lowerCase)) {
                lowerCase = "bin";
            }
            File file32 = new File(file, currentTimeMillis2 + "_" + i4 + "." + lowerCase);
            try {
                openInputStream = context.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    concat = "Ye file khul hi nahi paayi — dobara share karke dekho.";
                    PZ2.s(openInputStream, null);
                    i2 = 0;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file32);
                        try {
                            byte[] bArr = new byte[65536];
                            long j = 0;
                            while (true) {
                                int read = openInputStream.read(bArr);
                                if (read <= 0) {
                                    i2 = 0;
                                    z = false;
                                    th = null;
                                    break;
                                }
                                j += read;
                                if (j > 15728640) {
                                    th = null;
                                    i2 = 0;
                                    z = true;
                                    break;
                                }
                                i2 = 0;
                                try {
                                    fileOutputStream.write(bArr, 0, read);
                                } catch (Throwable th6) {
                                    th = th6;
                                    Throwable th7 = th;
                                    try {
                                        throw th7;
                                        break;
                                    } catch (Throwable th8) {
                                        PZ2.s(fileOutputStream, th7);
                                        throw th8;
                                    }
                                }
                            }
                            try {
                                PZ2.s(fileOutputStream, th);
                                try {
                                    PZ2.s(openInputStream, th);
                                    if (z) {
                                        file32.delete();
                                        concat = "Ye file bahut badi hai (15 MB se zyada) — itna lamba audio main ek baar me nahi sun paati.";
                                    } else if (j == 0) {
                                        file32.delete();
                                        concat = "Ye file khaali aayi — kuch bheja hi nahi gaya.";
                                    } else {
                                        concat = null;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    try {
                                        file32.delete();
                                    } catch (Throwable unused2) {
                                    }
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "unknown";
                                    }
                                    concat = "File padhne me dikkat aa gayi: ".concat(message);
                                    if (concat == null) {
                                    }
                                    jSONArray.put(A2);
                                    i4 = i5;
                                    i3 = i2;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable th10 = th;
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    PZ2.s(openInputStream, th10);
                                    throw th11;
                                    break;
                                }
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            i2 = 0;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        i2 = 0;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                i2 = 0;
            }
            if (concat == null) {
                A2.put("path", file32.getAbsolutePath());
            } else {
                A2.put("error", concat);
            }
            jSONArray.put(A2);
            i4 = i5;
            i3 = i2;
        }
        int i6 = i3;
        JSONObject put = new JSONObject().put("items", jSONArray);
        int size = list.size() - l0.size();
        return put.put("dropped", size < 0 ? i6 : size);
    }
}
