package defpackage;

import java.util.List;

/* renamed from: gw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4446gw1 {
    public final int a;
    public final String b;
    public final List c;
    public final EnumC3944ew1 d;
    public final String e;
    public final int f;

    public C4446gw1(int i, String str, List list, EnumC3944ew1 enumC3944ew1, String str2, int i2) {
        this.a = i;
        this.b = str;
        this.c = list;
        this.d = enumC3944ew1;
        this.e = str2;
        this.f = i2;
    }

    public static C4446gw1 a(C4446gw1 c4446gw1, int i, EnumC3944ew1 enumC3944ew1, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = c4446gw1.a;
        }
        int i3 = i;
        String str2 = c4446gw1.b;
        List list = c4446gw1.c;
        if ((i2 & 8) != 0) {
            enumC3944ew1 = c4446gw1.d;
        }
        EnumC3944ew1 enumC3944ew12 = enumC3944ew1;
        if ((i2 & 16) != 0) {
            str = c4446gw1.e;
        }
        int i4 = c4446gw1.f;
        c4446gw1.getClass();
        return new C4446gw1(i3, str2, list, enumC3944ew12, str, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4446gw1)) {
            return false;
        }
        C4446gw1 c4446gw1 = (C4446gw1) obj;
        return this.a == c4446gw1.a && TX2.b(this.b, c4446gw1.b) && TX2.b(this.c, c4446gw1.c) && this.d == c4446gw1.d && TX2.b(this.e, c4446gw1.e) && this.f == c4446gw1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC2628Zg2.i((this.d.hashCode() + AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), 31)) * 31, this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanStep(id=");
        sb.append(this.a);
        sb.append(", what=");
        sb.append(this.b);
        sb.append(", files=");
        sb.append(this.c);
        sb.append(", status=");
        sb.append(this.d);
        sb.append(", note=");
        sb.append(this.e);
        sb.append(", turns=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }

    public /* synthetic */ C4446gw1(int i, String str, List list, int i2) {
        this(i, str, list, EnumC3944ew1.N, "", i2);
    }
}
