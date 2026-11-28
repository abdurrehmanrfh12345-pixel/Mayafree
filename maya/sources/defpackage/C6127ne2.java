package defpackage;

/* renamed from: ne2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6127ne2 {
    public final String a;
    public final String b;
    public final String c;
    public final double d;
    public final double e;
    public final boolean f;
    public final String g;

    public C6127ne2(String str, String str2, String str3, double d, double d2, boolean z, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = z;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6127ne2)) {
            return false;
        }
        C6127ne2 c6127ne2 = (C6127ne2) obj;
        return TX2.b(this.a, c6127ne2.a) && TX2.b(this.b, c6127ne2.b) && TX2.b(this.c, c6127ne2.c) && Double.compare(this.d, c6127ne2.d) == 0 && Double.compare(this.e, c6127ne2.e) == 0 && this.f == c6127ne2.f && TX2.b(this.g, c6127ne2.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.g(this.e, AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Push(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", category=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", updatedAt=");
        sb.append(this.e);
        sb.append(", deleted=");
        sb.append(this.f);
        sb.append(", source=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
