package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: Ce2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0229Ce2 {
    public static final Set a;
    public static final Set b;
    public static final LinkedHashSet c;
    public static final Set d;
    public static final Set e;
    public static final Set f;

    static {
        Set h = AbstractC7835uU1.h("package", "import", "class", "interface", "object", "fun", "val", "var", "if", "else", "when", "for", "while", "do", "return", "break", "continue", "try", "catch", "finally", "throw", "is", "in", "as", "null", "true", "false", "this", "super", "private", "public", "internal", "protected", "override", "open", "abstract", "data", "sealed", "enum", "companion", "const", "lateinit", "suspend", "inline", "typealias", "by", "init", "constructor", "operator", "vararg");
        a = h;
        b = AbstractC7835uU1.h("package", "import", "class", "interface", "enum", "extends", "implements", "public", "private", "protected", "static", "final", "abstract", "void", "int", "long", "double", "float", "boolean", "char", "byte", "short", "new", "return", "if", "else", "for", "while", "do", "switch", "case", "default", "break", "continue", "try", "catch", "finally", "throw", "throws", "this", "super", "null", "true", "false", "instanceof", "synchronized", "volatile", "var");
        c = AbstractC7835uU1.f(h, AbstractC7835uU1.h("plugins", "android", "dependencies", "repositories", "implementation", "api", "id", "apply", "def", "task", "buildscript", "allprojects", "compileOnly", "testImplementation", "namespace"));
        d = AbstractC7835uU1.h("true", "false", "null");
        e = AbstractC7835uU1.h("if", "then", "else", "elif", "fi", "for", "in", "do", "done", "while", "until", "case", "esac", "function", "return", "export", "local", "readonly", "set", "unset", "source", "exit", "echo", "cd", "pkg", "apt", "sudo");
        f = AbstractC7835uU1.h("def", "class", "import", "from", "as", "return", "if", "elif", "else", "for", "while", "in", "not", "and", "or", "is", "None", "True", "False", "try", "except", "finally", "raise", "with", "lambda", "pass", "break", "continue", "yield", "global", "nonlocal", "async", "await", "print", "self");
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x017d, code lost:
    
        if (java.lang.Character.isUpperCase(r13.charAt(0)) != false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a(String str, C6664po c6664po, Set set, boolean z) {
        int i;
        int e2;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = c6664po.N;
        if (i3 == 2) {
            int L = AbstractC1564Pa2.L(str, "*/", 0, false, 6);
            if (L < 0) {
                List singletonList = Collections.singletonList(new C0125Be2(0, str.length(), 5));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : singletonList) {
                    C0125Be2 c0125Be2 = (C0125Be2) obj;
                    if (c0125Be2.b > c0125Be2.a) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            }
            i = L + 2;
            arrayList.add(new C0125Be2(0, i, 5));
            c6664po.N = 1;
        } else if (i3 == 4) {
            int L2 = AbstractC1564Pa2.L(str, "\"\"\"", 0, false, 6);
            if (L2 < 0) {
                List singletonList2 = Collections.singletonList(new C0125Be2(0, str.length(), 3));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : singletonList2) {
                    C0125Be2 c0125Be22 = (C0125Be2) obj2;
                    if (c0125Be22.b > c0125Be22.a) {
                        arrayList3.add(obj2);
                    }
                }
                return arrayList3;
            }
            i = L2 + 3;
            arrayList.add(new C0125Be2(0, i, 3));
            c6664po.N = 1;
        } else {
            i = 0;
        }
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt == '/' && str.startsWith("//", i)) {
                arrayList.add(new C0125Be2(i, str.length(), 5));
                return arrayList;
            }
            if (charAt == '/' && str.startsWith("/*", i)) {
                int L3 = AbstractC1564Pa2.L(str, "*/", i + 2, false, 4);
                if (L3 < 0) {
                    arrayList.add(new C0125Be2(i, str.length(), 5));
                    c6664po.N = 2;
                    return arrayList;
                }
                e2 = L3 + 2;
                arrayList.add(new C0125Be2(i, e2, 5));
            } else if (z && str.startsWith("\"\"\"", i)) {
                int L4 = AbstractC1564Pa2.L(str, "\"\"\"", i + 3, false, 4);
                if (L4 < 0) {
                    arrayList.add(new C0125Be2(i, str.length(), 3));
                    c6664po.N = 4;
                    return arrayList;
                }
                e2 = L4 + 3;
                arrayList.add(new C0125Be2(i, e2, 3));
            } else if (charAt == '\"' || charAt == '\'') {
                e2 = e(str, i, charAt);
                AbstractC8232w42.i(i, e2, 3, arrayList);
            } else {
                if (charAt == '@' && (i2 = i + 1) < str.length() && Character.isLetter(str.charAt(i2))) {
                    e2 = g(i2, str);
                } else if (Character.isDigit(charAt) && (i == 0 || !b(str.charAt(i - 1)))) {
                    e2 = d(i, str);
                    AbstractC8232w42.i(i, e2, 4, arrayList);
                } else if (c(charAt)) {
                    e2 = g(i, str);
                    String substring = str.substring(i, e2);
                    if (set.contains(substring)) {
                        AbstractC8232w42.i(i, e2, 1, arrayList);
                    }
                } else {
                    i++;
                }
                AbstractC8232w42.i(i, e2, 2, arrayList);
            }
            i = e2;
        }
        return arrayList;
    }

    public static boolean b(char c2) {
        return Character.isLetterOrDigit(c2) || c2 == '_';
    }

    public static boolean c(char c2) {
        return Character.isLetter(c2) || c2 == '_';
    }

    public static int d(int i, String str) {
        while (i < str.length() && (Character.isLetterOrDigit(str.charAt(i)) || str.charAt(i) == '.' || str.charAt(i) == '_')) {
            i++;
        }
        return i;
    }

    public static int e(String str, int i, char c2) {
        char charAt;
        do {
            i++;
            while (i < str.length()) {
                charAt = str.charAt(i);
                if (charAt == '\\') {
                    i += 2;
                }
            }
            return str.length();
        } while (charAt != c2);
        return i + 1;
    }

    public static int f(int i, String str) {
        while (i < str.length() && (Character.isLetterOrDigit(str.charAt(i)) || str.charAt(i) == ':' || str.charAt(i) == '-' || str.charAt(i) == '_' || str.charAt(i) == '.')) {
            i++;
        }
        return i;
    }

    public static int g(int i, String str) {
        while (i < str.length() && b(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
