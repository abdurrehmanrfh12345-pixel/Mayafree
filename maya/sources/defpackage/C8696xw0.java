package defpackage;

/* renamed from: xw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8696xw0 {
    public final long a;
    public final String b;
    public final T71 c;
    public final long d;

    public C8696xw0(long j, String str, T71 t71, long j2) {
        this.a = j;
        this.b = str;
        this.c = t71;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8696xw0)) {
            return false;
        }
        C8696xw0 c8696xw0 = (C8696xw0) obj;
        return this.a == c8696xw0.a && TX2.b(this.b, c8696xw0.b) && this.c == c8696xw0.c && this.d == c8696xw0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndexItem(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", timeMs=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
