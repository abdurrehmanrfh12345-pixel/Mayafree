package androidx.work.impl;

import defpackage.C0519Ez0;
import defpackage.C1121Kt2;
import defpackage.C1476Oe2;
import defpackage.C2608Zb2;
import defpackage.C3874ef;
import defpackage.C4275gF2;
import defpackage.C4526hF2;
import defpackage.C5087jV;
import defpackage.C6027nF2;
import defpackage.C6510pB1;
import defpackage.C6527pF2;
import defpackage.HE1;
import defpackage.InterfaceC7618tc2;
import defpackage.OE2;
import defpackage.U91;
import defpackage.WW;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile C6027nF2 k;
    public volatile WW l;
    public volatile C6527pF2 m;
    public volatile C1476Oe2 n;
    public volatile C4275gF2 o;
    public volatile C4526hF2 p;
    public volatile C6510pB1 q;

    @Override // androidx.work.impl.WorkDatabase
    public final C0519Ez0 d() {
        return new C0519Ez0(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC7618tc2 e(C5087jV c5087jV) {
        return c5087jV.c.e(new C2608Zb2(c5087jV.a, c5087jV.b, new C3874ef(c5087jV, new C1121Kt2(this)), false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final WW f() {
        WW ww;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new WW(this);
                }
                ww = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ww;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final List g() {
        return Arrays.asList(new U91(13, 14, 10), new OE2(0), new U91(16, 17, 11), new U91(17, 18, 12), new U91(18, 19, 13), new OE2(1));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Set i() {
        return new HashSet();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Map j() {
        HashMap hashMap = new HashMap();
        hashMap.put(C6027nF2.class, Collections.emptyList());
        hashMap.put(WW.class, Collections.emptyList());
        hashMap.put(C6527pF2.class, Collections.emptyList());
        hashMap.put(C1476Oe2.class, Collections.emptyList());
        hashMap.put(C4275gF2.class, Collections.emptyList());
        hashMap.put(C4526hF2.class, Collections.emptyList());
        hashMap.put(C6510pB1.class, Collections.emptyList());
        hashMap.put(HE1.class, Collections.emptyList());
        return hashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C6510pB1 m() {
        C6510pB1 c6510pB1;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new C6510pB1(this);
                }
                c6510pB1 = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6510pB1;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C1476Oe2 q() {
        C1476Oe2 c1476Oe2;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new C1476Oe2(this);
                }
                c1476Oe2 = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1476Oe2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C4275gF2 s() {
        C4275gF2 c4275gF2;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new C4275gF2((WorkDatabase) this);
                }
                c4275gF2 = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4275gF2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C4526hF2 t() {
        C4526hF2 c4526hF2;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new C4526hF2(this);
                }
                c4526hF2 = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4526hF2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C6027nF2 u() {
        C6027nF2 c6027nF2;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new C6027nF2(this);
                }
                c6027nF2 = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6027nF2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C6527pF2 v() {
        C6527pF2 c6527pF2;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new C6527pF2(this);
                }
                c6527pF2 = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6527pF2;
    }
}
