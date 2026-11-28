package defpackage;

/* renamed from: bR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3067bR {
    public final String a;
    public final String b;

    public C3067bR(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3067bR)) {
            return false;
        }
        C3067bR c3067bR = (C3067bR) obj;
        return TX2.b(this.a, c3067bR.a) && TX2.b(this.b, c3067bR.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Contact(name=");
        sb.append(this.a);
        sb.append(", number=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
