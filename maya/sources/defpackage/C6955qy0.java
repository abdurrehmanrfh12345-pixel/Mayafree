package defpackage;

/* renamed from: qy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6955qy0 {
    public final String a;
    public final long b;
    public final long c;

    public C6955qy0(long j, long j2, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6955qy0)) {
            return false;
        }
        C6955qy0 c6955qy0 = (C6955qy0) obj;
        return TX2.b(this.a, c6955qy0.a) && this.b == c6955qy0.b && this.c == c6955qy0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(key=");
        sb.append(this.a);
        sb.append(", turn=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
