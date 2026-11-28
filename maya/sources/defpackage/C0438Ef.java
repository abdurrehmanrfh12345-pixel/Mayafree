package defpackage;

/* renamed from: Ef, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0438Ef extends AbstractC0854If {
    public final String a;
    public final String b;

    public C0438Ef(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0438Ef)) {
            return false;
        }
        C0438Ef c0438Ef = (C0438Ef) obj;
        return TX2.b(this.a, c0438Ef.a) && TX2.b(this.b, c0438Ef.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NoShare(app=");
        sb.append(this.a);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
