package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class JM1 implements TD1 {
    public final /* synthetic */ int N = 0;
    public final TD1 O;
    public final TD1 P;
    public final TD1 Q;
    public final TD1 R;

    public JM1(MT mt) {
        C1310Mp0 c1310Mp0 = UP2.a;
        C2566Yr0 c2566Yr0 = WP2.a;
        C3841eW2 c3841eW2 = GJ2.a;
        this.O = c1310Mp0;
        this.P = c2566Yr0;
        this.Q = c3841eW2;
        this.R = mt;
    }

    @Override // defpackage.TD1
    public final Object get() {
        switch (this.N) {
            case 0:
                return new IM1((C5182js2) this.O.get(), (C5182js2) this.P.get(), (C4651hl) this.Q.get(), (NO1) this.R.get());
            case 1:
                Context context = (Context) this.O.get();
                D50 d50 = (D50) this.P.get();
                C0566Fl c0566Fl = (C0566Fl) this.Q.get();
                return new C2598Yz0(context, d50, c0566Fl);
            default:
                return new TE2((Executor) this.O.get(), (D50) this.P.get(), (C2598Yz0) this.Q.get(), (InterfaceC7626te2) this.R.get());
        }
    }

    public JM1(TD1 td1, TD1 td12, JM1 jm1, TD1 td13) {
        this.O = td1;
        this.P = td12;
        this.Q = jm1;
        this.R = td13;
    }

    public JM1(C2711a1 c2711a1, TD1 td1, C0123Be0 c0123Be0) {
        C2566Yr0 c2566Yr0 = WP2.a;
        this.O = c2711a1;
        this.P = td1;
        this.Q = c0123Be0;
        this.R = c2566Yr0;
    }
}
