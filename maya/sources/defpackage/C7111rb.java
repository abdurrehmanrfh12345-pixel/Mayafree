package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: rb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7111rb implements InterfaceC1132Kw1 {
    public C5783mH0 a;
    public F82 b;
    public C7282sH0 c;
    public C8601xY1 d;

    @Override // defpackage.InterfaceC1132Kw1
    public final void a(C0669Gk2 c0669Gk2, C2478Xv0 c2478Xv0, C3721e22 c3721e22, InterfaceC0543Ff0 interfaceC0543Ff0) {
        j(new P2(c0669Gk2, this, c2478Xv0, c3721e22, interfaceC0543Ff0, 2));
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void b() {
        j(null);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void c(C0669Gk2 c0669Gk2, C0669Gk2 c0669Gk22) {
        C7282sH0 c7282sH0 = this.c;
        if (c7282sH0 != null) {
            boolean z = (C4904il2.a(c7282sH0.h.b, c0669Gk22.b) && TX2.b(c7282sH0.h.c, c0669Gk22.c)) ? false : true;
            c7282sH0.h = c0669Gk22;
            int size = c7282sH0.j.size();
            for (int i = 0; i < size; i++) {
                JF1 jf1 = (JF1) ((WeakReference) c7282sH0.j.get(i)).get();
                if (jf1 != null) {
                    jf1.g = c0669Gk22;
                }
            }
            C6033nH0 c6033nH0 = c7282sH0.m;
            synchronized (c6033nH0.c) {
                c6033nH0.j = null;
                c6033nH0.l = null;
                c6033nH0.k = null;
                c6033nH0.m = null;
                c6033nH0.n = null;
            }
            if (TX2.b(c0669Gk2, c0669Gk22)) {
                if (z) {
                    C7700tx0 c7700tx0 = c7282sH0.b;
                    int e = C4904il2.e(c0669Gk22.b);
                    int d = C4904il2.d(c0669Gk22.b);
                    C4904il2 c4904il2 = c7282sH0.h.c;
                    int e2 = c4904il2 != null ? C4904il2.e(c4904il2.a) : -1;
                    C4904il2 c4904il22 = c7282sH0.h.c;
                    c7700tx0.D().updateSelection((View) c7700tx0.O, e, d, e2, c4904il22 != null ? C4904il2.d(c4904il22.a) : -1);
                    return;
                }
                return;
            }
            if (c0669Gk2 != null && (!TX2.b(c0669Gk2.a.N, c0669Gk22.a.N) || (C4904il2.a(c0669Gk2.b, c0669Gk22.b) && !TX2.b(c0669Gk2.c, c0669Gk22.c)))) {
                C7700tx0 c7700tx02 = c7282sH0.b;
                c7700tx02.D().restartInput((View) c7700tx02.O);
                return;
            }
            int size2 = c7282sH0.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                JF1 jf12 = (JF1) ((WeakReference) c7282sH0.j.get(i2)).get();
                if (jf12 != null) {
                    C0669Gk2 c0669Gk23 = c7282sH0.h;
                    C7700tx0 c7700tx03 = c7282sH0.b;
                    if (jf12.k) {
                        jf12.g = c0669Gk23;
                        if (jf12.i) {
                            c7700tx03.D().updateExtractedText((View) c7700tx03.O, jf12.h, PU2.c(c0669Gk23));
                        }
                        C4904il2 c4904il23 = c0669Gk23.c;
                        int e3 = c4904il23 != null ? C4904il2.e(c4904il23.a) : -1;
                        C4904il2 c4904il24 = c0669Gk23.c;
                        int d2 = c4904il24 != null ? C4904il2.d(c4904il24.a) : -1;
                        long j = c0669Gk23.b;
                        c7700tx03.D().updateSelection((View) c7700tx03.O, C4904il2.e(j), C4904il2.d(j), e3, d2);
                    }
                }
            }
        }
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void d() {
        I62 i62;
        C5783mH0 c5783mH0 = this.a;
        if (c5783mH0 == null || (i62 = (I62) AbstractC8216w03.b(c5783mH0, AbstractC3560dP.n)) == null) {
            return;
        }
        ((BW) i62).b();
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void e() {
        I62 i62;
        C5783mH0 c5783mH0 = this.a;
        if (c5783mH0 == null || (i62 = (I62) AbstractC8216w03.b(c5783mH0, AbstractC3560dP.n)) == null) {
            return;
        }
        ((BW) i62).a();
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void f() {
        F82 f82 = this.b;
        if (f82 != null) {
            f82.g(null);
        }
        this.b = null;
        InterfaceC1160Ld1 i = i();
        if (i != null) {
            ((C8601xY1) i).m();
        }
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void g(WF1 wf1) {
        Rect rect;
        C7282sH0 c7282sH0 = this.c;
        if (c7282sH0 != null) {
            c7282sH0.l = new Rect(AbstractC4078fT0.e(wf1.a), AbstractC4078fT0.e(wf1.b), AbstractC4078fT0.e(wf1.c), AbstractC4078fT0.e(wf1.d));
            if (!c7282sH0.j.isEmpty() || (rect = c7282sH0.l) == null) {
                return;
            }
            c7282sH0.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void h(C0669Gk2 c0669Gk2, InterfaceC8641xi1 interfaceC8641xi1, C2332Wk2 c2332Wk2, C0121Bd2 c0121Bd2, WF1 wf1, WF1 wf12) {
        C7282sH0 c7282sH0 = this.c;
        if (c7282sH0 != null) {
            C6033nH0 c6033nH0 = c7282sH0.m;
            synchronized (c6033nH0.c) {
                try {
                    c6033nH0.j = c0669Gk2;
                    c6033nH0.l = interfaceC8641xi1;
                    c6033nH0.k = c2332Wk2;
                    c6033nH0.m = wf1;
                    c6033nH0.n = wf12;
                    if (!c6033nH0.e) {
                        if (c6033nH0.d) {
                        }
                    }
                    c6033nH0.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final InterfaceC1160Ld1 i() {
        C8601xY1 c8601xY1 = this.d;
        if (c8601xY1 != null) {
            return c8601xY1;
        }
        if (!AbstractC4112fb2.a) {
            return null;
        }
        C8601xY1 c = AbstractC4315gP2.c(1, 0, 3, 2);
        this.d = c;
        return c;
    }

    public final void j(P2 p2) {
        C5783mH0 c5783mH0 = this.a;
        if (c5783mH0 == null) {
            return;
        }
        this.b = c5783mH0.Z ? KX2.d(c5783mH0.E0(), null, 4, new C5533lH0(c5783mH0, new C6862qb(p2, this, c5783mH0, null), null), 1) : null;
    }

    public final void k(C5783mH0 c5783mH0) {
        if (this.a == c5783mH0) {
            this.a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + c5783mH0 + " but was " + this.a).toString());
    }
}
