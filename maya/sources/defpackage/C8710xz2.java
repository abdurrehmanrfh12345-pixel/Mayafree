package defpackage;

/* renamed from: xz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8710xz2 {
    public final boolean a;
    public final String b;
    public final long c;

    public C8710xz2(long j, String str, boolean z) {
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8710xz2)) {
            return false;
        }
        C8710xz2 c8710xz2 = (C8710xz2) obj;
        return this.a == c8710xz2.a && TX2.b(this.b, c8710xz2.b) && this.c == c8710xz2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Said(fromBoss=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
