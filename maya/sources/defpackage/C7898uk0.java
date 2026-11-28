package defpackage;

/* renamed from: uk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7898uk0 {
    public final String a;
    public final String b;

    public C7898uk0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7898uk0)) {
            return false;
        }
        C7898uk0 c7898uk0 = (C7898uk0) obj;
        return TX2.b(this.a, c7898uk0.a) && TX2.b(this.b, c7898uk0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Take(phrase=");
        sb.append(this.a);
        sb.append(", how=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
