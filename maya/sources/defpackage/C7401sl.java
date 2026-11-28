package defpackage;

/* renamed from: sl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7401sl {
    public final C2645Zl a;
    public final C1393Nk b;
    public final int c;

    public C7401sl(C2645Zl c2645Zl, C1393Nk c1393Nk, int i) {
        this.a = c2645Zl;
        this.b = c1393Nk;
        this.c = i;
    }

    public static C4526hF2 a() {
        C4526hF2 c4526hF2 = new C4526hF2(9);
        c4526hF2.Q = -1;
        c4526hF2.P = C1393Nk.a().g();
        c4526hF2.O = C2645Zl.a().j();
        return c4526hF2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7401sl)) {
            return false;
        }
        C7401sl c7401sl = (C7401sl) obj;
        return this.a.equals(c7401sl.a) && this.b.equals(c7401sl.b) && this.c == c7401sl.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSpec{videoSpec=");
        sb.append(this.a);
        sb.append(", audioSpec=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return AbstractC5894mj.m(sb, this.c, "}");
    }
}
