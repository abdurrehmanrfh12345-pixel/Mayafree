package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: Bd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120Bd1 extends C7411sn1 implements InterfaceC5622ld1 {
    /* JADX WARN: Type inference failed for: r0v0, types: [sn1, Bd1] */
    public static C0120Bd1 g() {
        return new C7411sn1(new TreeMap(C7411sn1.O));
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [sn1, Bd1] */
    public static C0120Bd1 m(InterfaceC5814mP interfaceC5814mP) {
        TreeMap treeMap = new TreeMap(C7411sn1.O);
        for (C2641Zk c2641Zk : interfaceC5814mP.f()) {
            Set<EnumC5564lP> i = interfaceC5814mP.i(c2641Zk);
            ArrayMap arrayMap = new ArrayMap();
            for (EnumC5564lP enumC5564lP : i) {
                arrayMap.put(enumC5564lP, interfaceC5814mP.j(c2641Zk, enumC5564lP));
            }
            treeMap.put(c2641Zk, arrayMap);
        }
        return new C7411sn1(treeMap);
    }

    public final void o(C2641Zk c2641Zk, EnumC5564lP enumC5564lP, Object obj) {
        EnumC5564lP enumC5564lP2;
        EnumC5564lP enumC5564lP3;
        TreeMap treeMap = this.N;
        Map map = (Map) treeMap.get(c2641Zk);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(c2641Zk, arrayMap);
            arrayMap.put(enumC5564lP, obj);
            return;
        }
        EnumC5564lP enumC5564lP4 = (EnumC5564lP) Collections.min(map.keySet());
        if (Objects.equals(map.get(enumC5564lP4), obj) || !((enumC5564lP4 == (enumC5564lP2 = EnumC5564lP.N) && enumC5564lP == enumC5564lP2) || (enumC5564lP4 == (enumC5564lP3 = EnumC5564lP.O) && enumC5564lP == enumC5564lP3))) {
            map.put(enumC5564lP, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + c2641Zk.a + ", existing value (" + enumC5564lP4 + ")=" + map.get(enumC5564lP4) + ", conflicting (" + enumC5564lP + ")=" + obj);
    }

    public final void p(C2641Zk c2641Zk, Object obj) {
        o(c2641Zk, EnumC5564lP.P, obj);
    }
}
