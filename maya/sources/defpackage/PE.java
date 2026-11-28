package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PE {
    public final String a;
    public final EnumC3550dM1 b;
    public final String c;
    public final int d;
    public final RL1 e;
    public final RL1 f;
    public final int[] g;
    public final int h;
    public final boolean i;
    public final List j;
    public final List k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final OE o;
    public final boolean p;
    public final long q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final boolean v;

    public PE(String str, EnumC3550dM1 enumC3550dM1, String str2, int i, RL1 rl1, RL1 rl12, int[] iArr, int i2, boolean z, ArrayList arrayList, List list, boolean z2, int i3, boolean z3, OE oe, boolean z4, long j, int i4, boolean z5, boolean z6, String str3, boolean z7) {
        this.a = str;
        this.b = enumC3550dM1;
        this.c = str2;
        this.d = i;
        this.e = rl1;
        this.f = rl12;
        this.g = iArr;
        this.h = i2;
        this.i = z;
        this.j = arrayList;
        this.k = list;
        this.l = z2;
        this.m = i3;
        this.n = z3;
        this.o = oe;
        this.p = z4;
        this.q = j;
        this.r = i4;
        this.s = z5;
        this.t = z6;
        this.u = str3;
        this.v = z7;
    }

    public final boolean a() {
        return this.b == EnumC3550dM1.P;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof PE) {
            PE pe = (PE) obj;
            if (TX2.b(pe.a, this.a) && pe.b == this.b && pe.j.size() == this.j.size() && TX2.b(pe.o, this.o) && pe.p == this.p && pe.r == this.r && pe.s == this.s && pe.t == this.t && TX2.b(pe.u, this.u) && TX2.b(pe.c, this.c) && pe.q == this.q && pe.l == this.l && TX2.b(pe.f, this.f) && TX2.b(pe.e, this.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.j.size() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.g);
        StringBuilder sb = new StringBuilder("ChessRoomView(roomId=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", mySeat=");
        sb.append(this.c);
        sb.append(", myColour=");
        sb.append(this.d);
        sb.append(", me=");
        sb.append(this.e);
        sb.append(", opponent=");
        sb.append(this.f);
        sb.append(", board=");
        sb.append(arrays);
        sb.append(", sideToMove=");
        sb.append(this.h);
        sb.append(", inCheck=");
        sb.append(this.i);
        sb.append(", moves=");
        sb.append(this.j);
        sb.append(", legal=");
        sb.append(this.k);
        sb.append(", myTurn=");
        sb.append(this.l);
        sb.append(", rules=");
        sb.append(AbstractC3830eU.q(this.m));
        sb.append(", historyOk=");
        sb.append(this.n);
        sb.append(", result=");
        sb.append(this.o);
        sb.append(", opponentAway=");
        sb.append(this.p);
        sb.append(", claimableAtMs=");
        sb.append(this.q);
        sb.append(", drawOffer=");
        int i = this.r;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "THEIRS" : "MINE" : "NONE");
        sb.append(", rematchMine=");
        sb.append(this.s);
        sb.append(", rematchTheirs=");
        sb.append(this.t);
        sb.append(", nextRoom=");
        sb.append(this.u);
        sb.append(", rated=");
        return YK1.c(sb, this.v, ")");
    }
}
