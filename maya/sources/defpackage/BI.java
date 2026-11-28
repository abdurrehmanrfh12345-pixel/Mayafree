package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class BI {
    public static final Set a = AbstractC7835uU1.h("html", "htm", "css", "js", "mjs", "cjs", "jsx", "ts", "tsx", "json", "md", "txt", "py", "kt", "kts", "java", "sh", "bash", "yml", "yaml", "xml", "svg", "sql", "c", "h", "cpp", "hpp", "cc", "rs", "go", "php", "rb", "csv", "env", "toml", "ini", "cfg", "conf", "gradle", "properties");
    public static final Set b = AbstractC7835uU1.h("Dockerfile", "Makefile", "LICENSE", "README", "Procfile", ".gitignore");

    public static String a(String str) {
        return AbstractC1564Pa2.j0(AbstractC1564Pa2.j0(str, '/', str), '.', "").toLowerCase(Locale.ROOT);
    }

    public static boolean b(String str) {
        return AbstractC7835uU1.h("html", "htm").contains(a(str));
    }

    public static boolean c(String str) {
        if (!a.contains(a(str))) {
            if (!b.contains(AbstractC1564Pa2.j0(str, '/', str))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r7.equals("html") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return "html";
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r7.equals("bash") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return "bash";
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r7.equals("yml") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r7.equals("xml") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return "xml";
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0078, code lost:
    
        if (r7.equals("svg") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (r7.equals("yaml") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        if (r7.equals("htm") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c4, code lost:
    
        if (r7.equals("hpp") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return "cpp";
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d6, code lost:
    
        if (r7.equals("cpp") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f8, code lost:
    
        if (r7.equals("sh") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:?, code lost:
    
        return "yaml";
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0158, code lost:
    
        if (r7.equals("cc") == false) goto L113;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0014. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0146 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016c A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str) {
        String a2 = a(str);
        switch (a2.hashCode()) {
            case 99:
                return !a2.equals("c") ? "" : "c";
            case 104:
                if (a2.equals("h")) {
                    return "c";
                }
                break;
            case 3168:
                break;
            case 3304:
                if (a2.equals("go")) {
                    return "go";
                }
                break;
            case 3401:
                if (a2.equals("js")) {
                    return "javascript";
                }
                break;
            case 3433:
                if (a2.equals("kt")) {
                    return "kotlin";
                }
                break;
            case 3479:
                if (a2.equals("md")) {
                    return "markdown";
                }
                break;
            case 3593:
                if (a2.equals("py")) {
                    return "python";
                }
                break;
            case 3632:
                if (a2.equals("rb")) {
                    return "ruby";
                }
                break;
            case 3649:
                if (a2.equals("rs")) {
                    return "rust";
                }
                break;
            case 3669:
                break;
            case 3711:
                if (a2.equals("ts")) {
                    return "typescript";
                }
                break;
            case 98540:
                if (!a2.equals("cjs")) {
                }
                break;
            case 98723:
                break;
            case 98819:
                if (a2.equals("css")) {
                    return "css";
                }
                break;
            case 103528:
                break;
            case 103649:
                break;
            case 105551:
                if (a2.equals("jsx")) {
                    return "jsx";
                }
                break;
            case 106538:
                if (!a2.equals("kts")) {
                }
                break;
            case 108150:
                if (!a2.equals("mjs")) {
                }
                break;
            case 110968:
                if (a2.equals("php")) {
                    return "php";
                }
                break;
            case 114126:
                if (a2.equals("sql")) {
                    return "sql";
                }
                break;
            case 114276:
                break;
            case 115161:
                if (a2.equals("tsx")) {
                    return "tsx";
                }
                break;
            case 115312:
                if (a2.equals("txt")) {
                    return "text";
                }
                break;
            case 118807:
                break;
            case 119768:
                break;
            case 3016404:
                break;
            case 3213227:
                break;
            case 3254818:
                if (a2.equals("java")) {
                    return "java";
                }
                break;
            case 3271912:
                if (a2.equals("json")) {
                    return "json";
                }
                break;
            case 3701415:
                break;
        }
    }

    public static String e(List list) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (AbstractC2396Xa2.o((String) obj2, "index.html")) {
                break;
            }
        }
        String str = (String) obj2;
        if (str != null) {
            return str;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it2.next();
            String str2 = (String) obj3;
            if (b(str2) && !AbstractC1564Pa2.y(str2, '/')) {
                break;
            }
        }
        String str3 = (String) obj3;
        if (str3 != null) {
            return str3;
        }
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj4 = null;
                break;
            }
            obj4 = it3.next();
            if (b((String) obj4)) {
                break;
            }
        }
        String str4 = (String) obj4;
        if (str4 != null) {
            return str4;
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj5 = null;
                break;
            }
            obj5 = it4.next();
            String str5 = (String) obj5;
            if (AbstractC2396Xa2.o(str5, "main.py") || AbstractC2396Xa2.o(str5, "app.py")) {
                break;
            }
        }
        String str6 = (String) obj5;
        if (str6 != null) {
            return str6;
        }
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (c((String) next)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    public static String f(String str) {
        String replace = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'', '`').replace('\\', '/');
        if (replace.length() == 0 || AbstractC2396Xa2.u(replace, "/", false) || replace.length() > 200 || Pattern.compile("^[A-Za-z]:").matcher(replace).find()) {
            return null;
        }
        List d0 = AbstractC1564Pa2.d0(replace, new char[]{'/'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !str2.equals(".")) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.size() > 6) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (TX2.b(str3, "..") || AbstractC2396Xa2.u(str3, ".", false) || str3.length() > 64) {
                return null;
            }
            for (int i = 0; i < str3.length(); i++) {
                char charAt = str3.charAt(i);
                if (AbstractC1564Pa2.y("<>:\"|?*", charAt) || charAt < ' ') {
                    return null;
                }
            }
        }
        return SK.R(arrayList, "/", null, null, null, 62);
    }

    public static String g(String str) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.p0(48, AbstractC1564Pa2.t0(AbstractC1815Rl1.l("[^a-z0-9]+", AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), "-"), '-')), '-');
        return t0.length() == 0 ? "project" : t0;
    }
}
