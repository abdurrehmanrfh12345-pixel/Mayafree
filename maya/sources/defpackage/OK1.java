package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public final class OK1 extends AbstractC7820uQ2 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final AbstractC7820uQ2 e;

    public OK1(VL vl, AbstractC7820uQ2 abstractC7820uQ2) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (SW sw : vl.b) {
            int i = sw.c;
            boolean z = i == 0;
            int i2 = sw.b;
            Class cls = sw.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(cls);
                } else {
                    hashSet.add(cls);
                }
            } else if (i == 2) {
                hashSet3.add(cls);
            } else if (i2 == 2) {
                hashSet5.add(cls);
            } else {
                hashSet2.add(cls);
            }
        }
        if (!vl.f.isEmpty()) {
            hashSet.add(ZD1.class);
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.c = Collections.unmodifiableSet(hashSet4);
        this.d = Collections.unmodifiableSet(hashSet5);
        this.e = abstractC7820uQ2;
    }

    @Override // defpackage.AbstractC7820uQ2
    public final Object e(Class cls) {
        if (!this.a.contains(cls)) {
            throw new RuntimeException("Attempting to request an undeclared dependency " + cls + ".");
        }
        Object e = this.e.e(cls);
        if (!cls.equals(ZD1.class)) {
            return e;
        }
        return new Object();
    }

    @Override // defpackage.AbstractC7820uQ2
    public final UD1 f(Class cls) {
        if (this.b.contains(cls)) {
            return this.e.f(cls);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<" + cls + ">.");
    }

    @Override // defpackage.AbstractC7820uQ2
    public final Set h(Class cls) {
        if (this.c.contains(cls)) {
            return this.e.h(cls);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Set<" + cls + ">.");
    }

    @Override // defpackage.AbstractC7820uQ2
    public final UD1 i(Class cls) {
        if (this.d.contains(cls)) {
            return this.e.i(cls);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<Set<" + cls + ">>.");
    }
}
