package defpackage;

/* loaded from: classes.dex */
public final class X90 {
    public final String a;
    public final long b;

    public X90(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X90)) {
            return false;
        }
        X90 x90 = (X90) obj;
        return TX2.b(this.a, x90.a) && this.b == x90.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fact(text=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
