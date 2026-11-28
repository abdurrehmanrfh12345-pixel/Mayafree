package defpackage;

/* renamed from: Xn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2448Xn2 {
    public final String a;
    public final String b;

    public C2448Xn2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2448Xn2)) {
            return false;
        }
        C2448Xn2 c2448Xn2 = (C2448Xn2) obj;
        return TX2.b(this.a, c2448Xn2.a) && TX2.b(this.b, c2448Xn2.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Angle(label=");
        sb.append(this.a);
        sb.append(", query=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
