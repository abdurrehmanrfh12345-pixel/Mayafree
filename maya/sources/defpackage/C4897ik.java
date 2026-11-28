package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: ik, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4897ik extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ C6648pk Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4897ik(InterfaceC1367Nd1 interfaceC1367Nd1, C6648pk c6648pk, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = c6648pk;
        this.R = interfaceC1367Nd12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04b5  */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43 */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        long j;
        String str;
        String g;
        float f;
        boolean z2;
        Integer num;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_autoreply_allow_label, to), null, to, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    String str2 = (String) interfaceC1367Nd1.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C6648pk c6648pk = this.Q;
                    AbstractC6028nG.i(str2, new C4647hk(c6648pk, interfaceC1367Nd1, 4), d, false, false, null, null, AbstractC8801yM.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to, 12583296, 12582912, 0, 1965944);
                    AbstractC5106jZ2.g(null, to, 0);
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_autoreply_block_label, to), null, to, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    AbstractC6028nG.i((String) interfaceC1367Nd12.getValue(), new C4647hk(c6648pk, interfaceC1367Nd12, 5), d.d(c9113zb1, 1.0f), false, false, null, null, AbstractC8801yM.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1965944);
                    String g2 = p13.g(R.string.settings_safety_autoreply_match_note, to);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, a.q(c9113zb1, 0.0f, X51.b, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 48, 0, 65528);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                    float f2 = 0.0f;
                    if (((List) interfaceC1367Nd13.getValue()).isEmpty()) {
                        to2.b0(-1725665829);
                        String g3 = p13.g(R.string.settings_safety_autoreply_nothing_yet, to2);
                        C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                        to2.r(false);
                    } else {
                        ?? r2 = 0;
                        Object h = AbstractC4244g8.h(-1725400624, -1441132238, to2);
                        if (h == OO.a) {
                            h = new SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault());
                            to2.l0(h);
                        }
                        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) h;
                        Iterator it = ((List) AT0.c(to2, false, -1441128398, interfaceC1367Nd13)).iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            C9113zb1 c9113zb12 = C9113zb1.b;
                            if (hasNext) {
                                C5898mk c5898mk = (C5898mk) it.next();
                                InterfaceC0216Cb1 q = a.q(d.d(c9113zb12, 1.0f), 0.0f, 0.0f, 0.0f, X51.c, 7);
                                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, r2);
                                int i = to2.P;
                                InterfaceC3431ct1 n = to2.n();
                                InterfaceC0216Cb1 h2 = CP0.h(to2, q);
                                KO.f.getClass();
                                C0995Jo0 c0995Jo0 = JO.b;
                                if (!(to2.a instanceof InterfaceC1693Qh)) {
                                    AbstractC7216s03.c();
                                    throw null;
                                }
                                to2.f0();
                                if (to2.O) {
                                    to2.m(c0995Jo0);
                                } else {
                                    to2.o0();
                                }
                                YQ2.c(to2, JO.f, a);
                                YQ2.c(to2, JO.e, n);
                                C6060nO c6060nO = JO.g;
                                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                                    AbstractC4244g8.n(i, to2, i, c6060nO);
                                }
                                YQ2.c(to2, JO.d, h2);
                                StringBuilder i2 = AbstractC1815Rl1.i(simpleDateFormat.format(new Date(c5898mk.a)), "  ·  ");
                                i2.append(c5898mk.b);
                                String sb = i2.toString();
                                C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, f2);
                                C1589Ph c1589Ph = C1589Ph.a;
                                c1589Ph.a();
                                SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                                InterfaceC1367Nd1 interfaceC1367Nd14 = interfaceC1367Nd13;
                                AbstractC2020Tk2.b(sb, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                                String g4 = AbstractC6454oy.g(new StringBuilder("“"), c5898mk.c, "”");
                                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                                c1589Ph.a();
                                AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to2, 0, 0, 65530);
                                to2.b0(1563339055);
                                String str3 = c5898mk.d;
                                String str4 = c5898mk.e;
                                if (str4 == null || !AbstractC2396Xa2.p(str3)) {
                                    z = false;
                                } else {
                                    to2.b0(576326322);
                                    switch (str4.hashCode()) {
                                        case -2073669045:
                                            if (str4.equals("CHAT_CAP")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_chat_cap);
                                                break;
                                            }
                                            break;
                                        case -1437271593:
                                            if (str4.equals("NO_PACK")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_no_pack);
                                                break;
                                            }
                                            break;
                                        case -1042981258:
                                            if (str4.equals("SENSITIVE")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_sensitive);
                                                break;
                                            }
                                            break;
                                        case -621293489:
                                            if (str4.equals("NOT_LICENSED")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_not_licensed);
                                                break;
                                            }
                                            break;
                                        case -460760174:
                                            if (str4.equals("FROM_BOT")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_from_bot);
                                                break;
                                            }
                                            break;
                                        case -405405700:
                                            if (str4.equals("NOT_ALLOWED")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_not_allowed);
                                                break;
                                            }
                                            break;
                                        case 68091487:
                                            if (str4.equals("GROUP")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_group);
                                                break;
                                            }
                                            break;
                                        case 696544716:
                                            if (str4.equals("BLOCKED")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_blocked);
                                                break;
                                            }
                                            break;
                                        case 1149530793:
                                            if (str4.equals("NO_NOTIFICATION")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_no_notification);
                                                break;
                                            }
                                            break;
                                        case 1589867628:
                                            if (str4.equals("DAILY_CAP")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_daily_cap);
                                                break;
                                            }
                                            break;
                                        case 2004186664:
                                            if (str4.equals("SAVED_CONTACT")) {
                                                num = Integer.valueOf(R.string.settings_safety_autoreply_skip_saved_contact);
                                                break;
                                            }
                                            break;
                                    }
                                    num = null;
                                    String g5 = num != null ? p13.g(num.intValue(), to2) : str4.toLowerCase(Locale.ROOT).replace('_', ' ');
                                    z = false;
                                    to2.r(false);
                                    str3 = p13.h(R.string.settings_safety_autoreply_did_not_reply, new Object[]{g5}, to2);
                                }
                                to2.r(z);
                                C6655pl2 I5 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                                if (str4 != null) {
                                    c1589Ph.a();
                                    j = C1589Ph.c().q;
                                } else {
                                    c1589Ph.a();
                                    j = C1589Ph.c().p;
                                }
                                AbstractC2020Tk2.b(str3, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to2, 0, 0, 65530);
                                to2.b0(522342016);
                                to2.b0(1067661611);
                                String g6 = TX2.b(str4, "NO_NOTIFICATION") ? p13.g(R.string.settings_safety_autoreply_via_not_sent, to2) : "";
                                to2.r(false);
                                String str5 = c5898mk.f;
                                if (TX2.b(str5, "agentic")) {
                                    g = AT0.f(to2, 1067667232, R.string.settings_safety_autoreply_via_agentic, to2, false);
                                } else if (TX2.b(str5, "helper")) {
                                    g = AT0.f(to2, 1067670783, R.string.settings_safety_autoreply_via_helper, to2, false);
                                } else if (AbstractC2396Xa2.u(str5, "support:", false)) {
                                    to2.b0(-1261808375);
                                    String X = AbstractC1564Pa2.X("support:", str5);
                                    if (X.equals("agentic")) {
                                        g = AT0.f(to2, 1067679208, R.string.settings_safety_autoreply_via_support_agentic, to2, false);
                                    } else if (X.equals("helper")) {
                                        g = AT0.f(to2, 1067683303, R.string.settings_safety_autoreply_via_support_helper, to2, false);
                                    } else if (AbstractC2396Xa2.u(X, "hold:", false)) {
                                        to2.b0(1067688225);
                                        g = p13.h(R.string.settings_safety_autoreply_via_support_hold, new Object[]{FU2.o(AbstractC1564Pa2.X("hold:", X), to2)}, to2);
                                        to2.r(false);
                                    } else {
                                        g = AT0.f(to2, 1067695008, R.string.settings_safety_autoreply_via_support, to2, false);
                                    }
                                    to2.r(false);
                                } else if (AbstractC2396Xa2.u(str5, "default:", false)) {
                                    to2.b0(1067699876);
                                    String X2 = AbstractC1564Pa2.X("default:", str5);
                                    g = p13.g(X2.equals("offline") ? R.string.settings_safety_autoreply_via_default_offline : X2.equals("timeout") ? R.string.settings_safety_autoreply_via_default_timeout : X2.equals("no_model") ? R.string.settings_safety_autoreply_via_default_no_model : X2.equals("failed") ? R.string.settings_safety_autoreply_via_default_failed : X2.equals("empty") ? R.string.settings_safety_autoreply_via_default_empty : X2.equals("refused") ? R.string.settings_safety_autoreply_via_default_refused : X2.equals("unsafe") ? R.string.settings_safety_autoreply_via_default_unsafe : R.string.settings_safety_autoreply_via_default_other, to2);
                                    to2.r(false);
                                } else {
                                    to2.b0(-1260130345);
                                    String str6 = g6.length() > 0 ? g6 : null;
                                    to2.r(false);
                                    to2.r(false);
                                    str = str6;
                                    to2.b0(1563353231);
                                    if (str != null) {
                                        z2 = false;
                                        f = 0.0f;
                                    } else {
                                        C6655pl2 I6 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                                        c1589Ph.a();
                                        f = 0.0f;
                                        AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I6, to2, 0, 0, 65530);
                                        z2 = false;
                                    }
                                    to2.r(z2);
                                    to2.r(true);
                                    r2 = z2;
                                    f2 = f;
                                    simpleDateFormat = simpleDateFormat2;
                                    interfaceC1367Nd13 = interfaceC1367Nd14;
                                }
                                if (g6.length() != 0) {
                                    g = AbstractC3830eU.j(g, " ", g6);
                                }
                                to2.r(false);
                                str = g;
                                to2.b0(1563353231);
                                if (str != null) {
                                }
                                to2.r(z2);
                                to2.r(true);
                                r2 = z2;
                                f2 = f;
                                simpleDateFormat = simpleDateFormat2;
                                interfaceC1367Nd13 = interfaceC1367Nd14;
                            } else {
                                boolean z3 = r2;
                                to2.r(z3);
                                OV0.c(IB0.h(c9113zb12, X51.b, to2, R.string.settings_safety_autoreply_clear_log, to2), new C4224g3(this.Q, interfaceC1367Nd13, this.R, 4), d.d(c9113zb12, 1.0f), null, false, 0L, to2, 384, 56);
                                to2.r(z3);
                            }
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }
}
