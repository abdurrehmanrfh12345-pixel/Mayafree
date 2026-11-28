package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: Vj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2222Vj0 implements FO1, InterfaceC6396oj1, T50 {
    public final Context N;
    public final C8091vW P;
    public boolean Q;
    public final PC1 T;
    public final C4275gF2 U;
    public final C7063rP V;
    public Boolean X;
    public final C9126ze2 Y;
    public final C3773eF2 Z;
    public final C1527Or1 a0;
    public final HashMap O = new HashMap();
    public final Object R = new Object();
    public final C5954my S = new C5954my(1);
    public final HashMap W = new HashMap();

    static {
        C7363sb1.t("GreedyScheduler");
    }

    public C2222Vj0(Context context, C7063rP c7063rP, C2032Tn2 c2032Tn2, PC1 pc1, C4275gF2 c4275gF2, C3773eF2 c3773eF2) {
        this.N = context;
        C0555Fi0 c0555Fi0 = c7063rP.c;
        C4804iM1 c4804iM1 = c7063rP.f;
        this.P = new C8091vW(this, c4804iM1, c0555Fi0);
        this.a0 = new C1527Or1(c4804iM1, c4275gF2);
        this.Z = c3773eF2;
        this.Y = new C9126ze2(c2032Tn2);
        this.V = c7063rP;
        this.T = pc1;
        this.U = c4275gF2;
    }

    @Override // defpackage.FO1
    public final void a(String str) {
        Runnable runnable;
        if (this.X == null) {
            this.X = Boolean.valueOf(KC1.a(this.N));
        }
        if (!this.X.booleanValue()) {
            C7363sb1.m().getClass();
            return;
        }
        if (!this.Q) {
            this.T.a(this);
            this.Q = true;
        }
        C7363sb1.m().getClass();
        C8091vW c8091vW = this.P;
        if (c8091vW != null && (runnable = (Runnable) c8091vW.d.remove(str)) != null) {
            ((Handler) c8091vW.b.O).removeCallbacks(runnable);
        }
        for (C92 c92 : this.S.d(str)) {
            this.a0.a(c92);
            this.U.p(c92, -512);
        }
    }

    @Override // defpackage.InterfaceC6396oj1
    public final void b(C5777mF2 c5777mF2, NQ nq) {
        boolean containsKey;
        SE2 d = AbstractC9086zU2.d(c5777mF2);
        boolean z = nq instanceof LQ;
        C4275gF2 c4275gF2 = this.U;
        C1527Or1 c1527Or1 = this.a0;
        C5954my c5954my = this.S;
        if (!z) {
            C7363sb1 m = C7363sb1.m();
            d.toString();
            m.getClass();
            C92 c = c5954my.c(d);
            if (c != null) {
                c1527Or1.a(c);
                c4275gF2.p(c, ((MQ) nq).a);
                return;
            }
            return;
        }
        synchronized (c5954my.a) {
            containsKey = c5954my.b.containsKey(d);
        }
        if (containsKey) {
            return;
        }
        C7363sb1 m2 = C7363sb1.m();
        d.toString();
        m2.getClass();
        C92 e = c5954my.e(d);
        c1527Or1.b(e);
        c4275gF2.n(e, null);
    }

    @Override // defpackage.FO1
    public final void c(C5777mF2... c5777mF2Arr) {
        boolean containsKey;
        long max;
        boolean containsKey2;
        if (this.X == null) {
            this.X = Boolean.valueOf(KC1.a(this.N));
        }
        if (!this.X.booleanValue()) {
            C7363sb1.m().getClass();
            return;
        }
        if (!this.Q) {
            this.T.a(this);
            this.Q = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int length = c5777mF2Arr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            C5777mF2 c5777mF2 = c5777mF2Arr[i2];
            SE2 d = AbstractC9086zU2.d(c5777mF2);
            C5954my c5954my = this.S;
            synchronized (c5954my.a) {
                containsKey = c5954my.b.containsKey(d);
            }
            if (!containsKey) {
                synchronized (this.R) {
                    try {
                        SE2 d2 = AbstractC9086zU2.d(c5777mF2);
                        C2118Uj0 c2118Uj0 = (C2118Uj0) this.W.get(d2);
                        if (c2118Uj0 == null) {
                            int i3 = c5777mF2.k;
                            this.V.c.getClass();
                            c2118Uj0 = new C2118Uj0(i3, System.currentTimeMillis());
                            this.W.put(d2, c2118Uj0);
                        }
                        max = (Math.max((c5777mF2.k - c2118Uj0.a) - 5, i) * 30000) + c2118Uj0.b;
                    } finally {
                    }
                }
                long max2 = Math.max(c5777mF2.a(), max);
                this.V.c.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (c5777mF2.b != 1) {
                    continue;
                } else if (currentTimeMillis < max2) {
                    C8091vW c8091vW = this.P;
                    if (c8091vW != null) {
                        HashMap hashMap = c8091vW.d;
                        Runnable runnable = (Runnable) hashMap.remove(c5777mF2.a);
                        C4804iM1 c4804iM1 = c8091vW.b;
                        if (runnable != null) {
                            ((Handler) c4804iM1.O).removeCallbacks(runnable);
                        }
                        RunnableC2622Zf0 runnableC2622Zf0 = new RunnableC2622Zf0((Object) c8091vW, (Object) c5777mF2, false, 6);
                        hashMap.put(c5777mF2.a, runnableC2622Zf0);
                        c8091vW.c.getClass();
                        ((Handler) c4804iM1.O).postDelayed(runnableC2622Zf0, max2 - System.currentTimeMillis());
                    }
                } else if (c5777mF2.b()) {
                    if (c5777mF2.j.c) {
                        C7363sb1 m = C7363sb1.m();
                        c5777mF2.toString();
                        m.getClass();
                    } else if (!r6.h.isEmpty()) {
                        C7363sb1 m2 = C7363sb1.m();
                        c5777mF2.toString();
                        m2.getClass();
                    } else {
                        hashSet.add(c5777mF2);
                        hashSet2.add(c5777mF2.a);
                    }
                } else {
                    C5954my c5954my2 = this.S;
                    SE2 d3 = AbstractC9086zU2.d(c5777mF2);
                    synchronized (c5954my2.a) {
                        containsKey2 = c5954my2.b.containsKey(d3);
                    }
                    if (!containsKey2) {
                        C7363sb1.m().getClass();
                        C92 e = this.S.e(AbstractC9086zU2.d(c5777mF2));
                        this.a0.b(e);
                        this.U.n(e, null);
                    }
                }
            }
            i2++;
            i = 0;
        }
        synchronized (this.R) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    C7363sb1.m().getClass();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        C5777mF2 c5777mF22 = (C5777mF2) it.next();
                        SE2 d4 = AbstractC9086zU2.d(c5777mF22);
                        if (!this.O.containsKey(d4)) {
                            this.O.put(d4, KE2.a(this.Y, c5777mF22, this.Z.b, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.T50
    public final void d(SE2 se2, boolean z) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        C92 c = this.S.c(se2);
        if (c != null) {
            this.a0.a(c);
        }
        synchronized (this.R) {
            interfaceC1974Sz0 = (InterfaceC1974Sz0) this.O.remove(se2);
        }
        if (interfaceC1974Sz0 != null) {
            C7363sb1 m = C7363sb1.m();
            Objects.toString(se2);
            m.getClass();
            interfaceC1974Sz0.g(null);
        }
        if (z) {
            return;
        }
        synchronized (this.R) {
            this.W.remove(se2);
        }
    }

    @Override // defpackage.FO1
    public final boolean e() {
        return false;
    }
}
