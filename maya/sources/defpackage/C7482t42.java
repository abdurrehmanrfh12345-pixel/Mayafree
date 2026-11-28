package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: t42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7482t42 {
    public final String a;
    public final EnumC3550dM1 b;
    public final int c;
    public final Integer d;
    public final List e;
    public final A42 f;
    public final List g;
    public final List h;
    public final boolean i;
    public final boolean j;
    public final C7232s42 k;
    public final Set l;
    public final long m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final boolean q;
    public final Set r;
    public final int s;
    public final Set t;

    public C7482t42(String str, EnumC3550dM1 enumC3550dM1, int i, Integer num, ArrayList arrayList, A42 a42, ArrayList arrayList2, ArrayList arrayList3, boolean z, boolean z2, C7232s42 c7232s42, Set set, long j, boolean z3, boolean z4, String str2, boolean z5, Set set2, int i2, Set set3) {
        this.a = str;
        this.b = enumC3550dM1;
        this.c = i;
        this.d = num;
        this.e = arrayList;
        this.f = a42;
        this.g = arrayList2;
        this.h = arrayList3;
        this.i = z;
        this.j = z2;
        this.k = c7232s42;
        this.l = set;
        this.m = j;
        this.n = z3;
        this.o = z4;
        this.p = str2;
        this.q = z5;
        this.r = set2;
        this.s = i2;
        this.t = set3;
    }

    public final boolean a() {
        Integer num = this.d;
        return num != null && this.r.contains(num);
    }

    public final boolean b() {
        return this.b == EnumC3550dM1.P;
    }

    public final String c(int i) {
        String str = (String) SK.N(i, this.e);
        return str == null ? "" : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7482t42)) {
            return false;
        }
        C7482t42 c7482t42 = (C7482t42) obj;
        return TX2.b(this.a, c7482t42.a) && this.b == c7482t42.b && this.c == c7482t42.c && TX2.b(this.d, c7482t42.d) && TX2.b(this.e, c7482t42.e) && TX2.b(this.f, c7482t42.f) && TX2.b(this.g, c7482t42.g) && TX2.b(this.h, c7482t42.h) && this.i == c7482t42.i && this.j == c7482t42.j && TX2.b(this.k, c7482t42.k) && TX2.b(this.l, c7482t42.l) && this.m == c7482t42.m && this.n == c7482t42.n && this.o == c7482t42.o && TX2.b(this.p, c7482t42.p) && this.q == c7482t42.q && TX2.b(this.r, c7482t42.r) && this.s == c7482t42.s && TX2.b(this.t, c7482t42.t);
    }

    public final int hashCode() {
        int d = IB0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        Integer num = this.d;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC8232w42.d(this.h, AbstractC8232w42.d(this.g, (this.f.hashCode() + AbstractC8232w42.d(this.e, (d + (num == null ? 0 : num.hashCode())) * 31, 31)) * 31, 31), 31), 31, this.i), 31, this.j);
        C7232s42 c7232s42 = this.k;
        int h2 = AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.m, (this.l.hashCode() + ((h + (c7232s42 == null ? 0 : c7232s42.hashCode())) * 31)) * 31, 31), 31, this.n), 31, this.o);
        String str = this.p;
        return this.t.hashCode() + IB0.d(this.s, (this.r.hashCode() + AbstractC2628Zg2.h((h2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.q)) * 31, 31);
    }

    public final String toString() {
        return "SnakesRoomView(roomId=" + this.a + ", status=" + this.b + ", players=" + this.c + ", mySeat=" + this.d + ", names=" + this.e + ", state=" + this.f + ", steps=" + this.g + ", byMaya=" + this.h + ", myTurn=" + this.i + ", historyOk=" + this.j + ", result=" + this.k + ", awaySeats=" + this.l + ", claimableAtMs=" + this.m + ", rematchMine=" + this.n + ", rematchTheirs=" + this.o + ", nextRoom=" + this.p + ", rated=" + this.q + ", left=" + this.r + ", pendingMine=" + this.s + ", rematchSeats=" + this.t + ")";
    }
}
