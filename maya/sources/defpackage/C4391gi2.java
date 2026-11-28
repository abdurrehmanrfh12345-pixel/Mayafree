package defpackage;

/* renamed from: gi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4391gi2 extends AbstractC5643li2 {
    public final long a;
    public final long b;

    public C4391gi2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4391gi2)) {
            return false;
        }
        C4391gi2 c4391gi2 = (C4391gi2) obj;
        return this.a == c4391gi2.a && this.b == c4391gi2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(bytes=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
