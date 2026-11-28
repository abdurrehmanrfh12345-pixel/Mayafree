package defpackage;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: Ok2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1500Ok2 implements InterfaceC1132Kw1 {
    public final View a;
    public final C4526hF2 b;
    public final Executor c;
    public boolean d;
    public InterfaceC0543Ff0 e;
    public InterfaceC0543Ff0 f;
    public C0669Gk2 g;
    public C2478Xv0 h;
    public final ArrayList i;
    public final InterfaceC6021nE0 j;
    public Rect k;
    public final C6084nU l;
    public final C2199Vd1 m;
    public WB1 n;

    public C1500Ok2(View view, InterfaceC4258gB1 interfaceC4258gB1) {
        C4526hF2 c4526hF2 = new C4526hF2(view);
        final Choreographer choreographer = Choreographer.getInstance();
        Executor executor = new Executor() { // from class: Pk2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new ChoreographerFrameCallbackC4015fD1(runnable, 1));
            }
        };
        this.a = view;
        this.b = c4526hF2;
        this.c = executor;
        this.e = C3893ej2.Z;
        this.f = C3893ej2.a0;
        this.g = new C0669Gk2(C4904il2.b, 4, "");
        this.h = C2478Xv0.g;
        this.i = new ArrayList();
        this.j = AbstractC3102bZ2.d(new C5776mF1(this, 24));
        this.l = new C6084nU(interfaceC4258gB1, c4526hF2);
        this.m = new C2199Vd1(new EnumC1396Nk2[16]);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void a(C0669Gk2 c0669Gk2, C2478Xv0 c2478Xv0, C3721e22 c3721e22, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.d = true;
        this.g = c0669Gk2;
        this.h = c2478Xv0;
        this.e = c3721e22;
        this.f = interfaceC0543Ff0;
        i(EnumC1396Nk2.N);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void b() {
        i(EnumC1396Nk2.N);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void c(C0669Gk2 c0669Gk2, C0669Gk2 c0669Gk22) {
        boolean z = (C4904il2.a(this.g.b, c0669Gk22.b) && TX2.b(this.g.c, c0669Gk22.c)) ? false : true;
        this.g = c0669Gk22;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            IF1 if1 = (IF1) ((WeakReference) this.i.get(i)).get();
            if (if1 != null) {
                if1.d = c0669Gk22;
            }
        }
        C6084nU c6084nU = this.l;
        synchronized (c6084nU.c) {
            c6084nU.j = null;
            c6084nU.l = null;
            c6084nU.k = null;
            c6084nU.m = BR.V;
            c6084nU.n = null;
            c6084nU.o = null;
        }
        if (TX2.b(c0669Gk2, c0669Gk22)) {
            if (z) {
                C4526hF2 c4526hF2 = this.b;
                int e = C4904il2.e(c0669Gk22.b);
                int d = C4904il2.d(c0669Gk22.b);
                C4904il2 c4904il2 = this.g.c;
                int e2 = c4904il2 != null ? C4904il2.e(c4904il2.a) : -1;
                C4904il2 c4904il22 = this.g.c;
                ((InputMethodManager) ((InterfaceC6021nE0) c4526hF2.P).getValue()).updateSelection((View) c4526hF2.O, e, d, e2, c4904il22 != null ? C4904il2.d(c4904il22.a) : -1);
                return;
            }
            return;
        }
        if (c0669Gk2 != null && (!TX2.b(c0669Gk2.a.N, c0669Gk22.a.N) || (C4904il2.a(c0669Gk2.b, c0669Gk22.b) && !TX2.b(c0669Gk2.c, c0669Gk22.c)))) {
            C4526hF2 c4526hF22 = this.b;
            ((InputMethodManager) ((InterfaceC6021nE0) c4526hF22.P).getValue()).restartInput((View) c4526hF22.O);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            IF1 if12 = (IF1) ((WeakReference) this.i.get(i2)).get();
            if (if12 != null) {
                C0669Gk2 c0669Gk23 = this.g;
                C4526hF2 c4526hF23 = this.b;
                if (if12.h) {
                    if12.d = c0669Gk23;
                    if (if12.f) {
                        ((InputMethodManager) ((InterfaceC6021nE0) c4526hF23.P).getValue()).updateExtractedText((View) c4526hF23.O, if12.e, GX2.d(c0669Gk23));
                    }
                    C4904il2 c4904il23 = c0669Gk23.c;
                    int e3 = c4904il23 != null ? C4904il2.e(c4904il23.a) : -1;
                    C4904il2 c4904il24 = c0669Gk23.c;
                    int d2 = c4904il24 != null ? C4904il2.d(c4904il24.a) : -1;
                    long j = c0669Gk23.b;
                    ((InputMethodManager) ((InterfaceC6021nE0) c4526hF23.P).getValue()).updateSelection((View) c4526hF23.O, C4904il2.e(j), C4904il2.d(j), e3, d2);
                }
            }
        }
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void d() {
        i(EnumC1396Nk2.P);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void e() {
        i(EnumC1396Nk2.Q);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void f() {
        this.d = false;
        this.e = C3893ej2.b0;
        this.f = C3893ej2.c0;
        this.k = null;
        i(EnumC1396Nk2.O);
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void g(WF1 wf1) {
        Rect rect;
        this.k = new Rect(AbstractC4078fT0.e(wf1.a), AbstractC4078fT0.e(wf1.b), AbstractC4078fT0.e(wf1.c), AbstractC4078fT0.e(wf1.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // defpackage.InterfaceC1132Kw1
    public final void h(C0669Gk2 c0669Gk2, InterfaceC8641xi1 interfaceC8641xi1, C2332Wk2 c2332Wk2, C0121Bd2 c0121Bd2, WF1 wf1, WF1 wf12) {
        C6084nU c6084nU = this.l;
        synchronized (c6084nU.c) {
            try {
                c6084nU.j = c0669Gk2;
                c6084nU.l = interfaceC8641xi1;
                c6084nU.k = c2332Wk2;
                c6084nU.m = c0121Bd2;
                c6084nU.n = wf1;
                c6084nU.o = wf12;
                if (!c6084nU.e) {
                    if (c6084nU.d) {
                    }
                }
                c6084nU.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(EnumC1396Nk2 enumC1396Nk2) {
        this.m.c(enumC1396Nk2);
        if (this.n == null) {
            WB1 wb1 = new WB1(this, 13);
            this.c.execute(wb1);
            this.n = wb1;
        }
    }
}
