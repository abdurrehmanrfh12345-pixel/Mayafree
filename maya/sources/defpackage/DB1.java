package defpackage;

import android.os.Trace;
import java.util.List;

/* loaded from: classes.dex */
public final class DB1 implements InterfaceC6275oF0 {
    public final int a;
    public final long b;
    public final EB1 c;
    public InterfaceC0841Ib2 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public C1905Si h;
    public boolean i;
    public final /* synthetic */ C0556Fi1 j;

    public DB1(C0556Fi1 c0556Fi1, int i, long j, EB1 eb1) {
        this.j = c0556Fi1;
        this.a = i;
        this.b = j;
        this.c = eb1;
    }

    @Override // defpackage.InterfaceC6275oF0
    public final void a() {
        this.i = true;
    }

    public final boolean b(C2728a5 c2728a5) {
        List list;
        if (!c()) {
            return false;
        }
        Object d = ((InterfaceC4022fF0) ((C3771eF0) this.j.O).b.a()).d(this.a);
        boolean z = this.d != null;
        EB1 eb1 = this.c;
        if (!z) {
            long c = (d == null || ((C0016Ad1) eb1.P).b(d) < 0) ? eb1.N : ((C0016Ad1) eb1.P).c(d);
            long h = c2728a5.h();
            if ((!this.i || h <= 0) && c >= h) {
                return true;
            }
            long nanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                d();
                Trace.endSection();
                long nanoTime2 = System.nanoTime() - nanoTime;
                if (d != null) {
                    C0016Ad1 c0016Ad1 = (C0016Ad1) eb1.P;
                    int b = c0016Ad1.b(d);
                    ((C0016Ad1) eb1.P).e(EB1.c(eb1, nanoTime2, b >= 0 ? c0016Ad1.c[b] : 0L), d);
                }
                eb1.N = EB1.c(eb1, nanoTime2, eb1.N);
            } finally {
            }
        }
        if (!this.i) {
            if (!this.g) {
                if (c2728a5.h() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    this.h = f();
                    this.g = true;
                } finally {
                }
            }
            C1905Si c1905Si = this.h;
            if (c1905Si != null) {
                List[] listArr = (List[]) c1905Si.Q;
                int i = c1905Si.N;
                List list2 = (List) c1905Si.P;
                if (i < list2.size()) {
                    if (!(!((DB1) c1905Si.R).f)) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request".toString());
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (c1905Si.N < list2.size()) {
                        try {
                            if (listArr[c1905Si.N] == null) {
                                if (c2728a5.h() <= 0) {
                                    return true;
                                }
                                int i2 = c1905Si.N;
                                C6525pF0 c6525pF0 = (C6525pF0) list2.get(i2);
                                InterfaceC0543Ff0 interfaceC0543Ff0 = c6525pF0.a;
                                if (interfaceC0543Ff0 == null) {
                                    list = H30.N;
                                } else {
                                    C6025nF0 c6025nF0 = new C6025nF0(c6525pF0);
                                    interfaceC0543Ff0.l(c6025nF0);
                                    list = c6025nF0.a;
                                }
                                listArr[i2] = list;
                            }
                            List list3 = listArr[c1905Si.N];
                            while (c1905Si.O < list3.size()) {
                                if (((DB1) list3.get(c1905Si.O)).b(c2728a5)) {
                                    return true;
                                }
                                c1905Si.O++;
                            }
                            c1905Si.O = 0;
                            c1905Si.N++;
                        } finally {
                        }
                    }
                }
            }
        }
        if (!this.e) {
            long j = this.b;
            int i3 = (int) (3 & j);
            int i4 = (((i3 & 2) >> 1) * 3) + ((i3 & 1) << 1);
            if ((((int) (j >> 33)) & ((1 << (i4 + 13)) - 1)) - 1 != 0) {
                if ((((1 << (18 - i4)) - 1) & ((int) (j >> (i4 + 46)))) - 1 != 0) {
                    long c2 = (d == null || ((C0016Ad1) eb1.Q).b(d) < 0) ? eb1.O : ((C0016Ad1) eb1.Q).c(d);
                    long h2 = c2728a5.h();
                    if ((!this.i || h2 <= 0) && c2 >= h2) {
                        return true;
                    }
                    long nanoTime3 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        e(j);
                        Trace.endSection();
                        long nanoTime4 = System.nanoTime() - nanoTime3;
                        if (d != null) {
                            C0016Ad1 c0016Ad12 = (C0016Ad1) eb1.Q;
                            int b2 = c0016Ad12.b(d);
                            ((C0016Ad1) eb1.Q).e(EB1.c(eb1, nanoTime4, b2 >= 0 ? c0016Ad12.c[b2] : 0L), d);
                        }
                        eb1.O = EB1.c(eb1, nanoTime4, eb1.O);
                    } finally {
                    }
                }
            }
        }
        return false;
    }

    public final boolean c() {
        if (!this.f) {
            int b = ((InterfaceC4022fF0) ((C3771eF0) this.j.O).b.a()).b();
            int i = this.a;
            if (i >= 0 && i < b) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC6275oF0
    public final void cancel() {
        if (this.f) {
            return;
        }
        this.f = true;
        InterfaceC0841Ib2 interfaceC0841Ib2 = this.d;
        if (interfaceC0841Ib2 != null) {
            interfaceC0841Ib2.a();
        }
        this.d = null;
    }

    public final void d() {
        if (!c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()".toString());
        }
        if (this.d != null) {
            throw new IllegalArgumentException("Request was already composed!".toString());
        }
        C0556Fi1 c0556Fi1 = this.j;
        InterfaceC4022fF0 interfaceC4022fF0 = (InterfaceC4022fF0) ((C3771eF0) c0556Fi1.O).b.a();
        int i = this.a;
        Object key = interfaceC4022fF0.getKey(i);
        this.d = ((C1049Kb2) c0556Fi1.P).a().g(key, ((C3771eF0) c0556Fi1.O).a(i, key, interfaceC4022fF0.d(i)));
    }

    public final void e(long j) {
        if (!(!this.f)) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()".toString());
        }
        if (!(!this.e)) {
            throw new IllegalArgumentException("Request was already measured!".toString());
        }
        this.e = true;
        InterfaceC0841Ib2 interfaceC0841Ib2 = this.d;
        if (interfaceC0841Ib2 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()".toString());
        }
        int b = interfaceC0841Ib2.b();
        for (int i = 0; i < b; i++) {
            interfaceC0841Ib2.d(i, j);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [Si, java.lang.Object] */
    public final C1905Si f() {
        InterfaceC0841Ib2 interfaceC0841Ib2 = this.d;
        if (interfaceC0841Ib2 == null) {
            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states".toString());
        }
        ?? obj = new Object();
        interfaceC0841Ib2.c(new E41(obj, 4));
        List list = (List) obj.N;
        if (list == null) {
            return null;
        }
        ?? obj2 = new Object();
        obj2.R = this;
        obj2.P = list;
        obj2.Q = new List[list.size()];
        if (!list.isEmpty()) {
            return obj2;
        }
        throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append((Object) JQ.l(this.b));
        sb.append(", isComposed = ");
        sb.append(this.d != null);
        sb.append(", isMeasured = ");
        sb.append(this.e);
        sb.append(", isCanceled = ");
        return YK1.c(sb, this.f, " }");
    }
}
