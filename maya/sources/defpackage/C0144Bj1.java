package defpackage;

/* renamed from: Bj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144Bj1 implements InterfaceC0352Dj1 {
    public final String a;
    public final long b;

    public C0144Bj1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0144Bj1)) {
            return false;
        }
        C0144Bj1 c0144Bj1 = (C0144Bj1) obj;
        return TX2.b(this.a, c0144Bj1.a) && this.b == c0144Bj1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Not(why=");
        sb.append(this.a);
        sb.append(", blockMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
