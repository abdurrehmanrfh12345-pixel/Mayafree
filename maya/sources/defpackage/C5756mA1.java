package defpackage;

/* renamed from: mA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5756mA1 {
    public final String a;
    public final String b;

    public C5756mA1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5756mA1)) {
            return false;
        }
        C5756mA1 c5756mA1 = (C5756mA1) obj;
        return TX2.b(this.a, c5756mA1.a) && TX2.b(this.b, c5756mA1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerRef(id=");
        sb.append(this.a);
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
