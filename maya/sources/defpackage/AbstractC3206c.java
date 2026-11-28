package defpackage;

import java.util.ArrayList;

/* renamed from: c, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC3206c {
    public static final C2677Zt a;
    public static final C2677Zt b;
    public static final C2677Zt c;
    public static final C2677Zt d;
    public static final C2677Zt e;

    static {
        C2677Zt c2677Zt = new C2677Zt("/".getBytes(GC.a));
        c2677Zt.P = "/";
        a = c2677Zt;
        C2677Zt c2677Zt2 = new C2677Zt("\\".getBytes(GC.a));
        c2677Zt2.P = "\\";
        b = c2677Zt2;
        C2677Zt c2677Zt3 = new C2677Zt("/\\".getBytes(GC.a));
        c2677Zt3.P = "/\\";
        c = c2677Zt3;
        C2677Zt c2677Zt4 = new C2677Zt(".".getBytes(GC.a));
        c2677Zt4.P = ".";
        d = c2677Zt4;
        C2677Zt c2677Zt5 = new C2677Zt("..".getBytes(GC.a));
        c2677Zt5.P = "..";
        e = c2677Zt5;
    }

    public static final int a(C5173jq1 c5173jq1) {
        if (c5173jq1.N.d() == 0) {
            return -1;
        }
        C2677Zt c2677Zt = c5173jq1.N;
        if (c2677Zt.i(0) != 47) {
            if (c2677Zt.i(0) != 92) {
                if (c2677Zt.d() <= 2 || c2677Zt.i(1) != 58 || c2677Zt.i(2) != 92) {
                    return -1;
                }
                char i = (char) c2677Zt.i(0);
                return (('a' > i || i >= '{') && ('A' > i || i >= '[')) ? -1 : 3;
            }
            if (c2677Zt.d() > 2 && c2677Zt.i(1) == 92) {
                int f = c2677Zt.f(2, b.N);
                return f == -1 ? c2677Zt.d() : f;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    public static final C5173jq1 b(C5173jq1 c5173jq1, C5173jq1 c5173jq12, boolean z) {
        c5173jq12.getClass();
        if (a(c5173jq12) != -1 || c5173jq12.g() != null) {
            return c5173jq12;
        }
        C2677Zt c2 = c(c5173jq1);
        if (c2 == null && (c2 = c(c5173jq12)) == null) {
            c2 = f(C5173jq1.O);
        }
        ?? obj = new Object();
        obj.W(c5173jq1.N);
        if (obj.O > 0) {
            obj.W(c2);
        }
        obj.W(c5173jq12.N);
        return d(obj, z);
    }

    public static final C2677Zt c(C5173jq1 c5173jq1) {
        C2677Zt c2677Zt = c5173jq1.N;
        C2677Zt c2677Zt2 = a;
        if (C2677Zt.g(c2677Zt, c2677Zt2) != -1) {
            return c2677Zt2;
        }
        C2677Zt c2677Zt3 = b;
        if (C2677Zt.g(c5173jq1.N, c2677Zt3) != -1) {
            return c2677Zt3;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Ss, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [Zt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public static final C5173jq1 d(C1945Ss c1945Ss, boolean z) {
        C2677Zt c2677Zt;
        C2677Zt c2677Zt2;
        char g;
        C2677Zt c2677Zt3;
        C2677Zt c2677Zt4;
        C2677Zt o;
        ?? obj = new Object();
        ?? r3 = 0;
        int i = 0;
        while (true) {
            if (!c1945Ss.y(0L, a)) {
                c2677Zt = b;
                if (!c1945Ss.y(0L, c2677Zt)) {
                    break;
                }
            }
            byte readByte = c1945Ss.readByte();
            if (r3 == 0) {
                r3 = e(readByte);
            }
            i++;
            r3 = r3;
        }
        boolean z2 = i >= 2 && TX2.b(r3, c2677Zt);
        C2677Zt c2677Zt5 = c;
        if (z2) {
            obj.W(r3);
            r3.q(obj, r3.d());
            c2677Zt3 = r3;
        } else if (i > 0) {
            obj.W(r3);
            c2677Zt3 = r3;
        } else {
            long w = c1945Ss.w(c2677Zt5);
            C2677Zt c2677Zt6 = r3;
            if (r3 == 0) {
                c2677Zt6 = w == -1 ? f(C5173jq1.O) : e(c1945Ss.g(w));
            }
            if (TX2.b(c2677Zt6, c2677Zt)) {
                c2677Zt2 = c2677Zt6;
                if (c1945Ss.O >= 2 && c1945Ss.g(1L) == 58 && (('a' <= (g = (char) c1945Ss.g(0L)) && g < '{') || ('A' <= g && g < '['))) {
                    if (w == 2) {
                        obj.j(c1945Ss, 3L);
                    } else {
                        obj.j(c1945Ss, 2L);
                    }
                }
            } else {
                c2677Zt2 = c2677Zt6;
            }
            c2677Zt3 = c2677Zt2;
        }
        boolean z3 = obj.O > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean K = c1945Ss.K();
            c2677Zt4 = d;
            if (K) {
                break;
            }
            long w2 = c1945Ss.w(c2677Zt5);
            if (w2 == -1) {
                o = c1945Ss.o(c1945Ss.O);
            } else {
                o = c1945Ss.o(w2);
                c1945Ss.readByte();
            }
            C2677Zt c2677Zt7 = e;
            if (o.equals(c2677Zt7)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || TX2.b(SK.S(arrayList), c2677Zt7)))) {
                        arrayList.add(o);
                    } else if ((!z2 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(TK.l(arrayList));
                    }
                }
            } else if (!o.equals(c2677Zt4) && !o.equals(C2677Zt.Q)) {
                arrayList.add(o);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                obj.W(c2677Zt3);
            }
            obj.W((C2677Zt) arrayList.get(i2));
        }
        if (obj.O == 0) {
            obj.W(c2677Zt4);
        }
        return new C5173jq1(obj.o(obj.O));
    }

    public static final C2677Zt e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("not a directory separator: ", b2));
    }

    public static final C2677Zt f(String str) {
        if (TX2.b(str, "/")) {
            return a;
        }
        if (TX2.b(str, "\\")) {
            return b;
        }
        throw new IllegalArgumentException(AbstractC5894mj.s("not a directory separator: ", str));
    }
}
