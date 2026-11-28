package defpackage;

/* renamed from: cb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3358cb0 {
    public final int a;
    public final String b;
    public final String c;

    public C3358cb0(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3358cb0)) {
            return false;
        }
        C3358cb0 c3358cb0 = (C3358cb0) obj;
        return this.a == c3358cb0.a && TX2.b(this.b, c3358cb0.b) && TX2.b(this.c, c3358cb0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(level=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "PROBLEM" : "WARN" : "GOOD");
        sb.append(", area=");
        sb.append(this.b);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
