package defpackage;

/* renamed from: Sp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1933Sp {
    public final boolean a;
    public final String b;
    public final boolean c;

    public C1933Sp(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1933Sp)) {
            return false;
        }
        C1933Sp c1933Sp = (C1933Sp) obj;
        return this.a == c1933Sp.a && TX2.b(this.b, c1933Sp.b) && this.c == c1933Sp.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", unverified=");
        return YK1.c(sb, this.c, ")");
    }
}
