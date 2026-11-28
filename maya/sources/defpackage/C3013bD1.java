package defpackage;

/* renamed from: bD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3013bD1 {
    public final String a;
    public final String b;

    public C3013bD1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3013bD1)) {
            return false;
        }
        C3013bD1 c3013bD1 = (C3013bD1) obj;
        return TX2.b(this.a, c3013bD1.a) && TX2.b(this.b, c3013bD1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Found(key=");
        sb.append(this.a);
        sb.append(", value=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
