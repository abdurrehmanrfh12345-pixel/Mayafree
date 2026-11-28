package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: Bj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142Bj {
    public final String a;
    public final long b;
    public final boolean c;
    public final List d;
    public final Map e;
    public final long f;

    public C0142Bj(String str, long j, boolean z, List list, Map map, long j2) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = list;
        this.e = map;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0142Bj)) {
            return false;
        }
        C0142Bj c0142Bj = (C0142Bj) obj;
        return TX2.b(this.a, c0142Bj.a) && this.b == c0142Bj.b && this.c == c0142Bj.c && TX2.b(this.d, c0142Bj.d) && TX2.b(this.e, c0142Bj.e) && this.f == c0142Bj.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + ((this.e.hashCode() + AbstractC8232w42.d(this.d, AbstractC2628Zg2.h(YK1.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AutoPick(model=");
        sb.append(this.a);
        sb.append(", provedAt=");
        sb.append(this.b);
        sb.append(", vision=");
        sb.append(this.c);
        sb.append(", candidates=");
        sb.append(this.d);
        sb.append(", failed=");
        sb.append(this.e);
        sb.append(", checkedAt=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }
}
