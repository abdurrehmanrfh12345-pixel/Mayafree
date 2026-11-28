package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: uU1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7835uU1 {
    public static C1854Rv0 a;

    public static C6836qU1 a(C6836qU1 c6836qU1) {
        C7314sP0 c7314sP0 = c6836qU1.N;
        c7314sP0.b();
        return c7314sP0.V > 0 ? c6836qU1 : C6836qU1.O;
    }

    public static final int b(int i, InterfaceC4022fF0 interfaceC4022fF0, Object obj) {
        int a2;
        return (obj == null || interfaceC4022fF0.b() == 0 || (i < interfaceC4022fF0.b() && obj.equals(interfaceC4022fF0.getKey(i))) || (a2 = interfaceC4022fF0.a(obj)) == -1) ? i : a2;
    }

    public static final C1854Rv0 c() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.CenterFocusStrong", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz a2 = AbstractC6454oy.a(12.0f, 8.0f);
        a2.g(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        a2.n(1.79f, 4.0f, 4.0f, 4.0f);
        a2.n(4.0f, -1.79f, 4.0f, -4.0f);
        a2.n(-1.79f, -4.0f, -4.0f, -4.0f);
        a2.e();
        a2.l(4.0f, 15.0f);
        a2.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        a2.r(3.0f);
        a2.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        a2.i(3.0f);
        a2.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        a2.n(-0.45f, -1.0f, -1.0f, -1.0f);
        a2.j(6.0f, 19.0f);
        a2.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        a2.r(-2.0f);
        a2.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        a2.e();
        a2.l(5.0f, 6.0f);
        a2.g(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        a2.i(2.0f);
        a2.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        a2.n(-0.45f, -1.0f, -1.0f, -1.0f);
        a2.j(5.0f, 3.0f);
        a2.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        a2.r(3.0f);
        a2.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        a2.n(1.0f, -0.45f, 1.0f, -1.0f);
        a2.j(5.0f, 6.0f);
        a2.e();
        a2.l(19.0f, 3.0f);
        a2.i(-3.0f);
        a2.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        a2.n(0.45f, 1.0f, 1.0f, 1.0f);
        a2.i(2.0f);
        a2.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        a2.r(2.0f);
        a2.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        a2.n(1.0f, -0.45f, 1.0f, -1.0f);
        a2.j(21.0f, 5.0f);
        a2.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a2.e();
        a2.l(19.0f, 18.0f);
        a2.g(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        a2.i(-2.0f);
        a2.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        a2.n(0.45f, 1.0f, 1.0f, 1.0f);
        a2.i(3.0f);
        a2.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        a2.r(-3.0f);
        a2.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        a2.n(-1.0f, 0.45f, -1.0f, 1.0f);
        a2.r(2.0f);
        a2.e();
        C1750Qv0.a(c1750Qv0, a2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static LinkedHashSet d(Set set, Object obj) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && TX2.b(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set e(Set set, Iterable iterable) {
        Collection<?> q0 = iterable instanceof Collection ? (Collection) iterable : SK.q0(iterable);
        if (q0.isEmpty()) {
            return SK.t0(set);
        }
        if (!(q0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(q0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!q0.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static LinkedHashSet f(Set set, Iterable iterable) {
        Integer valueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(valueOf != null ? set.size() + valueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        YK.w(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet g(Set set, Object obj) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static Set h(Object... objArr) {
        int length;
        int length2 = objArr.length;
        M30 m30 = M30.N;
        if (length2 <= 0 || (length = objArr.length) == 0) {
            return m30;
        }
        if (length == 1) {
            return Collections.singleton(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(objArr.length));
        AbstractC6140ni.I(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
