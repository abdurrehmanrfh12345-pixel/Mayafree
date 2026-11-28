package defpackage;

import android.os.Handler;

/* renamed from: yu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC8940yu2 implements Runnable {
    public final /* synthetic */ int N = 0;
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ RunnableC8940yu2(C0397Du2 c0397Du2, C2300Wc2 c2300Wc2, InterfaceC1030Jx interfaceC1030Jx, C0501Eu2 c0501Eu2, int i) {
        this.P = c0397Du2;
        this.Q = c2300Wc2;
        this.R = interfaceC1030Jx;
        this.S = c0501Eu2;
        this.O = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        RunnableC3604da runnableC3604da;
        switch (this.N) {
            case 0:
                C0397Du2 c0397Du2 = (C0397Du2) this.P;
                InterfaceC1030Jx c = c0397Du2.c();
                InterfaceC1030Jx interfaceC1030Jx = (InterfaceC1030Jx) this.R;
                if (interfaceC1030Jx == c) {
                    c0397Du2.r = ((C2300Wc2) this.Q).c(interfaceC1030Jx);
                    ((InterfaceC1540Ou2) ((C0501Eu2) this.S).h(C0501Eu2.O)).c(c0397Du2.r, this.O);
                    c0397Du2.J();
                    return;
                }
                return;
            default:
                C6207ny2 c6207ny2 = (C6207ny2) this.P;
                String str = (String) this.Q;
                C1640Pt2 c1640Pt2 = (C1640Pt2) this.R;
                int i = this.O;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.S;
                try {
                    try {
                        c6207ny2.a(str, c1640Pt2, i);
                    } catch (Exception e) {
                        e.getMessage();
                        if (i != c6207ny2.f) {
                            return;
                        }
                        c6207ny2.b();
                        handler = c6207ny2.e;
                        runnableC3604da = new RunnableC3604da((C2544Yl2) interfaceC0439Ef0, 6);
                    }
                    if (i == c6207ny2.f) {
                        c6207ny2.b();
                        handler = c6207ny2.e;
                        runnableC3604da = new RunnableC3604da((C2544Yl2) interfaceC0439Ef0, 6);
                        handler.post(runnableC3604da);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (i == c6207ny2.f) {
                        c6207ny2.b();
                        c6207ny2.e.post(new RunnableC3604da((C2544Yl2) interfaceC0439Ef0, 6));
                    }
                    throw th;
                }
        }
    }

    public /* synthetic */ RunnableC8940yu2(C6207ny2 c6207ny2, String str, C1640Pt2 c1640Pt2, int i, C2544Yl2 c2544Yl2) {
        this.P = c6207ny2;
        this.Q = str;
        this.R = c1640Pt2;
        this.O = i;
        this.S = c2544Yl2;
    }
}
