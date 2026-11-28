package defpackage;

/* renamed from: ol1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6404ol1 implements InterfaceC7403sl1 {
    public final int a;
    public final String b;
    public final long c;

    public C6404ol1(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6404ol1)) {
            return false;
        }
        C6404ol1 c6404ol1 = (C6404ol1) obj;
        return this.a == c6404ol1.a && TX2.b(this.b, c6404ol1.b) && this.c == c6404ol1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC2628Zg2.v(this.a));
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", haveBytes=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
