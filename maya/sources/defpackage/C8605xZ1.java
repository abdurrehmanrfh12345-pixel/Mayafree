package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8605xZ1 implements BZ1 {
    public final U51 a;
    public final long b;
    public final List c;
    public final boolean d;
    public final String e;

    public C8605xZ1(U51 u51, long j, ArrayList arrayList, boolean z, String str) {
        this.a = u51;
        this.b = j;
        this.c = arrayList;
        this.d = z;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8605xZ1)) {
            return false;
        }
        C8605xZ1 c8605xZ1 = (C8605xZ1) obj;
        return TX2.b(this.a, c8605xZ1.a) && this.b == c8605xZ1.b && TX2.b(this.c, c8605xZ1.c) && this.d == c8605xZ1.d && TX2.b(this.e, c8605xZ1.e);
    }

    public final int hashCode() {
        int b = YK1.b(this.b, this.a.hashCode() * 31, 31);
        List list = this.c;
        return this.e.hashCode() + AbstractC2628Zg2.h((b + (list == null ? 0 : list.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Loaded(plan=");
        sb.append(this.a);
        sb.append(", expiresAtMs=");
        sb.append(this.b);
        sb.append(", sites=");
        sb.append(this.c);
        sb.append(", blocked=");
        sb.append(this.d);
        sb.append(", blockedReason=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
