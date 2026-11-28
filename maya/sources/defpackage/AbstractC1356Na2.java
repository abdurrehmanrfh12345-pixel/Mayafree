package defpackage;

import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: Na2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1356Na2 {
    public static final C2641Zk a = new C2641Zk(null, "camera2.streamSpec.streamUseCase", Long.TYPE);
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        HashMap hashMap2 = new HashMap();
        c = hashMap2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            EnumC7182rs2 enumC7182rs2 = EnumC7182rs2.O;
            hashSet.add(enumC7182rs2);
            hashMap.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(enumC7182rs2);
            hashSet2.add(EnumC7182rs2.P);
            hashMap.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            EnumC7182rs2 enumC7182rs22 = EnumC7182rs2.N;
            hashSet3.add(enumC7182rs22);
            hashMap.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            EnumC7182rs2 enumC7182rs23 = EnumC7182rs2.Q;
            hashSet4.add(enumC7182rs23);
            hashMap.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(enumC7182rs2);
            hashSet5.add(enumC7182rs22);
            hashSet5.add(enumC7182rs23);
            hashMap2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(enumC7182rs2);
            hashSet6.add(enumC7182rs23);
            hashMap2.put(3L, hashSet6);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [Ww, iM1] */
    public static C2377Ww a(InterfaceC5814mP interfaceC5814mP, long j) {
        C2641Zk c2641Zk = a;
        if (interfaceC5814mP.a(c2641Zk) && ((Long) interfaceC5814mP.h(c2641Zk)).longValue() == j) {
            return null;
        }
        C0120Bd1 m = C0120Bd1.m(interfaceC5814mP);
        m.p(c2641Zk, Long.valueOf(j));
        return new C4804iM1(m, 17);
    }

    public static boolean b(EnumC7182rs2 enumC7182rs2, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (enumC7182rs2 != EnumC7182rs2.R) {
            HashMap hashMap = b;
            return hashMap.containsKey(Long.valueOf(j)) && ((Set) hashMap.get(Long.valueOf(j))).contains(enumC7182rs2);
        }
        HashMap hashMap2 = c;
        if (!hashMap2.containsKey(Long.valueOf(j))) {
            return false;
        }
        Set set = (Set) hashMap2.get(Long.valueOf(j));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((EnumC7182rs2) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(InterfaceC5814mP interfaceC5814mP, EnumC7182rs2 enumC7182rs2) {
        if (((Boolean) interfaceC5814mP.d(InterfaceC6683ps2.J, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        C2641Zk c2641Zk = C3931et0.O;
        if (!interfaceC5814mP.a(c2641Zk)) {
            return false;
        }
        int intValue = ((Integer) interfaceC5814mP.h(c2641Zk)).intValue();
        int ordinal = enumC7182rs2.ordinal();
        return ordinal != 0 ? ordinal != 3 ? false : false : intValue == 2;
    }
}
