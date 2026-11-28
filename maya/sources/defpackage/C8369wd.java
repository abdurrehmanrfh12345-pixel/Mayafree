package defpackage;

/* renamed from: wd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8369wd {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public /* synthetic */ C8369wd(Object obj, int i, int i2, int i3) {
        this(obj, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, "");
    }

    public final C8869yd a(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (i == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first".toString());
        }
        return new C8869yd(this.a, this.b, i, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8369wd)) {
            return false;
        }
        C8369wd c8369wd = (C8369wd) obj;
        return TX2.b(this.a, c8369wd.a) && this.b == c8369wd.b && this.c == c8369wd.c && TX2.b(this.d, c8369wd.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return AT0.j(sb, this.d, ')');
    }

    public C8369wd(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
