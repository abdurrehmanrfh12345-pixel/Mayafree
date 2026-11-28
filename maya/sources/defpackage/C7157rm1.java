package defpackage;

/* renamed from: rm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7157rm1 {
    public final String a;
    public final String b;

    public C7157rm1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7157rm1)) {
            return false;
        }
        C7157rm1 c7157rm1 = (C7157rm1) obj;
        return TX2.b(this.a, c7157rm1.a) && TX2.b(this.b, c7157rm1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(name=");
        sb.append(this.a);
        sb.append(", number=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
