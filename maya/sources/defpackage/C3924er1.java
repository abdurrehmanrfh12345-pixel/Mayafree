package defpackage;

/* renamed from: er1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3924er1 {
    public final String a;
    public final String b;
    public final String c;

    public C3924er1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3924er1)) {
            return false;
        }
        C3924er1 c3924er1 = (C3924er1) obj;
        return TX2.b(this.a, c3924er1.a) && TX2.b(this.b, c3924er1.b) && TX2.b(this.c, c3924er1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Saved(name=");
        sb.append(this.a);
        sb.append(", where=");
        sb.append(this.b);
        sb.append(", uri=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
