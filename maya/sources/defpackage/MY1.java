package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class MY1 {
    public final int a;
    public final KY1 b;
    public final List c;
    public final List d;
    public final boolean e;
    public final boolean f;
    public final List g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final int k;

    public MY1(int i, KY1 ky1, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, List list, int i2, boolean z3, boolean z4, int i3) {
        this.a = i;
        this.b = ky1;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = z;
        this.f = z2;
        this.g = list;
        this.h = i2;
        this.i = z3;
        this.j = z4;
        this.k = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY1)) {
            return false;
        }
        MY1 my1 = (MY1) obj;
        return this.a == my1.a && TX2.b(this.b, my1.b) && TX2.b(this.c, my1.c) && TX2.b(this.d, my1.d) && this.e == my1.e && this.f == my1.f && TX2.b(this.g, my1.g) && this.h == my1.h && this.i == my1.i && this.j == my1.j && this.k == my1.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC3637di0.i(this.h, AbstractC8232w42.d(this.g, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC8232w42.d(this.d, AbstractC8232w42.d(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31), 31, this.e), 31, this.f), 31), 31), 31, this.i), 31, this.j);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ShotReport(seat=");
        sb.append(this.a);
        sb.append(", shot=");
        sb.append(this.b);
        sb.append(", own=");
        sb.append(this.c);
        sb.append(", opp=");
        sb.append(this.d);
        sb.append(", queenFell=");
        sb.append(this.e);
        sb.append(", foul=");
        sb.append(this.f);
        sb.append(", returned=");
        sb.append(this.g);
        sb.append(", queen=");
        switch (this.h) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "PENDING";
                break;
            case 3:
                str = "COVERED";
                break;
            case 4:
                str = "BACK_TOO_EARLY";
                break;
            case 5:
                str = "BACK_NOT_COVERED";
                break;
            case 6:
                str = "BACK_FOUL";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", lastCoinBack=");
        sb.append(this.i);
        sb.append(", again=");
        sb.append(this.j);
        sb.append(", winner=");
        return AbstractC5894mj.m(sb, this.k, ")");
    }
}
