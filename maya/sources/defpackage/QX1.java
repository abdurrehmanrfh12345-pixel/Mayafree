package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class QX1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ EnumC6462p R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QX1(boolean z, boolean z2, boolean z3, EnumC6462p enumC6462p, boolean z4, Context context, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.O = z;
        this.P = z2;
        this.Q = z3;
        this.R = enumC6462p;
        this.S = z4;
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C1854Rv0 h0 = M03.h0();
            String g = p13.g(R.string.shell_setup_battery_title, to);
            String g2 = p13.g(R.string.shell_setup_battery_why, to);
            Context context = this.T;
            boolean z = this.O;
            AbstractC7106rZ2.l(h0, g, g2, z, z ? null : new C3417cq(15, this.U, context), AbstractC1416Np2.o(2119848021, to, new C3671dr(z, 5)), to, 196608);
            C1854Rv0 d0 = M03.d0();
            String g3 = p13.g(R.string.shell_setup_overlay_title, to);
            String g4 = p13.g(R.string.shell_setup_overlay_why, to);
            boolean z2 = this.P;
            AbstractC7106rZ2.l(d0, g3, g4, z2, z2 ? null : new C6819qQ0(context, 26), AbstractC1416Np2.o(-1587665076, to, new C3671dr(z2, 6)), to, 196608);
            C1854Rv0 k0 = M03.k0();
            String g5 = p13.g(R.string.shell_setup_notif_title, to);
            String g6 = p13.g(R.string.shell_setup_notif_why, to);
            boolean z3 = this.Q;
            AbstractC7106rZ2.l(k0, g5, g6, z3, z3 ? null : new C6819qQ0(context, 27), AbstractC1416Np2.o(1813367309, to, new C3671dr(z3, 7)), to, 196608);
            EnumC6462p enumC6462p = EnumC6462p.N;
            EnumC6462p enumC6462p2 = this.R;
            boolean z4 = enumC6462p2 == enumC6462p || enumC6462p2 == EnumC6462p.O;
            C1854Rv0 h = M03.h();
            String g7 = p13.g(R.string.shell_setup_a11y_title, to);
            int ordinal = enumC6462p2.ordinal();
            AbstractC7106rZ2.l(h, g7, ordinal != 1 ? ordinal != 2 ? AT0.f(to, 214848767, R.string.shell_setup_a11y_why, to, false) : AT0.f(to, 214842983, R.string.shell_setup_a11y_why_stopped, to, false) : AT0.f(to, 214846089, R.string.shell_setup_a11y_why_rebinding, to, false), z4, z4 ? null : new C6819qQ0(context, 28), AbstractC1416Np2.o(919432398, to, new C3671dr(z4, 8)), to, 196608);
            C1854Rv0 b = PT2.b();
            String g8 = p13.g(R.string.shell_setup_assistant_title, to);
            String g9 = p13.g(R.string.shell_setup_assistant_why, to);
            boolean z5 = this.S;
            AbstractC7106rZ2.l(b, g8, g9, z5, z5 ? null : new C6819qQ0(context, 29), AbstractC1416Np2.o(25497487, to, new C3671dr(z5, 4)), to, 196608);
            C9113zb1 c9113zb1 = C9113zb1.b;
            String g10 = AT0.g(c9113zb1, X51.b, to, R.string.shell_setup_access_hint, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
        }
        return C0589Fq2.a;
    }
}
