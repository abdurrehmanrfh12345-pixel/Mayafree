package defpackage;

/* renamed from: yd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8869yd {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public C8869yd(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i > i2) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8869yd)) {
            return false;
        }
        C8869yd c8869yd = (C8869yd) obj;
        return TX2.b(this.a, c8869yd.a) && this.b == c8869yd.b && this.c == c8869yd.c && TX2.b(this.d, c8869yd.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return AT0.j(sb, this.d, ')');
    }

    public C8869yd(Object obj, int i, int i2) {
        this(obj, i, i2, "");
    }
}
