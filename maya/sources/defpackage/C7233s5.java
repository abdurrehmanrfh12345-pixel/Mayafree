package defpackage;

/* renamed from: s5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7233s5 {
    public final String a;
    public final String b;
    public final String c;

    public C7233s5(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7233s5)) {
            return false;
        }
        C7233s5 c7233s5 = (C7233s5) obj;
        return TX2.b(this.a, c7233s5.a) && TX2.b(this.b, c7233s5.b) && TX2.b(this.c, c7233s5.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Block(path=");
        sb.append(this.a);
        sb.append(", search=");
        sb.append(this.b);
        sb.append(", replace=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
