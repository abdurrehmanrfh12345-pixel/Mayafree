package defpackage;

/* loaded from: classes.dex */
public final class BB {
    public final String a;
    public final int b;
    public final boolean c;

    public BB(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BB)) {
            return false;
        }
        BB bb = (BB) obj;
        return TX2.b(this.a, bb.a) && this.b == bb.b && this.c == bb.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Told(text=");
        sb.append(this.a);
        sb.append(", shots=");
        sb.append(this.b);
        sb.append(", note=");
        return YK1.c(sb, this.c, ")");
    }
}
