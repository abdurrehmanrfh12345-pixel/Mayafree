package defpackage;

/* renamed from: zn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9160zn0 {
    public final String a;
    public final String b;
    public final String c;

    public C9160zn0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9160zn0)) {
            return false;
        }
        C9160zn0 c9160zn0 = (C9160zn0) obj;
        return TX2.b(this.a, c9160zn0.a) && TX2.b(this.b, c9160zn0.b) && TX2.b(this.c, c9160zn0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chan(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", words=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
