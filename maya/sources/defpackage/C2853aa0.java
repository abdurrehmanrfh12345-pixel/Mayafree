package defpackage;

/* renamed from: aa0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2853aa0 {
    public final String a;
    public final long b;

    public C2853aa0(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2853aa0)) {
            return false;
        }
        C2853aa0 c2853aa0 = (C2853aa0) obj;
        return TX2.b(this.a, c2853aa0.a) && this.b == c2853aa0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Played(title=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
