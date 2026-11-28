package defpackage;

/* renamed from: Tl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2023Tl1 {
    public final String a;
    public final String b;

    public C2023Tl1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2023Tl1)) {
            return false;
        }
        C2023Tl1 c2023Tl1 = (C2023Tl1) obj;
        return TX2.b(this.a, c2023Tl1.a) && TX2.b(this.b, c2023Tl1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(name=");
        sb.append(this.a);
        sb.append(", role=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
