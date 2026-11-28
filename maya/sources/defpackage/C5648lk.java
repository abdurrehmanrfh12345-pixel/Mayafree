package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: lk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5648lk extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C8147vk O;
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C6648pk S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5648lk(C8147vk c8147vk, String str, int i, InterfaceC1367Nd1 interfaceC1367Nd1, C6648pk c6648pk, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(3);
        this.O = c8147vk;
        this.P = str;
        this.Q = i;
        this.R = interfaceC1367Nd1;
        this.S = c6648pk;
        this.T = interfaceC1367Nd12;
        this.U = context;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [int, boolean] */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String h;
        String R;
        TO to;
        boolean z;
        String h2;
        TO to2;
        String str;
        TO to3 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
            to3.V();
        } else {
            AbstractC5106jZ2.a(p13.g(R.string.settings_safety_autoreply_support_callout, to3), null, EnumC2685Zv.O, to3, 384, 2);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.c;
            String g = AT0.g(c9113zb1, f, to3, R.string.settings_safety_autoreply_support_toggle, to3);
            String g2 = p13.g(R.string.settings_safety_autoreply_off_by_default, to3);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
            Context context = this.U;
            C6648pk c6648pk = this.S;
            AbstractC5106jZ2.l(g, booleanValue, new C5480l4(c6648pk, interfaceC1367Nd1, interfaceC1367Nd12, context, 3), g2, null, false, "autoreply.support", to3, 1572864, 48);
            AbstractC5106jZ2.g(null, to3, 0);
            String g3 = p13.g(R.string.settings_safety_autoreply_strangers_toggle, to3);
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
            AbstractC5106jZ2.l(g3, ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new C4647hk(c6648pk, interfaceC1367Nd13, 6), ((Boolean) interfaceC1367Nd13.getValue()).booleanValue() ? AT0.m(to3, 740088504, R.string.settings_safety_autoreply_strangers_on, to3, false) : AT0.m(to3, 740188727, R.string.settings_safety_autoreply_strangers_off, to3, false), null, false, "autoreply.strangers", to3, 1572864, 48);
            AbstractC5106jZ2.g(null, to3, 0);
            C8147vk c8147vk = this.O;
            int ordinal = c8147vk.a.ordinal();
            if (ordinal == 0) {
                to3.b0(-668844958);
                h = p13.h(R.string.settings_safety_autoreply_support_writer_agentic, new Object[]{c8147vk.b}, to3);
                to3.r(false);
            } else {
                if (ordinal != 1) {
                    throw AbstractC5894mj.e(-669456981, to3, false);
                }
                h = AT0.m(to3, -668840077, R.string.settings_safety_autoreply_support_writer_helper, to3, false);
            }
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            C6655pl2 w = c1779Rc1.w();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(h, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, w, to3, 0, 0, 65530);
            String h3 = p13.h(R.string.settings_safety_autoreply_eyes_line, new Object[]{this.P}, to3);
            C6655pl2 w2 = c1779Rc1.w();
            c1589Ph.a();
            long j = C1589Ph.c().p;
            float f2 = X51.b;
            AbstractC2020Tk2.b(h3, a.q(c9113zb1, 0.0f, f2, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, w2, to3, 48, 0, 65528);
            String h4 = p13.h(R.string.settings_safety_autoreply_support_limits, new Object[]{"40", "400"}, to3);
            C6655pl2 y = c1779Rc1.y();
            c1589Ph.a();
            AbstractC2020Tk2.b(h4, a.q(c9113zb1, 0.0f, f2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y, to3, 48, 0, 65528);
            AbstractC5106jZ2.g(null, to3, 0);
            AbstractC5106jZ2.b(p13.h(R.string.settings_safety_autoreply_last_hours, new Object[]{"24"}, to3), null, to3, 0, 2);
            C8618xc2 c8618xc2 = (C8618xc2) this.W.getValue();
            if (c8618xc2 == null) {
                to3.b0(741827263);
                String g4 = p13.g(R.string.settings_safety_autoreply_reading_log, to3);
                C6655pl2 y2 = c1779Rc1.y();
                c1589Ph.a();
                AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y2, to3, 0, 0, 65530);
                to3.r(false);
            } else {
                to3.b0(742089647);
                int i = c8618xc2.i;
                int i2 = c8618xc2.h;
                int i3 = c8618xc2.g;
                int i4 = c8618xc2.c;
                boolean z2 = i4 == 0 && i3 == 0 && i2 == 0 && i == 0;
                List list = c8618xc2.e;
                if (z2) {
                    R = AT0.m(to3, 742031057, R.string.settings_safety_autoreply_nothing_yet, to3, false);
                } else {
                    to3.b0(742165101);
                    String valueOf = String.valueOf(i4);
                    int i5 = c8618xc2.b;
                    String f3 = p13.f(R.plurals.settings_safety_autoreply_summary_replies, i5, new Object[]{valueOf, String.valueOf(i5)}, to3);
                    String h5 = p13.h(R.string.settings_safety_autoreply_summary_need_you, new Object[]{String.valueOf(list.size())}, to3);
                    to3.b0(-668780543);
                    String h6 = i > 0 ? p13.h(R.string.settings_safety_autoreply_summary_not_sent, new Object[]{String.valueOf(i)}, to3) : null;
                    to3.r(false);
                    to3.b0(-668775938);
                    String h7 = i2 > 0 ? p13.h(R.string.settings_safety_autoreply_summary_no_pack, new Object[]{String.valueOf(i2)}, to3) : null;
                    to3.r(false);
                    R = SK.R(AbstractC6140ni.v(new String[]{f3, h5, h6, h7, i3 > 0 ? p13.h(R.string.settings_safety_autoreply_summary_personal, new Object[]{String.valueOf(i3)}, to3) : null}), " · ", null, null, null, 62);
                    to3.r(false);
                }
                String str2 = R;
                C6655pl2 w3 = c1779Rc1.w();
                c1589Ph.a();
                AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, w3, to3, 0, 0, 65530);
                String h8 = p13.h(R.string.settings_safety_autoreply_today_used, new Object[]{String.valueOf(this.Q), "400"}, to3);
                C6655pl2 y3 = c1779Rc1.y();
                c1589Ph.a();
                AbstractC2020Tk2.b(h8, a.q(c9113zb1, 0.0f, f2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y3, to3, 48, 0, 65528);
                if (!list.isEmpty()) {
                    C9113zb1 c9113zb12 = c9113zb1;
                    TO to4 = to3;
                    String g5 = AT0.g(c9113zb12, f, to4, R.string.settings_safety_autoreply_need_you_label, to4);
                    ?? r13 = 0;
                    Throwable th = null;
                    AbstractC5106jZ2.b(g5, null, to4, 0, 2);
                    to4.b0(-668740757);
                    List list2 = list;
                    TO to5 = to4;
                    for (C8368wc2 c8368wc2 : SK.l0(list2, 12)) {
                        InterfaceC0216Cb1 q = a.q(d.d(c9113zb12, 1.0f), 0.0f, 0.0f, 0.0f, X51.c, 7);
                        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to5, r13);
                        int i6 = to5.P;
                        InterfaceC3431ct1 n = to5.n();
                        InterfaceC0216Cb1 h9 = CP0.h(to5, q);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        if (!(to5.a instanceof InterfaceC1693Qh)) {
                            Throwable th2 = th;
                            AbstractC7216s03.c();
                            throw th2;
                        }
                        to5.f0();
                        if (to5.O) {
                            to5.m(c0995Jo0);
                        } else {
                            to5.o0();
                        }
                        YQ2.c(to5, JO.f, a);
                        YQ2.c(to5, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i6))) {
                            AbstractC4244g8.n(i6, to5, i6, c6060nO);
                        }
                        YQ2.c(to5, JO.d, h9);
                        String str3 = c8368wc2.a;
                        long longValue = ((Number) this.X.getValue()).longValue() - c8368wc2.c;
                        to5.b0(-1047822133);
                        long f4 = BU2.f(longValue / 60000, 0L);
                        if (f4 < 1) {
                            h2 = AT0.f(to5, 1309483459, R.string.settings_safety_autoreply_age_now, to5, r13);
                        } else if (f4 < 60) {
                            to5.b0(1309486003);
                            h2 = p13.h(R.string.settings_safety_autoreply_age_min, new Object[]{String.valueOf(f4)}, to5);
                            to5.r(r13);
                        } else if (f4 < 2880) {
                            to5.b0(1309489212);
                            h2 = p13.h(R.string.settings_safety_autoreply_age_hours, new Object[]{String.valueOf(f4 / 60)}, to5);
                            to5.r(r13);
                        } else {
                            to5.b0(1309492418);
                            h2 = p13.h(R.string.settings_safety_autoreply_age_days, new Object[]{String.valueOf(f4 / 1440)}, to5);
                            to5.r(r13);
                        }
                        to5.r(r13);
                        C6655pl2 y4 = c1779Rc1.y();
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        List list3 = list2;
                        C9113zb1 c9113zb13 = c9113zb12;
                        Throwable th3 = th;
                        TO to6 = to5;
                        AbstractC2020Tk2.b(str3 + "  ·  " + h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y4, to6, 0, 0, 65530);
                        if (c8368wc2.a().length() > 0) {
                            to2 = to6;
                            to2.b0(651074071);
                            str = p13.h(R.string.settings_safety_autoreply_hold_only, new Object[]{FU2.o(c8368wc2.a(), to2)}, to2);
                            to2.r(false);
                        } else {
                            to2 = to6;
                            boolean b = TX2.b(c8368wc2.e, "not_sent:no_notification");
                            String str4 = c8368wc2.b;
                            if (b) {
                                to2.b0(651079452);
                                if (AbstractC2396Xa2.p(str4)) {
                                    str = AT0.m(to2, 651080015, R.string.settings_safety_autoreply_written_undelivered, to2, false);
                                } else {
                                    to2.b0(651083606);
                                    str = str4 + " " + p13.g(R.string.settings_safety_autoreply_undelivered, to2);
                                    to2.r(false);
                                }
                                to2.r(false);
                            } else {
                                to2.b0(-1291120599);
                                if (AbstractC2396Xa2.p(str4)) {
                                    str4 = p13.g(R.string.settings_safety_autoreply_replied_needs_you, to2);
                                }
                                to2.r(false);
                                str = str4;
                            }
                        }
                        C6655pl2 w4 = c1779Rc1.w();
                        c1589Ph2.a();
                        TO to7 = to2;
                        AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, w4, to7, 0, 0, 65530);
                        to7.r(true);
                        to5 = to7;
                        list2 = list3;
                        c9113zb12 = c9113zb13;
                        th = th3;
                        r13 = 0;
                    }
                    TO to8 = to5;
                    List list4 = list2;
                    boolean z3 = r13;
                    to8.r(z3);
                    if (list4.size() > 12) {
                        String h10 = p13.h(R.string.settings_safety_autoreply_and_more, new Object[]{String.valueOf(list4.size() - 12)}, to8);
                        C6655pl2 y5 = c1779Rc1.y();
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(h10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, y5, to8, 0, 0, 65530);
                        to = to8;
                    } else {
                        to = to8;
                        z = z3;
                        to.r(z);
                    }
                } else {
                    to = to3;
                }
                z = false;
                to.r(z);
            }
        }
        return C0589Fq2.a;
    }
}
