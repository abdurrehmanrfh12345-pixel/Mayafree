package defpackage;

/* loaded from: classes.dex */
public final class U70 {
    public final String a;
    public final long b;
    public final long c;

    public U70(long j, long j2, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U70)) {
            return false;
        }
        U70 u70 = (U70) obj;
        return TX2.b(this.a, u70.a) && this.b == u70.b && this.c == u70.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(personId=");
        sb.append(this.a);
        sb.append(", turn=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
