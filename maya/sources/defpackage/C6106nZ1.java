package defpackage;

import java.util.List;

/* renamed from: nZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6106nZ1 implements InterfaceC7355sZ1 {
    public final List a;
    public final long b;
    public final long c;

    public C6106nZ1(List list, long j, long j2) {
        this.a = list;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6106nZ1)) {
            return false;
        }
        C6106nZ1 c6106nZ1 = (C6106nZ1) obj;
        return TX2.b(this.a, c6106nZ1.a) && this.b == c6106nZ1.b && this.c == c6106nZ1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Collections(items=");
        sb.append(this.a);
        sb.append(", usedBytes=");
        sb.append(this.b);
        sb.append(", quotaBytes=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
