package defpackage;

/* renamed from: aK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2789aK0 {
    public final String a;
    public final String b;
    public final long c;
    public final int d;

    public C2789aK0(int i, long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2789aK0)) {
            return false;
        }
        C2789aK0 c2789aK0 = (C2789aK0) obj;
        return TX2.b(this.a, c2789aK0.a) && TX2.b(this.b, c2789aK0.b) && this.c == c2789aK0.c && this.d == c2789aK0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Want(token=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", offset=");
        sb.append(this.c);
        sb.append(", max=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
