package defpackage;

/* renamed from: dk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3644dk {
    public final String a;
    public final String b;

    public C3644dk(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3644dk)) {
            return false;
        }
        C3644dk c3644dk = (C3644dk) obj;
        return TX2.b(this.a, c3644dk.a) && TX2.b(this.b, c3644dk.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fact(text=");
        sb.append(this.a);
        sb.append(", type=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
