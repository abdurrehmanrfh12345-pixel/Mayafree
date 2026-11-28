package defpackage;

/* renamed from: sY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7351sY1 extends AbstractC7601tY1 {
    public final int a;
    public final String b;
    public final boolean c;

    public C7351sY1(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7351sY1)) {
            return false;
        }
        C7351sY1 c7351sY1 = (C7351sY1) obj;
        return this.a == c7351sY1.a && TX2.b(this.b, c7351sY1.b) && this.c == c7351sY1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(index=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", exact=");
        return YK1.c(sb, this.c, ")");
    }
}
