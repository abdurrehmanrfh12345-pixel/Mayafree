package defpackage;

/* renamed from: Qw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1756Qw2 {
    public final boolean a;
    public final String b;
    public final boolean c;

    public C1756Qw2(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1756Qw2)) {
            return false;
        }
        C1756Qw2 c1756Qw2 = (C1756Qw2) obj;
        return this.a == c1756Qw2.a && TX2.b(this.b, c1756Qw2.b) && this.c == c1756Qw2.c;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Gate(allowed=");
        sb.append(this.a);
        sb.append(", refusal=");
        sb.append(this.b);
        sb.append(", lock=");
        return YK1.c(sb, this.c, ")");
    }
}
