package defpackage;

/* renamed from: Qw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1754Qw0 extends AX2 {
    public final int b;
    public final String c;

    public C1754Qw0(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1754Qw0)) {
            return false;
        }
        C1754Qw0 c1754Qw0 = (C1754Qw0) obj;
        return this.b == c1754Qw0.b && TX2.b(this.c, c1754Qw0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpError(status=");
        sb.append(this.b);
        sb.append(", body=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
