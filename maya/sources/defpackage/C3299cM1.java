package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: cM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3299cM1 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final String e;
    public final int f;
    public final List g;
    public final EnumC3550dM1 h;
    public final String i;
    public final String j;
    public final boolean k;
    public final Set l;
    public final Integer m;
    public final int n;
    public final ZL1 o;
    public final String p;
    public final Set q;
    public final String r;
    public final String s;
    public final boolean t;
    public final Map u;
    public final Integer v;
    public final String w;
    public final Set x;
    public final C1427Ns1 y;

    public C3299cM1(String str, String str2, List list, String str3, String str4, int i, List list2, EnumC3550dM1 enumC3550dM1, String str5, String str6, boolean z, Set set, Integer num, int i2, ZL1 zl1, String str7, Set set2, String str8, String str9, boolean z2, Map map, Integer num2, String str10, Set set3, C1427Ns1 c1427Ns1) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = list2;
        this.h = enumC3550dM1;
        this.i = str5;
        this.j = str6;
        this.k = z;
        this.l = set;
        this.m = num;
        this.n = i2;
        this.o = zl1;
        this.p = str7;
        this.q = set2;
        this.r = str8;
        this.s = str9;
        this.t = z2;
        this.u = map;
        this.v = num2;
        this.w = str10;
        this.x = set3;
        this.y = c1427Ns1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v16, types: [java.util.Set] */
    public static C3299cM1 a(C3299cM1 c3299cM1, String str, int i, ArrayList arrayList, EnumC3550dM1 enumC3550dM1, String str2, boolean z, Set set, Integer num, int i2, ZL1 zl1, Map map, LinkedHashSet linkedHashSet, C1427Ns1 c1427Ns1, int i3) {
        boolean z2;
        Map map2;
        String str3;
        LinkedHashSet linkedHashSet2;
        String str4 = c3299cM1.a;
        String str5 = c3299cM1.b;
        List list = c3299cM1.c;
        String str6 = c3299cM1.d;
        String str7 = (i3 & 16) != 0 ? c3299cM1.e : str;
        int i4 = (i3 & 32) != 0 ? c3299cM1.f : i;
        List list2 = (i3 & 64) != 0 ? c3299cM1.g : arrayList;
        EnumC3550dM1 enumC3550dM12 = (i3 & 128) != 0 ? c3299cM1.h : enumC3550dM1;
        String str8 = c3299cM1.i;
        String str9 = (i3 & 512) != 0 ? c3299cM1.j : str2;
        boolean z3 = (i3 & 1024) != 0 ? c3299cM1.k : z;
        Set set2 = (i3 & 2048) != 0 ? c3299cM1.l : set;
        Integer num2 = (i3 & 4096) != 0 ? c3299cM1.m : num;
        int i5 = (i3 & 8192) != 0 ? c3299cM1.n : i2;
        ZL1 zl12 = (i3 & 16384) != 0 ? c3299cM1.o : zl1;
        String str10 = (i3 & 32768) != 0 ? c3299cM1.p : null;
        Set set3 = c3299cM1.q;
        String str11 = c3299cM1.r;
        String str12 = c3299cM1.s;
        boolean z4 = c3299cM1.t;
        if ((i3 & 1048576) != 0) {
            z2 = z4;
            map2 = c3299cM1.u;
        } else {
            z2 = z4;
            map2 = map;
        }
        Integer num3 = c3299cM1.v;
        String str13 = c3299cM1.w;
        if ((i3 & 8388608) != 0) {
            str3 = str13;
            linkedHashSet2 = c3299cM1.x;
        } else {
            str3 = str13;
            linkedHashSet2 = linkedHashSet;
        }
        C1427Ns1 c1427Ns12 = (i3 & 16777216) != 0 ? c3299cM1.y : c1427Ns1;
        c3299cM1.getClass();
        return new C3299cM1(str4, str5, list, str6, str7, i4, list2, enumC3550dM12, str8, str9, z3, set2, num2, i5, zl12, str10, set3, str11, str12, z2, map2, num3, str3, linkedHashSet2, c1427Ns12);
    }

    public final boolean b() {
        if (this.c.size() <= 2) {
            Integer num = this.v;
            if ((num != null ? num.intValue() : 0) <= 2) {
                return false;
            }
        }
        return true;
    }

    public final boolean c() {
        Object rk1;
        try {
            rk1 = Boolean.valueOf(new JSONObject(this.d).optBoolean("random", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final boolean d() {
        Object rk1;
        try {
            rk1 = Boolean.valueOf(new JSONObject(this.d).optBoolean("rated", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final boolean e(String str) {
        String j = j(str);
        return j != null && this.x.contains(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3299cM1)) {
            return false;
        }
        C3299cM1 c3299cM1 = (C3299cM1) obj;
        return TX2.b(this.a, c3299cM1.a) && TX2.b(this.b, c3299cM1.b) && TX2.b(this.c, c3299cM1.c) && TX2.b(this.d, c3299cM1.d) && TX2.b(this.e, c3299cM1.e) && this.f == c3299cM1.f && TX2.b(this.g, c3299cM1.g) && this.h == c3299cM1.h && TX2.b(this.i, c3299cM1.i) && TX2.b(this.j, c3299cM1.j) && this.k == c3299cM1.k && TX2.b(this.l, c3299cM1.l) && TX2.b(this.m, c3299cM1.m) && this.n == c3299cM1.n && TX2.b(this.o, c3299cM1.o) && TX2.b(this.p, c3299cM1.p) && TX2.b(this.q, c3299cM1.q) && TX2.b(this.r, c3299cM1.r) && TX2.b(this.s, c3299cM1.s) && this.t == c3299cM1.t && TX2.b(this.u, c3299cM1.u) && TX2.b(this.v, c3299cM1.v) && TX2.b(this.w, c3299cM1.w) && TX2.b(this.x, c3299cM1.x) && TX2.b(this.y, c3299cM1.y);
    }

    public final boolean f(String str) {
        EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.P;
        EnumC3550dM1 enumC3550dM12 = this.h;
        return (enumC3550dM12 == enumC3550dM1 || enumC3550dM12 == EnumC3550dM1.S) && !e(str);
    }

    public final RL1 g(String str) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!TX2.b(((RL1) obj).a, str)) {
                break;
            }
        }
        return (RL1) obj;
    }

    public final ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (!TX2.b(((RL1) obj).a, str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        int hashCode = (this.h.hashCode() + AbstractC8232w42.d(this.g, IB0.d(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), this.e, 31), 31), 31)) * 31;
        String str = this.i;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int hashCode3 = (this.l.hashCode() + AbstractC2628Zg2.h((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.k)) * 31;
        Integer num = this.m;
        int i = AbstractC3637di0.i(this.n, (hashCode3 + (num == null ? 0 : num.hashCode())) * 31, 31);
        ZL1 zl1 = this.o;
        int hashCode4 = (i + (zl1 == null ? 0 : zl1.hashCode())) * 31;
        String str3 = this.p;
        int hashCode5 = (this.q.hashCode() + ((hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.r;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.s;
        int hashCode7 = (this.u.hashCode() + AbstractC2628Zg2.h((hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.t)) * 31;
        Integer num2 = this.v;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.w;
        int hashCode9 = (this.x.hashCode() + ((hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        C1427Ns1 c1427Ns1 = this.y;
        return hashCode9 + (c1427Ns1 != null ? c1427Ns1.hashCode() : 0);
    }

    public final Integer i(String str) {
        int i;
        C1427Ns1 c1427Ns1 = this.y;
        if (c1427Ns1 != null && str != null) {
            if (this.h == EnumC3550dM1.P) {
                if (c1427Ns1.a == this.f + 1 && TX2.b(c1427Ns1.b, str) && 1 <= (i = c1427Ns1.c) && i < 7) {
                    return Integer.valueOf(i);
                }
            }
        }
        return null;
    }

    public final String j(String str) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((RL1) obj).a, str)) {
                break;
            }
        }
        RL1 rl1 = (RL1) obj;
        if (rl1 != null) {
            return rl1.c;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomSnapshot(room=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", players=");
        sb.append(this.c);
        sb.append(", optionsJson=");
        sb.append(this.d);
        sb.append(", turn=");
        sb.append(this.e);
        sb.append(", seq=");
        sb.append(this.f);
        sb.append(", moves=");
        sb.append(this.g);
        sb.append(", status=");
        sb.append(this.h);
        sb.append(", result=");
        sb.append(this.i);
        sb.append(", reason=");
        sb.append(this.j);
        sb.append(", chatOpen=");
        sb.append(this.k);
        sb.append(", away=");
        sb.append(this.l);
        sb.append(", lastRoll=");
        sb.append(this.m);
        sb.append(", chatAsk=");
        int i = this.n;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "DECLINED" : "ASKED_BY_THEM" : "ASKED_BY_ME" : "NONE");
        sb.append(", outcome=");
        sb.append(this.o);
        sb.append(", drawOffer=");
        sb.append(this.p);
        sb.append(", rematch=");
        sb.append(this.q);
        sb.append(", nextRoom=");
        sb.append(this.r);
        sb.append(", chatRequestSeat=");
        sb.append(this.s);
        sb.append(", awayFromServer=");
        sb.append(this.t);
        sb.append(", claimableAt=");
        sb.append(this.u);
        sb.append(", size=");
        sb.append(this.v);
        sb.append(", host=");
        sb.append(this.w);
        sb.append(", left=");
        sb.append(this.x);
        sb.append(", pendingRoll=");
        sb.append(this.y);
        sb.append(")");
        return sb.toString();
    }
}
