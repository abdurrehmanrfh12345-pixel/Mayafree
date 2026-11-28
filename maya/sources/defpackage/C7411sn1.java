package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: sn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C7411sn1 implements InterfaceC5814mP {
    public static final C4356ga O;
    public static final C7411sn1 P;
    public final TreeMap N;

    static {
        C4356ga c4356ga = new C4356ga(6);
        O = c4356ga;
        P = new C7411sn1(new TreeMap(c4356ga));
    }

    public C7411sn1(TreeMap treeMap) {
        this.N = treeMap;
    }

    public static C7411sn1 e(InterfaceC5814mP interfaceC5814mP) {
        if (C7411sn1.class.equals(interfaceC5814mP.getClass())) {
            return (C7411sn1) interfaceC5814mP;
        }
        TreeMap treeMap = new TreeMap(O);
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

    @Override // defpackage.InterfaceC5814mP
    public final boolean a(C2641Zk c2641Zk) {
        return this.N.containsKey(c2641Zk);
    }

    @Override // defpackage.InterfaceC5814mP
    public final EnumC5564lP b(C2641Zk c2641Zk) {
        Map map = (Map) this.N.get(c2641Zk);
        if (map != null) {
            return (EnumC5564lP) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + c2641Zk);
    }

    @Override // defpackage.InterfaceC5814mP
    public final Object d(C2641Zk c2641Zk, Object obj) {
        try {
            return h(c2641Zk);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // defpackage.InterfaceC5814mP
    public final Set f() {
        return Collections.unmodifiableSet(this.N.keySet());
    }

    @Override // defpackage.InterfaceC5814mP
    public final Object h(C2641Zk c2641Zk) {
        Map map = (Map) this.N.get(c2641Zk);
        if (map != null) {
            return map.get((EnumC5564lP) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + c2641Zk);
    }

    @Override // defpackage.InterfaceC5814mP
    public final Set i(C2641Zk c2641Zk) {
        Map map = (Map) this.N.get(c2641Zk);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.InterfaceC5814mP
    public final Object j(C2641Zk c2641Zk, EnumC5564lP enumC5564lP) {
        Map map = (Map) this.N.get(c2641Zk);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + c2641Zk);
        }
        if (map.containsKey(enumC5564lP)) {
            return map.get(enumC5564lP);
        }
        throw new IllegalArgumentException("Option does not exist: " + c2641Zk + " with priority=" + enumC5564lP);
    }

    @Override // defpackage.InterfaceC5814mP
    public final void k(C0922Iw c0922Iw) {
        for (Map.Entry entry : this.N.tailMap(new C2641Zk(null, "camera2.captureRequest.option.", Void.class)).entrySet()) {
            if (!((C2641Zk) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            C2641Zk c2641Zk = (C2641Zk) entry.getKey();
            C0120Bd1 c0120Bd1 = ((C2273Vw) c0922Iw.O).b;
            InterfaceC5814mP interfaceC5814mP = (InterfaceC5814mP) c0922Iw.P;
            c0120Bd1.o(c2641Zk, interfaceC5814mP.b(c2641Zk), interfaceC5814mP.h(c2641Zk));
        }
    }
}
