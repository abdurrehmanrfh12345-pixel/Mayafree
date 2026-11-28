package defpackage;

/* renamed from: Jy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1036Jy1 extends MS2 {
    public final String b;
    public final NB1 c;
    public final long d;

    public C1036Jy1(String str, NB1 nb1, long j) {
        this.b = str;
        this.c = nb1;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036Jy1)) {
            return false;
        }
        C1036Jy1 c1036Jy1 = (C1036Jy1) obj;
        return TX2.b(this.b, c1036Jy1.b) && this.c == c1036Jy1.c && this.d == c1036Jy1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresenceChanged(id=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", lastSeenMs=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
