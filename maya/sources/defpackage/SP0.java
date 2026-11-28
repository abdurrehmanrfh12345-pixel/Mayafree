package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class SP0 {
    public final IL1 a;
    public final C5606lZ1 b;
    public final List c;
    public final C5249k82 d;

    public SP0(IL1 il1, C5606lZ1 c5606lZ1, List list, C5249k82 c5249k82) {
        this.a = il1;
        this.b = c5606lZ1;
        this.c = list;
        this.d = c5249k82;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SP0)) {
            return false;
        }
        SP0 sp0 = (SP0) obj;
        return TX2.b(this.a, sp0.a) && TX2.b(this.b, sp0.b) && TX2.b(this.c, sp0.c) && TX2.b(this.d, sp0.d);
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        C5249k82 c5249k82 = this.d;
        return d + (c5249k82 == null ? 0 : c5249k82.hashCode());
    }

    public final String toString() {
        return "Quad(robots=" + this.a + ", sitemap=" + this.b + ", links=" + this.c + ", speed=" + this.d + ")";
    }
}
