package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: bI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3031bI {
    public static ZH d;
    public static volatile long f;
    public static boolean g;
    public static boolean h;
    public static volatile long j;
    public static final C6534pH1 k;
    public static final C6534pH1 l;
    public static final C6534pH1 m;
    public static final C6534pH1 n;
    public static final C3031bI a = new Object();
    public static final C3886ei b = new C3886ei();
    public static long c = 1;
    public static final StringBuilder e = new StringBuilder();
    public static final CopyOnWriteArraySet i = new CopyOnWriteArraySet();

    /* JADX WARN: Type inference failed for: r0v0, types: [bI, java.lang.Object] */
    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        k = new C6534pH1("^<{3,}\\s*SEARCH\\s*$", enumC6784qH1);
        l = new C6534pH1("^={3,}\\s*$");
        m = new C6534pH1("^>{3,}\\s*REPLACE\\s*$", enumC6784qH1);
        n = new C6534pH1("^(?:[-*>]\\s*)?(?:[0-9]+[.)]\\s*)?\\**\\s*(LIST|READ|LINES|GREP|WRITE|DELETE|NOTE|REMEMBER|ASK|DONE|SEARCH_WEB|READ_URL|RUN|LOOK|PLAN|STEP_DONE)\\b", enumC6784qH1);
    }

    public static void b() {
        j++;
        Iterator it = i.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0439Ef0) it.next()).a();
            } catch (Throwable unused) {
            }
        }
    }

    public static ZH c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        boolean z = g;
        ZH zh = ZH.P;
        ZH zh2 = ZH.Q;
        if (z) {
            if (!m.e(obj)) {
                return l.e(obj) ? zh2 : zh;
            }
            g = false;
            return zh2;
        }
        if (h) {
            if (!AbstractC2396Xa2.u(obj, "```", false)) {
                return zh;
            }
            h = false;
            return zh2;
        }
        if (k.e(obj)) {
            g = true;
            return zh2;
        }
        if (AbstractC2396Xa2.u(obj, "```", false)) {
            h = true;
            return zh2;
        }
        if (!n.a(obj)) {
            return ZH.O;
        }
        AbstractC2396Xa2.u(obj.toUpperCase(Locale.ROOT), "WRITE", false);
        return zh2;
    }

    public static void e(ZH zh, String str) {
        String obj = AbstractC1564Pa2.u0(str).toString();
        C3886ei c3886ei = b;
        long j2 = c;
        c = 1 + j2;
        c3886ei.h(new C2780aI(j2, zh, obj));
        f += obj.length() + 1;
        while (true) {
            C3886ei c3886ei2 = b;
            if (c3886ei2.P <= 600) {
                return;
            } else {
                c3886ei2.o();
            }
        }
    }

    public final void a(ZH zh, String str, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (str.length() == 0) {
            return;
        }
        ZH zh2 = d;
        if (zh2 != null && zh2 != zh) {
            g();
        }
        d = zh;
        String s = AbstractC2396Xa2.s(str, "\r\n", "\n", false);
        while (true) {
            int K = AbstractC1564Pa2.K(s, '\n', 0, false, 6);
            StringBuilder sb = e;
            if (K < 0) {
                sb.append(s);
                return;
            }
            sb.append((CharSequence) s, 0, K);
            String sb2 = sb.toString();
            e((ZH) interfaceC0543Ff0.l(sb2), sb2);
            sb.setLength(0);
            s = s.substring(K + 1);
        }
    }

    public final synchronized void d() {
        b.clear();
        e.setLength(0);
        d = null;
        g = false;
        h = false;
        f = 0L;
        b();
    }

    public final void f(String str) {
        h(ZH.S, str);
    }

    public final synchronized void g() {
        try {
            ZH zh = d;
            if (zh != null) {
                StringBuilder sb = e;
                if (sb.length() > 0) {
                    String sb2 = sb.toString();
                    if (zh == ZH.O) {
                        zh = c(sb2);
                    }
                    e(zh, sb2);
                }
            }
            e.setLength(0);
            d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h(ZH zh, String str) {
        try {
            g();
            Iterator it = AbstractC1564Pa2.d0(str, new char[]{'\n'}, 0, 6).iterator();
            while (it.hasNext()) {
                e(zh, (String) it.next());
            }
            if (zh == ZH.T || zh == ZH.S || zh == ZH.U) {
                try {
                    C7539tJ.a.e(str);
                } catch (Throwable unused) {
                }
            }
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(String str) {
        h(ZH.R, str);
    }

    public final void j(String str) {
        h(ZH.T, str);
    }

    public final void k(String str) {
        h(ZH.Q, str);
    }
}
