package defpackage;

import java.util.Collections;
import java.util.List;

/* renamed from: nk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6151nk2 {
    public final C9119zd a;
    public final long b;
    public final C2332Wk2 c;
    public final InterfaceC8641xi1 d;
    public final C4654hl2 e;
    public long f;
    public final C9119zd g;
    public final C0669Gk2 h;
    public final C2436Xk2 i;

    public C6151nk2(C0669Gk2 c0669Gk2, InterfaceC8641xi1 interfaceC8641xi1, C2436Xk2 c2436Xk2, C4654hl2 c4654hl2) {
        C9119zd c9119zd = c0669Gk2.a;
        C2332Wk2 c2332Wk2 = c2436Xk2 != null ? c2436Xk2.a : null;
        long j = c0669Gk2.b;
        this.a = c9119zd;
        this.b = j;
        this.c = c2332Wk2;
        this.d = interfaceC8641xi1;
        this.e = c4654hl2;
        this.f = j;
        this.g = c9119zd;
        this.h = c0669Gk2;
        this.i = c2436Xk2;
    }

    public final List a(InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (!C4904il2.b(this.f)) {
            return TK.m(new EL("", 0), new C7585tU1(C4904il2.e(this.f), C4904il2.e(this.f)));
        }
        InterfaceC8222w20 interfaceC8222w20 = (InterfaceC8222w20) interfaceC0543Ff0.l(this);
        if (interfaceC8222w20 != null) {
            return Collections.singletonList(interfaceC8222w20);
        }
        return null;
    }

    public final Integer b() {
        C2332Wk2 c2332Wk2 = this.c;
        if (c2332Wk2 == null) {
            return null;
        }
        int d = C4904il2.d(this.f);
        InterfaceC8641xi1 interfaceC8641xi1 = this.d;
        return Integer.valueOf(interfaceC8641xi1.e(c2332Wk2.e(c2332Wk2.f(interfaceC8641xi1.g(d)), true)));
    }

    public final Integer c() {
        C2332Wk2 c2332Wk2 = this.c;
        if (c2332Wk2 == null) {
            return null;
        }
        int e = C4904il2.e(this.f);
        InterfaceC8641xi1 interfaceC8641xi1 = this.d;
        return Integer.valueOf(interfaceC8641xi1.e(c2332Wk2.i(c2332Wk2.f(interfaceC8641xi1.g(e)))));
    }

    public final Integer d() {
        int length;
        C2332Wk2 c2332Wk2 = this.c;
        if (c2332Wk2 == null) {
            return null;
        }
        int q = q();
        while (true) {
            C9119zd c9119zd = this.a;
            if (q < c9119zd.N.length()) {
                int length2 = this.g.N.length() - 1;
                if (q <= length2) {
                    length2 = q;
                }
                long l = c2332Wk2.l(length2);
                int i = C4904il2.c;
                int i2 = (int) (l & 4294967295L);
                if (i2 > q) {
                    length = this.d.e(i2);
                    break;
                }
                q++;
            } else {
                length = c9119zd.N.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int i;
        C2332Wk2 c2332Wk2 = this.c;
        if (c2332Wk2 == null) {
            return null;
        }
        int q = q();
        while (true) {
            if (q <= 0) {
                i = 0;
                break;
            }
            int length = this.g.N.length() - 1;
            if (q <= length) {
                length = q;
            }
            long l = c2332Wk2.l(length);
            int i2 = C4904il2.c;
            int i3 = (int) (l >> 32);
            if (i3 < q) {
                i = this.d.e(i3);
                break;
            }
            q--;
        }
        return Integer.valueOf(i);
    }

    public final boolean f() {
        C2332Wk2 c2332Wk2 = this.c;
        return (c2332Wk2 != null ? c2332Wk2.j(q()) : null) != EnumC6546pK1.O;
    }

    public final int g(C2332Wk2 c2332Wk2, int i) {
        int q = q();
        C4654hl2 c4654hl2 = this.e;
        if (c4654hl2.a == null) {
            c4654hl2.a = Float.valueOf(c2332Wk2.c(q).a);
        }
        int f = c2332Wk2.f(q) + i;
        if (f < 0) {
            return 0;
        }
        C2091Uc1 c2091Uc1 = c2332Wk2.b;
        if (f >= c2091Uc1.f) {
            return this.g.N.length();
        }
        float b = c2091Uc1.b(f) - 1;
        Float f2 = c4654hl2.a;
        float floatValue = f2.floatValue();
        if ((f() && floatValue >= c2332Wk2.h(f)) || (!f() && floatValue <= c2332Wk2.g(f))) {
            return c2332Wk2.e(f, true);
        }
        return this.d.e(c2091Uc1.e(HO2.a(f2.floatValue(), b)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(C2436Xk2 c2436Xk2, int i) {
        WF1 wf1;
        GD0 gd0 = c2436Xk2.b;
        if (gd0 != null) {
            GD0 gd02 = c2436Xk2.c;
            wf1 = gd02 != null ? gd02.N(gd0, true) : null;
        }
        wf1 = WF1.e;
        long j = this.h.b;
        int i2 = C4904il2.c;
        InterfaceC8641xi1 interfaceC8641xi1 = this.d;
        int g = interfaceC8641xi1.g((int) (j & 4294967295L));
        C2332Wk2 c2332Wk2 = c2436Xk2.a;
        WF1 c = c2332Wk2.c(g);
        return interfaceC8641xi1.e(c2332Wk2.b.e(HO2.a(c.a, (C5716m02.b(wf1.e()) * i) + c.b)));
    }

    public final void i() {
        C9119zd c9119zd = this.g;
        C4654hl2 c4654hl2 = this.e;
        c4654hl2.a = null;
        if (c9119zd.N.length() > 0) {
            if (f()) {
                c4654hl2.a = null;
                if (c9119zd.N.length() > 0) {
                    String str = c9119zd.N;
                    long j = this.f;
                    int i = C4904il2.c;
                    int c = X03.c((int) (j & 4294967295L), str);
                    if (c != -1) {
                        p(c, c);
                        return;
                    }
                    return;
                }
                return;
            }
            c4654hl2.a = null;
            if (c9119zd.N.length() > 0) {
                String str2 = c9119zd.N;
                long j2 = this.f;
                int i2 = C4904il2.c;
                int b = X03.b((int) (j2 & 4294967295L), str2);
                if (b != -1) {
                    p(b, b);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        C9119zd c9119zd = this.g;
        if (c9119zd.N.length() > 0) {
            int d = C4904il2.d(this.f);
            String str = c9119zd.N;
            int b = W03.b(d, str);
            if (b == C4904il2.d(this.f) && b != str.length()) {
                b = W03.b(b + 1, str);
            }
            p(b, b);
        }
    }

    public final void k() {
        this.e.a = null;
        C9119zd c9119zd = this.g;
        if (c9119zd.N.length() > 0) {
            int e = C4904il2.e(this.f);
            String str = c9119zd.N;
            int c = W03.c(e, str);
            if (c == C4904il2.e(this.f) && c != 0) {
                c = W03.c(c - 1, str);
            }
            p(c, c);
        }
    }

    public final void l() {
        C9119zd c9119zd = this.g;
        C4654hl2 c4654hl2 = this.e;
        c4654hl2.a = null;
        if (c9119zd.N.length() > 0) {
            if (f()) {
                c4654hl2.a = null;
                if (c9119zd.N.length() > 0) {
                    String str = c9119zd.N;
                    long j = this.f;
                    int i = C4904il2.c;
                    int b = X03.b((int) (j & 4294967295L), str);
                    if (b != -1) {
                        p(b, b);
                        return;
                    }
                    return;
                }
                return;
            }
            c4654hl2.a = null;
            if (c9119zd.N.length() > 0) {
                String str2 = c9119zd.N;
                long j2 = this.f;
                int i2 = C4904il2.c;
                int c = X03.c((int) (j2 & 4294967295L), str2);
                if (c != -1) {
                    p(c, c);
                }
            }
        }
    }

    public final void m() {
        Integer b;
        this.e.a = null;
        if (this.g.N.length() <= 0 || (b = b()) == null) {
            return;
        }
        int intValue = b.intValue();
        p(intValue, intValue);
    }

    public final void n() {
        Integer c;
        this.e.a = null;
        if (this.g.N.length() <= 0 || (c = c()) == null) {
            return;
        }
        int intValue = c.intValue();
        p(intValue, intValue);
    }

    public final void o() {
        if (this.g.N.length() > 0) {
            int i = C4904il2.c;
            this.f = JO2.a((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void p(int i, int i2) {
        this.f = JO2.a(i, i2);
    }

    public final int q() {
        long j = this.f;
        int i = C4904il2.c;
        return this.d.g((int) (j & 4294967295L));
    }
}
