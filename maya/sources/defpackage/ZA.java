package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ZA {
    public final String a;
    public final EnumC3550dM1 b;
    public final Integer c;
    public final RL1 d;
    public final RL1 e;
    public final C6758qB f;
    public final List g;
    public final boolean h;
    public final boolean i;
    public final YA j;
    public final boolean k;
    public final long l;
    public final boolean m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final int q;

    public ZA(String str, EnumC3550dM1 enumC3550dM1, Integer num, RL1 rl1, RL1 rl12, C6758qB c6758qB, ArrayList arrayList, boolean z, boolean z2, YA ya, boolean z3, long j, boolean z4, boolean z5, String str2, boolean z6, int i) {
        this.a = str;
        this.b = enumC3550dM1;
        this.c = num;
        this.d = rl1;
        this.e = rl12;
        this.f = c6758qB;
        this.g = arrayList;
        this.h = z;
        this.i = z2;
        this.j = ya;
        this.k = z3;
        this.l = j;
        this.m = z4;
        this.n = z5;
        this.o = str2;
        this.p = z6;
        this.q = i;
    }

    public final boolean a() {
        return this.b == EnumC3550dM1.P;
    }

    public final int b() {
        Integer num = this.c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZA)) {
            return false;
        }
        ZA za = (ZA) obj;
        return TX2.b(this.a, za.a) && this.b == za.b && TX2.b(this.c, za.c) && TX2.b(this.d, za.d) && TX2.b(this.e, za.e) && TX2.b(this.f, za.f) && TX2.b(this.g, za.g) && this.h == za.h && this.i == za.i && TX2.b(this.j, za.j) && this.k == za.k && this.l == za.l && this.m == za.m && this.n == za.n && TX2.b(this.o, za.o) && this.p == za.p && this.q == za.q;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        RL1 rl1 = this.d;
        int hashCode3 = (hashCode2 + (rl1 == null ? 0 : rl1.hashCode())) * 31;
        RL1 rl12 = this.e;
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC8232w42.d(this.g, (this.f.hashCode() + ((hashCode3 + (rl12 == null ? 0 : rl12.hashCode())) * 31)) * 31, 31), 31, this.h), 31, this.i);
        YA ya = this.j;
        int h2 = AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.l, AbstractC2628Zg2.h((h + (ya == null ? 0 : ya.hashCode())) * 31, 31, this.k), 31), 31, this.m), 31, this.n);
        String str = this.o;
        int h3 = AbstractC2628Zg2.h((h2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.p);
        int i = this.q;
        return h3 + (i != 0 ? AbstractC8195vw.C(i) : 0);
    }

    public final String toString() {
        return "CarromRoomView(roomId=" + this.a + ", status=" + this.b + ", mySeat=" + this.c + ", me=" + this.d + ", opponent=" + this.e + ", state=" + this.f + ", shots=" + this.g + ", myTurn=" + this.h + ", historyOk=" + this.i + ", result=" + this.j + ", opponentAway=" + this.k + ", claimableAtMs=" + this.l + ", rematchMine=" + this.m + ", rematchTheirs=" + this.n + ", nextRoom=" + this.o + ", rated=" + this.p + ", physics=" + AbstractC6454oy.p(this.q) + ")";
    }
}
