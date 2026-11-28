package defpackage;

/* renamed from: sD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7268sD2 {
    public final String a;
    public final String b;

    public C7268sD2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7268sD2)) {
            return false;
        }
        C7268sD2 c7268sD2 = (C7268sD2) obj;
        return TX2.b(this.a, c7268sD2.a) && TX2.b(this.b, c7268sD2.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(text=");
        sb.append(this.a);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
