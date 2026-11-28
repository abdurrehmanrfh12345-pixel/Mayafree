package defpackage;

/* renamed from: Zi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2634Zi0 extends MS2 {
    public final String b;
    public final String c;
    public final int d;

    public C2634Zi0(String str, int i, String str2) {
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2634Zi0)) {
            return false;
        }
        C2634Zi0 c2634Zi0 = (C2634Zi0) obj;
        return TX2.b(this.b, c2634Zi0.b) && TX2.b(this.c, c2634Zi0.c) && this.d == c2634Zi0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC2628Zg2.i(this.b.hashCode() * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(sha=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.c);
        sb.append(", files=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
