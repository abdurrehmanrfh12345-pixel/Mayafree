package defpackage;

/* renamed from: zf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9127zf {
    public final String a;
    public final String b;

    public C9127zf(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9127zf)) {
            return false;
        }
        C9127zf c9127zf = (C9127zf) obj;
        return TX2.b(this.a, c9127zf.a) && TX2.b(this.b, c9127zf.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppEntry(pkg=");
        sb.append(this.a);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
