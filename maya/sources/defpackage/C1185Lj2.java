package defpackage;

import java.util.List;

/* renamed from: Lj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1185Lj2 extends AbstractC3292cK2 {
    public final List d;
    public final EnumC0769Hj2 e;

    public C1185Lj2(List list, EnumC0769Hj2 enumC0769Hj2) {
        this.d = list;
        this.e = enumC0769Hj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1185Lj2)) {
            return false;
        }
        C1185Lj2 c1185Lj2 = (C1185Lj2) obj;
        return TX2.b(this.d, c1185Lj2.d) && this.e == c1185Lj2.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Running(pids=" + this.d + ", port=" + this.e + ")";
    }
}
