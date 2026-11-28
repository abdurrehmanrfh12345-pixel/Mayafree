package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class V61 {
    public static final List a = TK.m("/sdcard", "/storage/self/primary", "/mnt/sdcard");
    public static final List b = TK.m("/data/data/com.termux", "/data/user/0/com.termux");
    public static final Set c = AbstractC7835uU1.h("jpg", "jpeg", "png", "webp", "gif", "bmp", "heic", "heif");
    public static final Set d = AbstractC7835uU1.h("txt", "md", "log", "csv", "tsv", "json", "xml", "html", "htm", "css", "js", "ts", "py", "sh", "kt", "java", "c", "h", "cpp", "go", "rs", "php", "rb", "yaml", "yml", "toml", "ini", "cfg", "conf", "properties", "gradle", "sql", "srt", "vtt", "env", "bat");

    public static String a(String str) {
        return AbstractC1564Pa2.j0(AbstractC1564Pa2.j0(str, '/', str), '.', "").toLowerCase(Locale.ROOT);
    }

    public static boolean b(String str) {
        String X = AbstractC1564Pa2.X("file://", AbstractC1564Pa2.s0(str).toString());
        if (!X.equals("~") && !AbstractC2396Xa2.u(X, "~/", false) && !AbstractC2396Xa2.u(X, "$HOME", false)) {
            List<String> list = b;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (String str2 : list) {
                if (!X.equals(str2)) {
                    if (AbstractC2396Xa2.u(X, str2 + "/", false)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0 || AbstractC1564Pa2.y(obj, '\n')) {
            return false;
        }
        if (AbstractC2396Xa2.u(obj, "content://", false) || AbstractC2396Xa2.u(obj, "file://", false) || AbstractC2396Xa2.u(obj, "/", false) || AbstractC2396Xa2.u(obj, "~/", false) || obj.equals("~")) {
            return true;
        }
        return AbstractC1564Pa2.y(obj, '/') && AbstractC1564Pa2.y(AbstractC1564Pa2.j0(obj, '/', obj), '.') && !AbstractC1564Pa2.x(obj, " / ", false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r3.equals("webp") != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0056, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0032, code lost:
    
        if (r3.equals("heic") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x003b, code lost:
    
        if (r3.equals("png") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0044, code lost:
    
        if (r3.equals("gif") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x004d, code lost:
    
        if (r3.equals("bmp") == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str) {
        boolean equals;
        String a2 = a(str);
        if (a2.equals("jpg") ? true : a2.equals("jpeg")) {
            return "image/jpeg";
        }
        switch (a2.hashCode()) {
            case 97669:
                break;
            case 102340:
                break;
            case 111145:
                break;
            case 3198679:
                break;
            case 3645340:
                break;
            default:
                equals = a2.equals("heif");
                break;
        }
        if (equals) {
            return "image/".concat(a2);
        }
        if (a2.equals("mp4") ? true : a2.equals("mkv") ? true : a2.equals("webm")) {
            return "video/".concat(a2);
        }
        if (a2.equals("3gp")) {
            return "video/3gpp";
        }
        if (a2.equals("mov")) {
            return "video/quicktime";
        }
        if (a2.equals("mp3")) {
            return "audio/mpeg";
        }
        if (a2.equals("m4a")) {
            return "audio/mp4";
        }
        int hashCode = a2.hashCode();
        if ((hashCode == 109967 ? !a2.equals("ogg") : hashCode == 117484 ? !a2.equals("wav") : !(hashCode == 3418175 && a2.equals("opus"))) ? a2.equals("flac") : true) {
            return "audio/".concat(a2);
        }
        if (a2.equals("pdf")) {
            return "application/pdf";
        }
        if (a2.equals("zip")) {
            return "application/zip";
        }
        if (a2.equals("apk")) {
            return "application/vnd.android.package-archive";
        }
        if (a2.equals("json")) {
            return "application/json";
        }
        return a2.equals("html") ? true : a2.equals("htm") ? "text/html" : a2.equals("csv") ? "text/csv" : d.contains(a2) ? "text/plain" : "*/*";
    }

    public static String e(String str) {
        String X = AbstractC1564Pa2.X("file://", AbstractC1564Pa2.s0(str).toString());
        if (X.length() == 0 || AbstractC2396Xa2.u(X, "content://", false) || b(X)) {
            return null;
        }
        for (String str2 : a) {
            if (!X.equals(str2)) {
                if (AbstractC2396Xa2.u(X, str2 + "/", false)) {
                }
            }
            X = "/storage/emulated/0".concat(AbstractC1564Pa2.X(str2, X));
        }
        if (!AbstractC2396Xa2.u(X, "/", false)) {
            X = "/storage/emulated/0/".concat(X);
        }
        List d0 = AbstractC1564Pa2.d0(X, new char[]{'/'}, 0, 6);
        if (!d0.isEmpty()) {
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                if (TX2.b((String) it.next(), "..")) {
                    return null;
                }
            }
        }
        String v0 = AbstractC1564Pa2.v0(X, '/');
        if (AbstractC2396Xa2.u(v0, "/storage/emulated/0/", false)) {
            return v0;
        }
        return null;
    }
}
