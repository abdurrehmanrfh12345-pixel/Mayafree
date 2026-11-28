package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class WA {
    public final C6758qB a;
    public final boolean b;
    public final List c;
    public final C6758qB d;

    public WA(C6758qB c6758qB, boolean z, ArrayList arrayList, C6758qB c6758qB2) {
        this.a = c6758qB;
        this.b = z;
        this.c = arrayList;
        this.d = c6758qB2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WA)) {
            return false;
        }
        WA wa = (WA) obj;
        return TX2.b(this.a, wa.a) && this.b == wa.b && TX2.b(this.c, wa.c) && TX2.b(this.d, wa.d);
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.c, AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31);
        C6758qB c6758qB = this.d;
        return d + (c6758qB == null ? 0 : c6758qB.hashCode());
    }

    public final String toString() {
        return "Replayed(state=" + this.a + ", ok=" + this.b + ", shots=" + this.c + ", before=" + this.d + ")";
    }
}
