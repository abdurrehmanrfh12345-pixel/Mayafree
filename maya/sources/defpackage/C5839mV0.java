package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: mV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5839mV0 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public C5839mV0(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
    }

    public final LinkedHashMap a(int i) {
        C8704xy0 c8704xy0 = new C8704xy0(1, BU2.l(i, 1, 8), 1);
        int e = CP0.e(UK.t(c8704xy0, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it = c8704xy0.iterator();
        while (((C8954yy0) it).P) {
            Object next = ((AbstractC7704ty0) it).next();
            linkedHashMap.put(next, b(((Number) next).intValue()) ? "on" : "off");
        }
        return linkedHashMap;
    }

    public final boolean b(int i) {
        return 1 <= i && i < 9 && ((this.a >> (i - 1)) & 1) == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5839mV0)) {
            return false;
        }
        C5839mV0 c5839mV0 = (C5839mV0) obj;
        return this.a == c5839mV0.a && this.b == c5839mV0.b && this.c == c5839mV0.c && this.d == c5839mV0.d && this.e == c5839mV0.e && this.f == c5839mV0.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(mask=");
        sb.append(this.a);
        sb.append(", unlocked=");
        sb.append(this.b);
        sb.append(", passwordDefault=");
        sb.append(this.c);
        sb.append(", pairingOpen=");
        sb.append(this.d);
        sb.append(", busy=");
        sb.append(this.e);
        sb.append(", lockedOut=");
        return YK1.c(sb, this.f, ")");
    }
}
