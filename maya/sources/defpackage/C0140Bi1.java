package defpackage;

/* renamed from: Bi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0140Bi1 {
    public final boolean a;
    public final String b;
    public final long c;

    public C0140Bi1(long j, String str, boolean z) {
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0140Bi1)) {
            return false;
        }
        C0140Bi1 c0140Bi1 = (C0140Bi1) obj;
        return this.a == c0140Bi1.a && TX2.b(this.b, c0140Bi1.b) && this.c == c0140Bi1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Check(ok=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(this.b);
        sb.append(", durationMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }

    public /* synthetic */ C0140Bi1(String str) {
        this(0L, str, false);
    }
}
