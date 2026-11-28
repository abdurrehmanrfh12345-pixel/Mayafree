package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Ij2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0873Ij2 {
    public final Integer a;
    public final boolean b;
    public final boolean c;
    public final List d;
    public final EnumC0769Hj2 e;
    public final boolean f;
    public final String g;

    public C0873Ij2(Integer num, boolean z, boolean z2, ArrayList arrayList, EnumC0769Hj2 enumC0769Hj2, boolean z3, String str) {
        this.a = num;
        this.b = z;
        this.c = z2;
        this.d = arrayList;
        this.e = enumC0769Hj2;
        this.f = z3;
        this.g = str;
    }

    public final List a() {
        return SK.E(SK.d0(this.d, TK.n(this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0873Ij2)) {
            return false;
        }
        C0873Ij2 c0873Ij2 = (C0873Ij2) obj;
        return TX2.b(this.a, c0873Ij2.a) && this.b == c0873Ij2.b && this.c == c0873Ij2.c && TX2.b(this.d, c0873Ij2.d) && this.e == c0873Ij2.e && this.f == c0873Ij2.f && TX2.b(this.g, c0873Ij2.g);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.g.hashCode() + AbstractC2628Zg2.h((this.e.hashCode() + AbstractC8232w42.d(this.d, AbstractC2628Zg2.h(AbstractC2628Zg2.h((num == null ? 0 : num.hashCode()) * 31, 31, this.b), 31, this.c), 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Report(shell=");
        sb.append(this.a);
        sb.append(", started=");
        sb.append(this.b);
        sb.append(", seen=");
        sb.append(this.c);
        sb.append(", marked=");
        sb.append(this.d);
        sb.append(", port=");
        sb.append(this.e);
        sb.append(", scanOk=");
        sb.append(this.f);
        sb.append(", log=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
