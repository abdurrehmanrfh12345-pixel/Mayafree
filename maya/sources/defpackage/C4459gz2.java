package defpackage;

/* renamed from: gz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4459gz2 {
    public final EnumC4208fz2 a;
    public final boolean b;
    public final String c;

    public C4459gz2(EnumC4208fz2 enumC4208fz2, boolean z, String str) {
        this.a = enumC4208fz2;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4459gz2)) {
            return false;
        }
        C4459gz2 c4459gz2 = (C4459gz2) obj;
        return this.a == c4459gz2.a && this.b == c4459gz2.b && TX2.b(this.c, c4459gz2.c);
    }

    public final int hashCode() {
        EnumC4208fz2 enumC4208fz2 = this.a;
        return this.c.hashCode() + AbstractC2628Zg2.h((enumC4208fz2 == null ? 0 : enumC4208fz2.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Check(cause=");
        sb.append(this.a);
        sb.append(", show=");
        sb.append(this.b);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
