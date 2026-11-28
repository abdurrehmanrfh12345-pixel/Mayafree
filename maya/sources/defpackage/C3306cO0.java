package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: cO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3306cO0 {
    public final String a;
    public final EnumC3550dM1 b;
    public final String c;
    public final int d;
    public final RL1 e;
    public final RL1 f;
    public final List g;
    public final C8060vO0 h;
    public final List i;
    public final boolean j;
    public final boolean k;
    public final C3056bO0 l;
    public final boolean m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final boolean r;
    public final Integer s;
    public final int t;
    public final Set u;
    public final Set v;
    public final Integer w;
    public final int x;
    public final Set y;

    public C3306cO0(String str, EnumC3550dM1 enumC3550dM1, String str2, int i, RL1 rl1, RL1 rl12, ArrayList arrayList, C8060vO0 c8060vO0, ArrayList arrayList2, boolean z, boolean z2, C3056bO0 c3056bO0, boolean z3, long j, boolean z4, boolean z5, String str3, boolean z6, Integer num, int i2, Set set, Set set2, Integer num2, int i3, Set set3) {
        this.a = str;
        this.b = enumC3550dM1;
        this.c = str2;
        this.d = i;
        this.e = rl1;
        this.f = rl12;
        this.g = arrayList;
        this.h = c8060vO0;
        this.i = arrayList2;
        this.j = z;
        this.k = z2;
        this.l = c3056bO0;
        this.m = z3;
        this.n = j;
        this.o = z4;
        this.p = z5;
        this.q = str3;
        this.r = z6;
        this.s = num;
        this.t = i2;
        this.u = set;
        this.v = set2;
        this.w = num2;
        this.x = i3;
        this.y = set3;
    }

    public final boolean a() {
        return this.h.a > 2;
    }

    public final boolean b() {
        int i = this.d;
        if (i >= 0) {
            if (this.u.contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        return this.b == EnumC3550dM1.P;
    }

    public final OO0 d() {
        NO0 no0;
        List list = this.g;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            RL1 rl1 = (RL1) obj;
            if (i == this.d) {
                no0 = new NO0(1);
            } else {
                String str = rl1 != null ? rl1.b : null;
                if (str == null) {
                    str = "";
                }
                no0 = new NO0(3, str);
            }
            arrayList.add(no0);
            i = i2;
        }
        return new OO0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3306cO0)) {
            return false;
        }
        C3306cO0 c3306cO0 = (C3306cO0) obj;
        return TX2.b(this.a, c3306cO0.a) && this.b == c3306cO0.b && TX2.b(this.c, c3306cO0.c) && this.d == c3306cO0.d && TX2.b(this.e, c3306cO0.e) && TX2.b(this.f, c3306cO0.f) && TX2.b(this.g, c3306cO0.g) && TX2.b(this.h, c3306cO0.h) && TX2.b(this.i, c3306cO0.i) && this.j == c3306cO0.j && this.k == c3306cO0.k && TX2.b(this.l, c3306cO0.l) && this.m == c3306cO0.m && this.n == c3306cO0.n && this.o == c3306cO0.o && this.p == c3306cO0.p && TX2.b(this.q, c3306cO0.q) && this.r == c3306cO0.r && TX2.b(this.s, c3306cO0.s) && this.t == c3306cO0.t && TX2.b(this.u, c3306cO0.u) && TX2.b(this.v, c3306cO0.v) && TX2.b(this.w, c3306cO0.w) && this.x == c3306cO0.x && TX2.b(this.y, c3306cO0.y);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int d = IB0.d(this.d, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        RL1 rl1 = this.e;
        int hashCode2 = (d + (rl1 == null ? 0 : rl1.hashCode())) * 31;
        RL1 rl12 = this.f;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC8232w42.d(this.i, (this.h.hashCode() + AbstractC8232w42.d(this.g, (hashCode2 + (rl12 == null ? 0 : rl12.hashCode())) * 31, 31)) * 31, 31), 31, this.j), 31, this.k);
        C3056bO0 c3056bO0 = this.l;
        int h2 = AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.n, AbstractC2628Zg2.h((h + (c3056bO0 == null ? 0 : c3056bO0.hashCode())) * 31, 31, this.m), 31), 31, this.o), 31, this.p);
        String str2 = this.q;
        int h3 = AbstractC2628Zg2.h((h2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.r);
        Integer num = this.s;
        int hashCode3 = (this.v.hashCode() + ((this.u.hashCode() + IB0.d(this.t, (h3 + (num == null ? 0 : num.hashCode())) * 31, 31)) * 31)) * 31;
        Integer num2 = this.w;
        return this.y.hashCode() + IB0.d(this.x, (hashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "LudoRoomView(roomId=" + this.a + ", status=" + this.b + ", mySeat=" + this.c + ", myIndex=" + this.d + ", me=" + this.e + ", opponent=" + this.f + ", bySeat=" + this.g + ", state=" + this.h + ", moves=" + this.i + ", myTurn=" + this.j + ", historyOk=" + this.k + ", result=" + this.l + ", opponentAway=" + this.m + ", claimableAtMs=" + this.n + ", rematchMine=" + this.o + ", rematchTheirs=" + this.p + ", nextRoom=" + this.q + ", rated=" + this.r + ", lastRoll=" + this.s + ", seq=" + this.t + ", left=" + this.u + ", awaySeats=" + this.v + ", winnerIndex=" + this.w + ", pendingMine=" + this.x + ", rematchSeats=" + this.y + ")";
    }
}
