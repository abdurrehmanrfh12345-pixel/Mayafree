package defpackage;

/* renamed from: wn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8412wn2 {
    public final boolean a;
    public final int b;
    public final String c;
    public final boolean d;

    public C8412wn2(int i, String str, boolean z, boolean z2) {
        this.a = z;
        this.b = i;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8412wn2)) {
            return false;
        }
        C8412wn2 c8412wn2 = (C8412wn2) obj;
        return this.a == c8412wn2.a && this.b == c8412wn2.b && TX2.b(this.c, c8412wn2.c) && this.d == c8412wn2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC3637di0.i(this.b, Boolean.hashCode(this.a) * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisarmDecision(allowed=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(AbstractC2628Zg2.C(this.b));
        sb.append(", spoken=");
        sb.append(this.c);
        sb.append(", intrusion=");
        return YK1.c(sb, this.d, ")");
    }
}
