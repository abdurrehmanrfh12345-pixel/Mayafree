package defpackage;

/* renamed from: e82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3745e82 extends AbstractC4247g82 {
    public final String a;
    public final String b;

    public C3745e82(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3745e82)) {
            return false;
        }
        C3745e82 c3745e82 = (C3745e82) obj;
        return TX2.b(this.a, c3745e82.a) && TX2.b(this.b, c3745e82.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exhausted(reason=");
        sb.append(this.a);
        sb.append(", body=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
