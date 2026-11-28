package defpackage;

/* renamed from: Lw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1234Lw0 extends AbstractC8848yX2 {
    public final String a;
    public final String b;

    public C1234Lw0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1234Lw0)) {
            return false;
        }
        C1234Lw0 c1234Lw0 = (C1234Lw0) obj;
        return TX2.b(this.a, c1234Lw0.a) && TX2.b(this.b, c1234Lw0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(error=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
