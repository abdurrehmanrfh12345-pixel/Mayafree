package defpackage;

/* loaded from: classes.dex */
public final class ET {
    public final String a;
    public final String b;

    public ET(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.b + " of " + this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ET)) {
            return false;
        }
        ET et = (ET) obj;
        return TX2.b(this.a, et.a) && TX2.b(this.b, et.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(reference=");
        sb.append(this.a);
        sb.append(", online=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
