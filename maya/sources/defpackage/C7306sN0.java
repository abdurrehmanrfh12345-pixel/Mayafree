package defpackage;

import java.util.List;

/* renamed from: sN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7306sN0 extends AbstractC7806uN0 {
    public final AbstractC6217o03 a;
    public final int b;
    public final List c;

    public C7306sN0(AbstractC6217o03 abstractC6217o03, int i, List list) {
        this.a = abstractC6217o03;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7306sN0)) {
            return false;
        }
        C7306sN0 c7306sN0 = (C7306sN0) obj;
        return TX2.b(this.a, c7306sN0.a) && this.b == c7306sN0.b && TX2.b(this.c, c7306sN0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotUnderstood(outcome=");
        sb.append(this.a);
        sb.append(", roll=");
        sb.append(this.b);
        sb.append(", legal=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
