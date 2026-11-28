package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class TV implements TD1 {
    public final /* synthetic */ int N = 0;
    public final TD1 O;
    public final TD1 P;
    public final TD1 Q;
    public final TD1 R;
    public final TD1 S;

    public TV(TV tv, C6402ol c6402ol, JM1 jm1) {
        C1310Mp0 c1310Mp0 = UP2.a;
        C2566Yr0 c2566Yr0 = WP2.a;
        this.O = c1310Mp0;
        this.P = c2566Yr0;
        this.Q = tv;
        this.R = c6402ol;
        this.S = jm1;
    }

    @Override // defpackage.TD1
    public final Object get() {
        switch (this.N) {
            case 0:
                return new SV((Executor) this.O.get(), (B91) this.P.get(), (C2598Yz0) this.Q.get(), (D50) this.R.get(), (InterfaceC7626te2) this.S.get());
            default:
                return new C2556Yo2((C5182js2) this.O.get(), (C5182js2) this.P.get(), (EO1) this.Q.get(), (C4431gs2) this.R.get(), (TE2) this.S.get());
        }
    }

    public TV(TD1 td1, TD1 td12, JM1 jm1, TD1 td13, TD1 td14) {
        this.O = td1;
        this.P = td12;
        this.Q = jm1;
        this.R = td13;
        this.S = td14;
    }
}
