package defpackage;

import android.content.Context;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: Yw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2585Yw implements InterfaceC7432ss2 {
    public final C8349wY b;

    public C2585Yw(Context context) {
        this.b = C8349wY.b(context);
    }

    @Override // defpackage.InterfaceC7432ss2
    public final InterfaceC5814mP a(EnumC7182rs2 enumC7182rs2, int i) {
        C0120Bd1 g = C0120Bd1.g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        C0120Bd1 g2 = C0120Bd1.g();
        Range range = C1086Kl.e;
        ArrayList arrayList = new ArrayList();
        C1679Qd1 a = C1679Qd1.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int ordinal = enumC7182rs2.ordinal();
        int i2 = ordinal != 0 ? (ordinal == 3 || ordinal == 4) ? 3 : 1 : i == 2 ? 5 : 1;
        C2641Zk c2641Zk = InterfaceC6683ps2.C;
        ArrayList arrayList6 = new ArrayList(linkedHashSet);
        ArrayList arrayList7 = new ArrayList(arrayList2);
        ArrayList arrayList8 = new ArrayList(arrayList3);
        ArrayList arrayList9 = new ArrayList(arrayList5);
        ArrayList arrayList10 = new ArrayList(arrayList4);
        ArrayList arrayList11 = new ArrayList(hashSet);
        C7411sn1 e = C7411sn1.e(g2);
        ArrayList arrayList12 = new ArrayList(arrayList);
        C8380wf2 c8380wf2 = C8380wf2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = a.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
            arrayList9 = arrayList9;
            arrayList8 = arrayList8;
        }
        g.p(c2641Zk, new C4836iU1(arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, new C5458kz(arrayList11, e, i2, range, arrayList12, false, new C8380wf2(arrayMap), null), null));
        g.p(InterfaceC6683ps2.E, C2481Xw.a);
        HashSet hashSet2 = new HashSet();
        C0120Bd1 g3 = C0120Bd1.g();
        Range range2 = C1086Kl.e;
        ArrayList arrayList13 = new ArrayList();
        C1679Qd1 a2 = C1679Qd1.a();
        int ordinal2 = enumC7182rs2.ordinal();
        int i3 = ordinal2 != 0 ? (ordinal2 == 3 || ordinal2 == 4) ? 3 : 1 : i == 2 ? 5 : 2;
        C2641Zk c2641Zk2 = InterfaceC6683ps2.D;
        ArrayList arrayList14 = new ArrayList(hashSet2);
        C7411sn1 e2 = C7411sn1.e(g3);
        ArrayList arrayList15 = new ArrayList(arrayList13);
        C8380wf2 c8380wf22 = C8380wf2.b;
        ArrayMap arrayMap2 = new ArrayMap();
        Map map2 = a2.a;
        for (String str2 : map2.keySet()) {
            arrayMap2.put(str2, map2.get(str2));
        }
        g.p(c2641Zk2, new C5458kz(arrayList14, e2, i3, range2, arrayList15, false, new C8380wf2(arrayMap2), null));
        g.p(InterfaceC6683ps2.F, enumC7182rs2 == EnumC7182rs2.N ? C5184jt0.c : C0402Dw.a);
        EnumC7182rs2 enumC7182rs22 = EnumC7182rs2.O;
        C8349wY c8349wY = this.b;
        if (enumC7182rs2 == enumC7182rs22) {
            g.p(InterfaceC4186fu0.r, c8349wY.e());
        }
        g.p(InterfaceC4186fu0.m, Integer.valueOf(c8349wY.c(true).getRotation()));
        if (enumC7182rs2 == EnumC7182rs2.Q || enumC7182rs2 == EnumC7182rs2.R) {
            g.p(InterfaceC6683ps2.J, Boolean.TRUE);
        }
        return C7411sn1.e(g);
    }
}
