package defpackage;

/* loaded from: classes.dex */
public final class EE1 {
    public final Long a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ EE1(Long l, boolean z, int i) {
        this(l, (i & 2) != 0 ? false : z, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EE1)) {
            return false;
        }
        EE1 ee1 = (EE1) obj;
        return TX2.b(this.a, ee1.a) && this.b == ee1.b && this.c == ee1.c;
    }

    public final int hashCode() {
        Long l = this.a;
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.h((l == null ? 0 : l.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hint(waitMs=");
        sb.append(this.a);
        sb.append(", daily=");
        sb.append(this.b);
        sb.append(", neverOnThisTier=");
        return YK1.c(sb, this.c, ")");
    }

    public EE1(Long l, boolean z, boolean z2) {
        this.a = l;
        this.b = z;
        this.c = z2;
    }
}
