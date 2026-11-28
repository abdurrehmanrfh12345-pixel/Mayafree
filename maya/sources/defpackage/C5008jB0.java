package defpackage;

/* renamed from: jB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5008jB0 {
    public final EnumC4759iB0 a;
    public final String b;
    public final long c;

    public C5008jB0(EnumC4759iB0 enumC4759iB0, String str, long j) {
        this.a = enumC4759iB0;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5008jB0)) {
            return false;
        }
        C5008jB0 c5008jB0 = (C5008jB0) obj;
        return this.a == c5008jB0.a && TX2.b(this.b, c5008jB0.b) && this.c == c5008jB0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejection(reason=");
        sb.append(this.a);
        sb.append(", keyTag=");
        sb.append(this.b);
        sb.append(", atMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
