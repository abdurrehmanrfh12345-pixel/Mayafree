package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: r42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6982r42 {
    public final A42 a;
    public final List b;
    public final List c;
    public final boolean d;

    public C6982r42(A42 a42, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        this.a = a42;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6982r42)) {
            return false;
        }
        C6982r42 c6982r42 = (C6982r42) obj;
        return TX2.b(this.a, c6982r42.a) && TX2.b(this.b, c6982r42.b) && TX2.b(this.c, c6982r42.c) && this.d == c6982r42.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Replayed(state=" + this.a + ", steps=" + this.b + ", moves=" + this.c + ", ok=" + this.d + ")";
    }
}
