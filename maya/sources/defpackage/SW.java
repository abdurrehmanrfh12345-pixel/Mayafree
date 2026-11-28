package defpackage;

/* loaded from: classes2.dex */
public final class SW {
    public final Class a;
    public final int b;
    public final int c;

    public SW(int i, int i2, Class cls) {
        this.a = cls;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SW)) {
            return false;
        }
        SW sw = (SW) obj;
        return this.a == sw.a && this.b == sw.b && this.c == sw.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i2 = this.c;
        if (i2 == 0) {
            str = "direct";
        } else if (i2 == 1) {
            str = "provider";
        } else {
            if (i2 != 2) {
                throw new AssertionError(AbstractC4244g8.j("Unsupported injection: ", i2));
            }
            str = "deferred";
        }
        return AbstractC6454oy.g(sb, str, "}");
    }
}
