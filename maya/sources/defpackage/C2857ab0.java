package defpackage;

/* renamed from: ab0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2857ab0 {
    public final int a;
    public final boolean b;
    public final String c;

    public C2857ab0(String str, int i, boolean z) {
        this.a = i;
        this.b = z;
        this.c = str;
    }

    public final boolean a() {
        return this.a == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2857ab0)) {
            return false;
        }
        C2857ab0 c2857ab0 = (C2857ab0) obj;
        return this.a == c2857ab0.a && this.b == c2857ab0.b && TX2.b(this.c, c2857ab0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(AbstractC8195vw.C(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "GOOGLE_SIGN_IN" : "ORDINARY" : "FINAL");
        sb.append(", ask=");
        sb.append(this.b);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
