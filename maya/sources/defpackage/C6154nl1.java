package defpackage;

/* renamed from: nl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6154nl1 implements InterfaceC7403sl1 {
    public final long a;
    public final long b;

    public C6154nl1(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6154nl1)) {
            return false;
        }
        C6154nl1 c6154nl1 = (C6154nl1) obj;
        return this.a == c6154nl1.a && this.b == c6154nl1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
