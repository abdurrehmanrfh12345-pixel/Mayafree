package defpackage;

/* renamed from: wz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8460wz2 {
    public final long a;
    public final String b;

    public C8460wz2(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8460wz2)) {
            return false;
        }
        C8460wz2 c8460wz2 = (C8460wz2) obj;
        return this.a == c8460wz2.a && TX2.b(this.b, c8460wz2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(at=");
        sb.append(this.a);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
