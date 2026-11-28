package defpackage;

import com.getmaya.android.R;

/* renamed from: rB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7008rB0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4006fB0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7008rB0(C4006fB0 c4006fB0, int i) {
        super(2);
        this.O = i;
        this.P = c4006fB0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C1854Rv0 b = TZ2.b();
                    C4006fB0 c4006fB0 = this.P;
                    String f = ((Boolean) c4006fB0.b.getValue()).booleanValue() ? AT0.f(to, 1250316173, R.string.shell_setup_hide_key, to, false) : AT0.f(to, 1250318445, R.string.shell_setup_show_key, to, false);
                    if (((Boolean) c4006fB0.b.getValue()).booleanValue()) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().q;
                    }
                    AbstractC0699Gs0.a(b, f, null, j, to, 0, 4);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(152556449);
                    C4006fB0 c4006fB02 = this.P;
                    boolean g = to2.g(c4006fB02);
                    Object Q = to2.Q();
                    if (g || Q == OO.a) {
                        Q = new C6759qB0(c4006fB02, 0);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    LU2.a((InterfaceC0439Ef0) Q, null, false, null, null, AbstractC1416Np2.o(-29396053, to2, new C7008rB0(c4006fB02, 0)), to2, 196608, 30);
                }
                return C0589Fq2.a;
        }
    }
}
