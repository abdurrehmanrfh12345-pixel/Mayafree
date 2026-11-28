package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: vD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8015vD extends AbstractC8856yZ2 {
    public final Z8 a;
    public final int b;
    public final String c;
    public final List d;

    public C8015vD(Z8 z8, int i, String str, ArrayList arrayList) {
        this.a = z8;
        this.b = i;
        this.c = str;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8015vD)) {
            return false;
        }
        C8015vD c8015vD = (C8015vD) obj;
        return TX2.b(this.a, c8015vD.a) && this.b == c8015vD.b && TX2.b(this.c, c8015vD.c) && TX2.b(this.d, c8015vD.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "Done(analysis=" + this.a + ", userColour=" + this.b + ", startFen=" + this.c + ", ucis=" + this.d + ")";
    }
}
