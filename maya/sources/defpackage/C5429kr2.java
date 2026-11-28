package defpackage;

/* renamed from: kr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5429kr2 extends AbstractC5929mr2 {
    public final int a;
    public final String b;
    public final long c;

    public C5429kr2(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5429kr2)) {
            return false;
        }
        C5429kr2 c5429kr2 = (C5429kr2) obj;
        return this.a == c5429kr2.a && TX2.b(this.b, c5429kr2.b) && this.c == c5429kr2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(reason=");
        sb.append(AbstractC2628Zg2.t(this.a));
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", serverTimeMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }

    public /* synthetic */ C5429kr2(int i, String str) {
        this(0L, i, str);
    }
}
