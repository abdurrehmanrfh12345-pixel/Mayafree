package defpackage;

/* loaded from: classes.dex */
public final class TY {
    public final String a;
    public final long b;

    public TY(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TY)) {
            return false;
        }
        TY ty = (TY) obj;
        return TX2.b(this.a, ty.a) && this.b == ty.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Doc(fileName=");
        sb.append(this.a);
        sb.append(", modifiedAt=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
