package defpackage;

/* renamed from: Ow2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1548Ow2 {
    public final int a;
    public final String b;
    public final long c;

    public /* synthetic */ C1548Ow2(int i, String str) {
        this(0L, i, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1548Ow2)) {
            return false;
        }
        C1548Ow2 c1548Ow2 = (C1548Ow2) obj;
        return this.a == c1548Ow2.a && TX2.b(this.b, c1548Ow2.b) && this.c == c1548Ow2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceFault(kind=");
        sb.append(AbstractC2628Zg2.y(this.a));
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", blockMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }

    public C1548Ow2(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }
}
