package defpackage;

/* renamed from: nm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6158nm1 {
    public final String a;
    public final String b;

    public C6158nm1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6158nm1)) {
            return false;
        }
        C6158nm1 c6158nm1 = (C6158nm1) obj;
        return TX2.b(this.a, c6158nm1.a) && TX2.b(this.b, c6158nm1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Link(label=");
        sb.append(this.a);
        sb.append(", url=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
