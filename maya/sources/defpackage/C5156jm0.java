package defpackage;

/* renamed from: jm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5156jm0 {
    public final String a;
    public final long b;

    public C5156jm0(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5156jm0)) {
            return false;
        }
        C5156jm0 c5156jm0 = (C5156jm0) obj;
        return TX2.b(this.a, c5156jm0.a) && this.b == c5156jm0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ticket(handle=");
        sb.append(this.a);
        sb.append(", epoch=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
