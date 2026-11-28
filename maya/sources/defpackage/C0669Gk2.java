package defpackage;

/* renamed from: Gk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0669Gk2 {
    public final C9119zd a;
    public final long b;
    public final C4904il2 c;

    static {
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
    }

    public C0669Gk2(C9119zd c9119zd, long j, C4904il2 c4904il2) {
        this.a = c9119zd;
        this.b = JO2.c(c9119zd.N.length(), j);
        this.c = c4904il2 != null ? new C4904il2(JO2.c(c9119zd.N.length(), c4904il2.a)) : null;
    }

    public static C0669Gk2 a(C0669Gk2 c0669Gk2, C9119zd c9119zd, long j, int i) {
        if ((i & 1) != 0) {
            c9119zd = c0669Gk2.a;
        }
        if ((i & 2) != 0) {
            j = c0669Gk2.b;
        }
        C4904il2 c4904il2 = (i & 4) != 0 ? c0669Gk2.c : null;
        c0669Gk2.getClass();
        return new C0669Gk2(c9119zd, j, c4904il2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0669Gk2)) {
            return false;
        }
        C0669Gk2 c0669Gk2 = (C0669Gk2) obj;
        return C4904il2.a(this.b, c0669Gk2.b) && TX2.b(this.c, c0669Gk2.c) && TX2.b(this.a, c0669Gk2.a);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        int i = C4904il2.c;
        int b = YK1.b(this.b, hashCode, 31);
        C4904il2 c4904il2 = this.c;
        return b + (c4904il2 != null ? Long.hashCode(c4904il2.a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.a) + "', selection=" + ((Object) C4904il2.g(this.b)) + ", composition=" + this.c + ')';
    }

    public C0669Gk2(long j, int i, String str) {
        this(new C9119zd(6, (i & 1) != 0 ? "" : str, null), (i & 2) != 0 ? C4904il2.b : j, (C4904il2) null);
    }
}
