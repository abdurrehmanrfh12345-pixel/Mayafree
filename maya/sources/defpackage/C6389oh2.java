package defpackage;

import com.getmaya.android.ui.terminal.TerminalReelActivity;

/* renamed from: oh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6389oh2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ TerminalReelActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6389oh2(long j, int i, TerminalReelActivity terminalReelActivity, int i2) {
        super(2);
        this.O = i2;
        this.P = j;
        this.Q = i;
        this.R = terminalReelActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(1733373550);
                    TerminalReelActivity terminalReelActivity = this.R;
                    boolean g = to.g(terminalReelActivity);
                    Object Q = to.Q();
                    if (g || Q == OO.a) {
                        Q = new C5776mF1(terminalReelActivity, 20);
                        to.l0(Q);
                    }
                    to.r(false);
                    int i = this.Q;
                    NJ2.a(this.P, i, (InterfaceC0439Ef0) Q, to, 0);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2734a61.a(AbstractC1416Np2.o(673390798, to2, new C6389oh2(this.P, this.Q, this.R, 0)), to2, 6);
                }
                return C0589Fq2.a;
        }
    }
}
