package defpackage;

/* renamed from: h5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4483h5 {
    public final String a;
    public final long b;

    public C4483h5(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4483h5)) {
            return false;
        }
        C4483h5 c4483h5 = (C4483h5) obj;
        return TX2.b(this.a, c4483h5.a) && this.b == c4483h5.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(text=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
