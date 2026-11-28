package defpackage;

/* renamed from: dw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3693dw1 {
    public final String a;
    public final boolean b;
    public final long c;

    public C3693dw1(long j, String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3693dw1)) {
            return false;
        }
        C3693dw1 c3693dw1 = (C3693dw1) obj;
        return TX2.b(this.a, c3693dw1.a) && this.b == c3693dw1.b && this.c == c3693dw1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(model=");
        sb.append(this.a);
        sb.append(", sees=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
