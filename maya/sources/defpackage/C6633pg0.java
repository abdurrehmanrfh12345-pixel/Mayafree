package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: pg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6633pg0 {
    public final String a;
    public final C4007fB1 b;
    public final ArrayList c;
    public int d;

    public /* synthetic */ C6633pg0() {
        this("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
    }

    public final List a() {
        return AbstractC3830eU.b(f()) ? H30.N : this.b.g();
    }

    public final C5256kA1 b(int i) {
        if (AbstractC3830eU.b(f())) {
            return null;
        }
        C4007fB1 c4007fB1 = this.b;
        ArrayList g = c4007fB1.g();
        if (!g.contains(Integer.valueOf(i))) {
            return null;
        }
        String p = C7363sb1.p(c4007fB1, i, g);
        int i2 = c4007fB1.b;
        c4007fB1.h(i);
        String d = CJ2.d(i);
        int i3 = c4007fB1.i;
        C5256kA1 c5256kA1 = new C5256kA1(i, i3 == 0 ? 0 : c4007fB1.k[i3 - 1], i2, p, d);
        this.c.add(c5256kA1);
        return c5256kA1;
    }

    public final C5256kA1 c(String str) {
        int i = this.b.i(str);
        if (i == 0) {
            return null;
        }
        return b(i);
    }

    public final void d(int i) {
        if (AbstractC3830eU.b(f())) {
            return;
        }
        this.d = i;
    }

    public final String e() {
        int f = f();
        return !AbstractC3830eU.b(f) ? "*" : AbstractC3830eU.a(f) ? "1/2-1/2" : g() == 0 ? "1-0" : "0-1";
    }

    public final int f() {
        if (this.d >= 0) {
            return 7;
        }
        C4007fB1 c4007fB1 = this.b;
        if (c4007fB1.g().isEmpty()) {
            return c4007fB1.e() ? 2 : 3;
        }
        if (c4007fB1.f()) {
            return 6;
        }
        int i = c4007fB1.e;
        if (i >= 100) {
            return 4;
        }
        int i2 = c4007fB1.q - 1;
        int i3 = 0;
        int max = Math.max(0, i2 - i);
        while (i2 >= max) {
            if (c4007fB1.p[i2] == c4007fB1.g) {
                i3++;
            }
            i2--;
        }
        return i3 >= 3 ? 5 : 1;
    }

    public final int g() {
        int i;
        int C = AbstractC8195vw.C(f());
        if (C == 1) {
            i = this.b.b;
        } else {
            if (C != 6) {
                return -1;
            }
            i = this.d;
        }
        return i ^ 1;
    }

    public C6633pg0(String str) {
        this.a = str;
        C4007fB1 g = AbstractC7582tT2.g(str);
        if (g != null) {
            this.b = g;
            this.c = new ArrayList();
            this.d = -1;
            return;
        }
        throw new IllegalStateException("bad start FEN".toString());
    }
}
