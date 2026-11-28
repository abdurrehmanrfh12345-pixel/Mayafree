package defpackage;

/* loaded from: classes.dex */
public final class FD2 {
    public final String a;
    public final String b;

    public FD2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FD2)) {
            return false;
        }
        FD2 fd2 = (FD2) obj;
        return TX2.b(this.a, fd2.a) && TX2.b(this.b, fd2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Compiled(summary=");
        sb.append(this.a);
        sb.append(", body=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
