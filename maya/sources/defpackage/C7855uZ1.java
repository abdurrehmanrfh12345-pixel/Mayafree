package defpackage;

import java.util.List;

/* renamed from: uZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7855uZ1 {
    public final String a;
    public final long b;
    public final List c;

    public C7855uZ1(long j, String str, List list) {
        this.a = str;
        this.b = j;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7855uZ1)) {
            return false;
        }
        C7855uZ1 c7855uZ1 = (C7855uZ1) obj;
        return TX2.b(this.a, c7855uZ1.a) && this.b == c7855uZ1.b && TX2.b(this.c, c7855uZ1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(id=");
        sb.append(this.a);
        sb.append(", createdMs=");
        sb.append(this.b);
        sb.append(", lines=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
