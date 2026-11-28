package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: gI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4284gI extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ CI Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ String S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ String X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ C2663Zp1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4284gI(String str, String str2, CI ci, boolean z, String str3, int i, int i2, long j, Context context, String str4, List list, List list2, String str5, int i3, C2663Zp1 c2663Zp1) {
        super(3);
        this.O = str;
        this.P = str2;
        this.Q = ci;
        this.R = z;
        this.S = str3;
        this.T = i;
        this.U = i2;
        this.V = j;
        this.W = context;
        this.X = str4;
        this.Y = list;
        this.Z = list2;
        this.a0 = str5;
        this.b0 = i3;
        this.c0 = c2663Zp1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        long j;
        String str;
        String str2;
        C9113zb1 c9113zb1;
        boolean z;
        int i2;
        int i3;
        String str3;
        long j2;
        C9113zb1 c9113zb12;
        float f;
        String str4;
        C9113zb1 c9113zb13;
        C9113zb1 c9113zb14;
        TO to;
        boolean z2;
        int i4;
        C9113zb1 c9113zb15;
        TO to2;
        boolean z3;
        C9113zb1 c9113zb16;
        TO to3 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
            to3.V();
        } else {
            C9113zb1 c9113zb17 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(c9113zb17, 16);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
            int i5 = to3.P;
            InterfaceC3431ct1 n = to3.n();
            InterfaceC0216Cb1 h = CP0.h(to3, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z4 = to3.a instanceof InterfaceC1693Qh;
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to3, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to3, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to3, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to3, c6060nO4, h);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
            int i6 = to3.P;
            InterfaceC3431ct1 n2 = to3.n();
            InterfaceC0216Cb1 h2 = CP0.h(to3, c9113zb17);
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            YQ2.c(to3, c6060nO, b);
            YQ2.c(to3, c6060nO2, n2);
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to3, i6, c6060nO3);
            }
            YQ2.c(to3, c6060nO4, h2);
            C1854Rv0 z5 = M03.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(z5, null, d.l(c9113zb17, 18), C1589Ph.c().q, to3, 432, 0);
            float f2 = 8;
            AbstractC8216w03.a(to3, d.l(c9113zb17, f2));
            String g = p13.g(R.string.toolsui_code_coding_agent, to3);
            c1589Ph.a();
            long j3 = C1589Ph.c().p;
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            AbstractC2020Tk2.b(g, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to3, 0, 0, 65530);
            to3.r(true);
            AbstractC8216w03.a(to3, d.f(c9113zb17, f2));
            String str5 = this.O;
            if (AbstractC2396Xa2.p(str5)) {
                to3.b0(507393953);
                String g2 = p13.g(R.string.toolsui_code_nothing_building, to3);
                c1589Ph.a();
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.w(), to3, 0, 0, 65530);
                to3.r(false);
                to = to3;
            } else {
                to3.b0(507821133);
                c1589Ph.a();
                AbstractC2020Tk2.b(str5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.w(), to3, 0, 0, 65530);
                float f3 = 2;
                AbstractC8216w03.a(to3, d.f(c9113zb17, f3));
                String str6 = this.P;
                switch (str6.hashCode()) {
                    case -1281977283:
                        if (str6.equals("failed")) {
                            i = R.string.toolsui_code_st_not_finished;
                            break;
                        }
                        i = R.string.toolsui_code_st_idle;
                        break;
                    case 3089282:
                        if (str6.equals("done")) {
                            i = R.string.toolsui_code_st_finished;
                            break;
                        }
                        i = R.string.toolsui_code_st_idle;
                        break;
                    case 93113560:
                        if (str6.equals("asked")) {
                            i = R.string.toolsui_code_st_asked;
                            break;
                        }
                        i = R.string.toolsui_code_st_idle;
                        break;
                    case 476588369:
                        if (str6.equals("cancelled")) {
                            i = R.string.toolsui_code_st_cancelled;
                            break;
                        }
                        i = R.string.toolsui_code_st_idle;
                        break;
                    case 1550783935:
                        if (str6.equals("running")) {
                            i = R.string.toolsui_code_st_running;
                            break;
                        }
                        i = R.string.toolsui_code_st_idle;
                        break;
                    default:
                        i = R.string.toolsui_code_st_idle;
                        break;
                }
                String g3 = p13.g(i, to3);
                switch (str6.hashCode()) {
                    case -1281977283:
                        if (str6.equals("failed")) {
                            c1589Ph.a();
                            j = C1589Ph.c().k;
                            break;
                        }
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                        break;
                    case 3089282:
                        if (str6.equals("done")) {
                            c1589Ph.a();
                            j = C1589Ph.c().n;
                            break;
                        }
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                        break;
                    case 93113560:
                        if (str6.equals("asked")) {
                            c1589Ph.a();
                            j = C1589Ph.c().m;
                            break;
                        }
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                        break;
                    case 1550783935:
                        if (str6.equals("running")) {
                            c1589Ph.a();
                            j = C1589Ph.c().k;
                            break;
                        }
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                        break;
                    default:
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                        break;
                }
                AbstractC2020Tk2.b(g3, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to3, 0, 0, 65530);
                TO to4 = to3;
                to4.b0(-1923261840);
                String str7 = "";
                CI ci = this.Q;
                if (ci == null) {
                    str2 = "/";
                    str = "  ·  ";
                    c9113zb1 = c9113zb17;
                    z = false;
                } else {
                    String g4 = AT0.g(c9113zb17, 12, to4, R.string.toolsui_code_plan, to4);
                    int c = ci.c();
                    List<C4446gw1> list = ci.b;
                    String h3 = p13.h(R.string.toolsui_code_done_count, new Object[]{c + "/" + list.size()}, to4);
                    to4.b0(-1923252569);
                    int i7 = this.b0;
                    String s = i7 > 0 ? AbstractC5894mj.s("  ·  ", p13.h(R.string.toolsui_code_carried, new Object[]{String.valueOf(i7)}, to4)) : "";
                    to4.r(false);
                    c1589Ph.a();
                    str = "  ·  ";
                    str2 = "/";
                    AbstractC2020Tk2.b(g4 + "  ·  " + h3 + s, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to4, 0, 0, 65530);
                    C9113zb1 c9113zb18 = c9113zb17;
                    TO to5 = to4;
                    AbstractC8216w03.a(to5, d.f(c9113zb18, 4));
                    to5.b0(-1923242053);
                    for (C4446gw1 c4446gw1 : list) {
                        int ordinal = c4446gw1.d.ordinal();
                        if (ordinal != 0) {
                            i3 = 1;
                            if (ordinal != 1) {
                                i2 = 2;
                                if (ordinal == 2) {
                                    str3 = "[x]";
                                } else {
                                    if (ordinal != 3) {
                                        throw new RuntimeException();
                                    }
                                    str3 = "[!]";
                                }
                            } else {
                                i2 = 2;
                                str3 = "[>]";
                            }
                        } else {
                            i2 = 2;
                            i3 = 1;
                            str3 = "[ ]";
                        }
                        StringBuilder i8 = AbstractC1815Rl1.i(str3, "  ");
                        i8.append(c4446gw1.b);
                        String sb = i8.toString();
                        int ordinal2 = c4446gw1.d.ordinal();
                        if (ordinal2 == 0) {
                            C1589Ph.a.a();
                            j2 = C1589Ph.c().q;
                        } else if (ordinal2 == i3) {
                            C1589Ph.a.a();
                            j2 = C1589Ph.c().k;
                        } else if (ordinal2 == i2) {
                            C1589Ph.a.a();
                            j2 = C1589Ph.c().q;
                        } else {
                            if (ordinal2 != 3) {
                                throw new RuntimeException();
                            }
                            C1589Ph.a.a();
                            j2 = C1589Ph.c().k;
                        }
                        TO to6 = to5;
                        AbstractC2020Tk2.b(sb, a.q(c9113zb18, 0.0f, 0.0f, 0.0f, f3, 7), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to6, 48, 0, 65528);
                        to5 = to6;
                        c9113zb18 = c9113zb18;
                    }
                    c9113zb1 = c9113zb18;
                    to4 = to5;
                    z = false;
                    to4.r(false);
                }
                to4.r(z);
                to4.b0(-1923216846);
                if (this.R) {
                    C9113zb1 c9113zb19 = c9113zb1;
                    AbstractC8216w03.a(to4, d.f(c9113zb19, 10));
                    to4.b0(-1923215406);
                    String str8 = this.S;
                    if (!AbstractC2396Xa2.p(str8)) {
                        String h4 = p13.h(R.string.toolsui_code_working_now, new Object[]{str8}, to4);
                        C1589Ph.a.a();
                        TO to7 = to4;
                        AbstractC2020Tk2.b(h4, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                        i4 = 6;
                        c9113zb15 = c9113zb19;
                        to2 = to7;
                        AbstractC8216w03.a(to2, d.f(c9113zb15, 6));
                        z3 = false;
                    } else {
                        i4 = 6;
                        c9113zb15 = c9113zb19;
                        to2 = to4;
                        z3 = z;
                    }
                    to2.r(z3);
                    to2.b0(-1923192207);
                    int i9 = this.T;
                    if (i9 > 0) {
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        long j4 = C1589Ph.c().k;
                        c1589Ph2.a();
                        long j5 = C1589Ph.c().h;
                        InterfaceC0216Cb1 d = d.d(c9113zb15, 1.0f);
                        to2.b0(-1923188439);
                        int i10 = this.U;
                        boolean e = to2.e(i10) | to2.e(i9);
                        Object Q = to2.Q();
                        if (e || Q == OO.a) {
                            Q = new C4033fI(i10, i9, 0);
                            to2.l0(Q);
                        }
                        to2.r(z3);
                        AbstractC7517tD1.b((InterfaceC0439Ef0) Q, d, j4, j5, 0, 0.0f, null, to2, 48, 112);
                        AbstractC8216w03.a(to2, d.f(c9113zb15, i4));
                        String h5 = p13.h(R.string.toolsui_code_turn, new Object[]{i10 + str2 + i9}, to2);
                        long j6 = this.V;
                        if (j6 > 0) {
                            this.c0.h();
                            long f4 = BU2.f(System.currentTimeMillis() - j6, 0L);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            long minutes = timeUnit.toMinutes(f4);
                            long seconds = timeUnit.toSeconds(f4) % 60;
                            Context context = this.W;
                            str7 = str.concat(minutes > 0 ? AbstractC8320wQ2.h(context, R.string.toolsui_code_elapsed_ms, String.valueOf(minutes), String.valueOf(seconds)) : AbstractC8320wQ2.h(context, R.string.toolsui_code_elapsed_s, String.valueOf(seconds)));
                        }
                        c1589Ph2.a();
                        c9113zb16 = c9113zb15;
                        TO to8 = to2;
                        AbstractC2020Tk2.b(h5 + str7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to8, 0, 0, 65530);
                        to4 = to8;
                        z = false;
                    } else {
                        c9113zb16 = c9113zb15;
                        z = z3;
                        to4 = to2;
                    }
                    to4.r(z);
                    String str9 = this.X;
                    if (!AbstractC2396Xa2.p(str9)) {
                        C9113zb1 c9113zb110 = c9113zb16;
                        AbstractC8216w03.a(to4, d.f(c9113zb110, 4));
                        C1589Ph.a.a();
                        c9113zb12 = c9113zb110;
                        TO to9 = to4;
                        AbstractC2020Tk2.b(str9, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to9, 0, 0, 65530);
                        to4 = to9;
                        z = false;
                    } else {
                        c9113zb12 = c9113zb16;
                    }
                } else {
                    c9113zb12 = c9113zb1;
                }
                to4.r(z);
                to4.b0(-1923156186);
                List list2 = this.Y;
                if (!list2.isEmpty()) {
                    C9113zb1 c9113zb111 = c9113zb12;
                    AbstractC8216w03.a(to4, d.f(c9113zb111, 10));
                    String h6 = p13.h(R.string.toolsui_code_files, new Object[]{String.valueOf(list2.size())}, to4);
                    C1589Ph.a.a();
                    String str10 = "· ";
                    TO to10 = to4;
                    AbstractC2020Tk2.b(h6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to10, 0, 0, 65530);
                    float f5 = f3;
                    C9113zb1 c9113zb112 = c9113zb111;
                    TO to11 = to10;
                    AbstractC8216w03.a(to11, d.f(c9113zb112, f5));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String str11 = str10;
                        String s2 = AbstractC5894mj.s(str11, (String) it.next());
                        C1589Ph.a.a();
                        TO to12 = to11;
                        AbstractC2020Tk2.b(s2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to12, 0, 0, 65530);
                        to11 = to12;
                        str10 = str11;
                        c9113zb112 = c9113zb112;
                        f5 = f5;
                    }
                    c9113zb13 = c9113zb112;
                    f = f5;
                    str4 = str10;
                    to4 = to11;
                    z = false;
                } else {
                    f = f3;
                    str4 = "· ";
                    c9113zb13 = c9113zb12;
                }
                to4.r(z);
                to4.b0(-1923123002);
                List list3 = this.Z;
                if (!list3.isEmpty()) {
                    C9113zb1 c9113zb113 = c9113zb13;
                    String g5 = AT0.g(c9113zb113, 12, to4, R.string.toolsui_code_what_happened, to4);
                    C1589Ph.a.a();
                    TO to13 = to4;
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to13, 0, 0, 65530);
                    float f6 = f;
                    C9113zb1 c9113zb114 = c9113zb113;
                    TO to14 = to13;
                    AbstractC8216w03.a(to14, d.f(c9113zb114, f6));
                    Iterator it2 = SK.m0(12, list3).iterator();
                    while (it2.hasNext()) {
                        String str12 = str4;
                        String s3 = AbstractC5894mj.s(str12, (String) it2.next());
                        C1589Ph.a.a();
                        TO to15 = to14;
                        AbstractC2020Tk2.b(s3, a.q(c9113zb114, 0.0f, 0.0f, 0.0f, f6, 7), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to15, 48, 0, 65528);
                        to14 = to15;
                        str4 = str12;
                        f6 = f6;
                        c9113zb114 = c9113zb114;
                    }
                    c9113zb14 = c9113zb114;
                    to4 = to14;
                    z = false;
                } else {
                    c9113zb14 = c9113zb13;
                }
                to4.r(z);
                String str13 = this.a0;
                if (!AbstractC2396Xa2.p(str13)) {
                    AbstractC8216w03.a(to4, d.f(c9113zb14, 10));
                    String h7 = p13.h(R.string.toolsui_code_brain, new Object[]{str13}, to4);
                    C1589Ph.a.a();
                    TO to16 = to4;
                    AbstractC2020Tk2.b(h7, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to16, 0, 0, 65530);
                    to = to16;
                    z2 = false;
                } else {
                    to = to4;
                    z2 = z;
                }
                to.r(z2);
            }
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
