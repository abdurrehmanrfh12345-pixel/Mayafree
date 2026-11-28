package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public final class VL {
    public final Set a;
    public final Set b;
    public final int c = 0;
    public final int d;
    public final InterfaceC4551hM e;
    public final Set f;

    public VL(HashSet hashSet, HashSet hashSet2, int i, InterfaceC4551hM interfaceC4551hM, Set set) {
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.d = i;
        this.e = interfaceC4551hM;
        this.f = Collections.unmodifiableSet(set);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [yb, java.lang.Object] */
    public static C8861yb a(Class cls) {
        Class[] clsArr = new Class[0];
        ?? obj = new Object();
        HashSet hashSet = new HashSet();
        obj.O = hashSet;
        obj.P = new HashSet();
        obj.N = 0;
        obj.R = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            AbstractC8582xT2.g(cls2, "Null interface");
        }
        Collections.addAll((HashSet) obj.O, clsArr);
        return obj;
    }

    public static VL b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            AbstractC8582xT2.g(cls2, "Null interface");
        }
        Collections.addAll(hashSet, clsArr);
        return new VL(new HashSet(hashSet), new HashSet(hashSet2), 0, new C2711a1(obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.a.toArray()) + ">{" + this.c + ", type=" + this.d + ", deps=" + Arrays.toString(this.b.toArray()) + "}";
    }
}
