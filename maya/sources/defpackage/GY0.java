package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class GY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Object S;
    public Object T;
    public int U;
    public boolean V;
    public int W;
    public final /* synthetic */ MayaForegroundService X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GY0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.X = mayaForegroundService;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GY0(cs, this.X, this.Y);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x024e, code lost:
    
        if (r1 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0251, code lost:
    
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0262, code lost:
    
        r1 = r17.X;
        r2 = new defpackage.C1727Qp1[]{new defpackage.C1727Qp1("who", r9)};
        r1.getClass();
        r1 = com.getmaya.android.core.MayaForegroundService.r2("serviceIncomingCall", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0278, code lost:
    
        if (r1 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x027a, code lost:
    
        r2 = r17.X.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x027e, code lost:
    
        if (r2 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0280, code lost:
    
        defpackage.U41.V(r2, r1, false, false, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0283, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0260, code lost:
    
        if (r1 == null) goto L117;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0012. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0140 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0128 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0233 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d0  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        Object i;
        V41 v41;
        Object t;
        V41 v412;
        int i2;
        boolean z;
        String str2;
        Object h;
        String str3;
        String str4;
        V41 v413;
        String str5;
        Object f;
        String str6;
        String str7;
        int i3;
        String str8;
        Object h2;
        V41 v414;
        String str9;
        boolean z2;
        Object h3;
        String str10;
        U41 u41;
        W82 c;
        boolean z3;
        boolean z4;
        String r2;
        S82 s82;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.W;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        str = "";
        switch (i4) {
            case 0:
                LX2.c(obj);
                IW1 d = IW1.g.d(this.X.getApplicationContext());
                this.W = 1;
                i = AbstractC7070rQ2.i(d.f, this);
                if (i == enumC7579tT) {
                    return enumC7579tT;
                }
                v41 = (V41) i;
                if (C6719q10.c.D(this.X.getApplicationContext()).a()) {
                    C4536hI0 r = C4536hI0.w.r(this.X.getApplicationContext());
                    this.R = v41;
                    this.W = 2;
                    t = r.t(this);
                    if (t == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (((Boolean) t).booleanValue()) {
                        v412 = v41;
                        i2 = 1;
                        MayaForegroundService mayaForegroundService = this.X;
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        C0082Au Z1 = mayaForegroundService.Z1();
                        if (i2 != 0) {
                            v412.getClass();
                            z = true;
                        } else {
                            z = false;
                        }
                        v412.getClass();
                        Z1.p = z;
                        Z1.q = BU2.l(90, 0, 100);
                        if (v412.k && i2 == 0) {
                            return c0589Fq2;
                        }
                        str2 = this.Y;
                        if ((str2 != null || AbstractC2396Xa2.p(str2)) && this.X.B3 == null) {
                            this.R = v412;
                            this.U = i2;
                            this.W = 3;
                            if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        LV lv = AbstractC7349sY.b;
                        EY0 ey0 = new EY0(null, this.X, this.Y);
                        this.R = v412;
                        this.U = i2;
                        this.W = 4;
                        h = KX2.h(lv, ey0, this);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C1727Qp1 c1727Qp1 = (C1727Qp1) h;
                        str3 = (String) c1727Qp1.N;
                        str4 = (String) c1727Qp1.O;
                        if (str4 != null) {
                            MayaForegroundService mayaForegroundService2 = this.X;
                            this.R = v412;
                            this.S = str3;
                            this.T = str4;
                            this.U = i2;
                            this.W = 5;
                            f = MayaForegroundService.f(mayaForegroundService2, this);
                            if (f == enumC7579tT) {
                                return enumC7579tT;
                            }
                            v413 = v412;
                            str6 = str4;
                            str7 = (String) f;
                            if (str7 == null) {
                                for (int i5 = 0; i5 < str7.length(); i5++) {
                                    if (Character.isLetter(str7.charAt(i5))) {
                                        i3 = i2;
                                        str8 = str7;
                                    }
                                }
                                str5 = str3 == null ? str7 : str3;
                                LV lv2 = AbstractC7349sY.b;
                                FY0 fy0 = new FY0(null, this.X, str7);
                                this.R = v413;
                                this.S = str5;
                                this.T = null;
                                this.U = i2;
                                this.W = 6;
                                h2 = KX2.h(lv2, fy0, this);
                                if (h2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                v414 = v413;
                                str4 = (String) h2;
                                v413 = v414;
                                String str11 = str4;
                                i3 = i2;
                                str8 = str11;
                                str9 = this.Y;
                                if (str9 != null) {
                                    AbstractC2396Xa2.p(str9);
                                }
                                if (str5 != null) {
                                    AbstractC2396Xa2.p(str5);
                                }
                                InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                                C1310Mp0.z(this.X.getApplicationContext());
                                if (!this.X.C3) {
                                    return c0589Fq2;
                                }
                                if (i3 != 0) {
                                    MayaForegroundService mayaForegroundService3 = this.X;
                                    String str12 = v413.h;
                                    this.R = null;
                                    this.S = null;
                                    this.T = null;
                                    this.W = 7;
                                    return MayaForegroundService.V(mayaForegroundService3, str5, str8, str12, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
                                }
                                EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.D5.getValue();
                                z2 = (this.X.d0 || this.X.O == null || (enumC5732m41 != EnumC5732m41.P && enumC5732m41 != EnumC5732m41.Q)) ? false : true;
                                if (!z2 && !this.X.d0) {
                                    MayaForegroundService mayaForegroundService4 = this.X;
                                    if (mayaForegroundService4.O != null) {
                                        this.R = str5;
                                        this.S = str8;
                                        this.T = null;
                                        this.W = 8;
                                        h3 = MayaForegroundService.h(2500L, this, mayaForegroundService4);
                                        if (h3 == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        z2 = ((Boolean) h3).booleanValue();
                                    }
                                }
                                str10 = str8;
                                if (this.X.C3) {
                                    return c0589Fq2;
                                }
                                if (!z2) {
                                    if (!this.X.C3) {
                                        return c0589Fq2;
                                    }
                                    this.X.p0 = true;
                                    this.X.r0 = true;
                                    MayaForegroundService mayaForegroundService5 = this.X;
                                    u41 = (mayaForegroundService5.O == null || mayaForegroundService5.d0) ? null : this.X.O;
                                    if (u41 != null) {
                                        u41.X(true);
                                        u41.e0.n0();
                                    }
                                    MayaForegroundService mayaForegroundService6 = this.X;
                                    NotificationManager notificationManager = (NotificationManager) mayaForegroundService6.getSystemService("notification");
                                    notificationManager.createNotificationChannel(new NotificationChannel("maya_calls", AbstractC8320wQ2.h(mayaForegroundService6, R.string.system_channel_calls, new Object[0]), 4));
                                    if (str10 != null) {
                                        str5 = str10;
                                    } else if (str5 == null) {
                                        str5 = AbstractC8320wQ2.h(mayaForegroundService6, R.string.system_call_unknown_number, new Object[0]);
                                    }
                                    PendingIntent service = PendingIntent.getService(mayaForegroundService6, 21, new Intent(mayaForegroundService6, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ANSWER_CALL"), 67108864);
                                    PendingIntent service2 = PendingIntent.getService(mayaForegroundService6, 22, new Intent(mayaForegroundService6, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REJECT_CALL"), 67108864);
                                    C6888qh1 c6888qh1 = new C6888qh1(mayaForegroundService6, "maya_calls");
                                    c6888qh1.v.icon = android.R.drawable.sym_call_incoming;
                                    c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService6, R.string.system_call_incoming_title, new Object[0]));
                                    c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService6, R.string.system_call_incoming_text, str5));
                                    c6888qh1.o = "call";
                                    c6888qh1.j = 1;
                                    c6888qh1.d(2);
                                    c6888qh1.a(android.R.drawable.sym_action_call, AbstractC8320wQ2.h(mayaForegroundService6, R.string.system_call_action_pick_up, new Object[0]), service);
                                    c6888qh1.a(android.R.drawable.ic_menu_close_clear_cancel, AbstractC8320wQ2.h(mayaForegroundService6, R.string.system_call_action_reject, new Object[0]), service2);
                                    notificationManager.notify(23, c6888qh1.b());
                                    c = Y82.c(str10);
                                    z3 = this.X.d0;
                                    if (z3) {
                                        F82 f82 = this.X.h0;
                                        if (f82 != null) {
                                            f82.g(null);
                                        }
                                        F82 f822 = this.X.k0;
                                        if (f822 != null) {
                                            f822.g(null);
                                        }
                                        C0105Az2 c0105Az2 = this.X.f0;
                                        if (c0105Az2 != null) {
                                            c0105Az2.d();
                                        }
                                        this.X.f0 = null;
                                        this.R = str10;
                                        this.S = u41;
                                        this.T = c;
                                        this.V = z3;
                                        this.W = 9;
                                        if (AbstractC4040fJ2.d(200L, this) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        z4 = z3;
                                        z3 = z4;
                                    }
                                    MayaForegroundService mayaForegroundService7 = this.X;
                                    mayaForegroundService7.s0 = new C2824aT(u41, z3, mayaForegroundService7);
                                    C0082Au Z12 = this.X.Z1();
                                    Z12.t = str10 != null ? str10 : "";
                                    Z12.s.clear();
                                    Z12.u = EnumC0710Gv.P;
                                    C0082Au Z13 = this.X.Z1();
                                    s82 = Z13.r;
                                    if (s82 != null) {
                                        s82.a();
                                    }
                                    S82 s822 = new S82(Z13.a);
                                    Z13.r = s822;
                                    KX2.d(Z13.d, null, 0, new C9187zu(s822, null), 3);
                                    this.X.Z1().c(c, new LW0(this.X, 7));
                                    return c0589Fq2;
                                }
                                if (str10 != null) {
                                    MayaForegroundService mayaForegroundService8 = this.X;
                                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("name", str10)};
                                    mayaForegroundService8.getClass();
                                    r2 = MayaForegroundService.r2("serviceCallNamed", c1727Qp1Arr);
                                    break;
                                } else {
                                    this.X.getClass();
                                    r2 = MayaForegroundService.r2("serviceCallUnknown", new C1727Qp1[0]);
                                    break;
                                }
                            } else {
                                i3 = i2;
                                str8 = str6;
                            }
                            str5 = str3;
                            str9 = this.Y;
                            if (str9 != null) {
                            }
                            if (str5 != null) {
                            }
                            InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
                            C1310Mp0.z(this.X.getApplicationContext());
                            if (!this.X.C3) {
                            }
                        } else {
                            v413 = v412;
                            str5 = str3;
                            String str112 = str4;
                            i3 = i2;
                            str8 = str112;
                            str9 = this.Y;
                            if (str9 != null) {
                            }
                            if (str5 != null) {
                            }
                            InterfaceC0543Ff0 interfaceC0543Ff022 = MayaNotificationListener.N;
                            C1310Mp0.z(this.X.getApplicationContext());
                            if (!this.X.C3) {
                            }
                        }
                    }
                }
                v412 = v41;
                i2 = 0;
                MayaForegroundService mayaForegroundService9 = this.X;
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C0082Au Z14 = mayaForegroundService9.Z1();
                if (i2 != 0) {
                }
                v412.getClass();
                Z14.p = z;
                Z14.q = BU2.l(90, 0, 100);
                if (v412.k) {
                }
                str2 = this.Y;
                if (str2 != null) {
                }
                this.R = v412;
                this.U = i2;
                this.W = 3;
                if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                }
                LV lv3 = AbstractC7349sY.b;
                EY0 ey02 = new EY0(null, this.X, this.Y);
                this.R = v412;
                this.U = i2;
                this.W = 4;
                h = KX2.h(lv3, ey02, this);
                if (h == enumC7579tT) {
                }
                C1727Qp1 c1727Qp12 = (C1727Qp1) h;
                str3 = (String) c1727Qp12.N;
                str4 = (String) c1727Qp12.O;
                if (str4 != null) {
                }
                break;
            case 1:
                LX2.c(obj);
                i = obj;
                v41 = (V41) i;
                if (C6719q10.c.D(this.X.getApplicationContext()).a()) {
                }
                v412 = v41;
                i2 = 0;
                MayaForegroundService mayaForegroundService92 = this.X;
                C3160bo0 c3160bo022 = MayaForegroundService.p5;
                C0082Au Z142 = mayaForegroundService92.Z1();
                if (i2 != 0) {
                }
                v412.getClass();
                Z142.p = z;
                Z142.q = BU2.l(90, 0, 100);
                if (v412.k) {
                }
                str2 = this.Y;
                if (str2 != null) {
                }
                this.R = v412;
                this.U = i2;
                this.W = 3;
                if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                }
                LV lv32 = AbstractC7349sY.b;
                EY0 ey022 = new EY0(null, this.X, this.Y);
                this.R = v412;
                this.U = i2;
                this.W = 4;
                h = KX2.h(lv32, ey022, this);
                if (h == enumC7579tT) {
                }
                C1727Qp1 c1727Qp122 = (C1727Qp1) h;
                str3 = (String) c1727Qp122.N;
                str4 = (String) c1727Qp122.O;
                if (str4 != null) {
                }
                break;
            case 2:
                v41 = (V41) this.R;
                LX2.c(obj);
                t = obj;
                if (((Boolean) t).booleanValue()) {
                }
                v412 = v41;
                i2 = 0;
                MayaForegroundService mayaForegroundService922 = this.X;
                C3160bo0 c3160bo0222 = MayaForegroundService.p5;
                C0082Au Z1422 = mayaForegroundService922.Z1();
                if (i2 != 0) {
                }
                v412.getClass();
                Z1422.p = z;
                Z1422.q = BU2.l(90, 0, 100);
                if (v412.k) {
                }
                str2 = this.Y;
                if (str2 != null) {
                }
                this.R = v412;
                this.U = i2;
                this.W = 3;
                if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                }
                LV lv322 = AbstractC7349sY.b;
                EY0 ey0222 = new EY0(null, this.X, this.Y);
                this.R = v412;
                this.U = i2;
                this.W = 4;
                h = KX2.h(lv322, ey0222, this);
                if (h == enumC7579tT) {
                }
                C1727Qp1 c1727Qp1222 = (C1727Qp1) h;
                str3 = (String) c1727Qp1222.N;
                str4 = (String) c1727Qp1222.O;
                if (str4 != null) {
                }
                break;
            case 3:
                i2 = this.U;
                v412 = (V41) this.R;
                LX2.c(obj);
                LV lv3222 = AbstractC7349sY.b;
                EY0 ey02222 = new EY0(null, this.X, this.Y);
                this.R = v412;
                this.U = i2;
                this.W = 4;
                h = KX2.h(lv3222, ey02222, this);
                if (h == enumC7579tT) {
                }
                C1727Qp1 c1727Qp12222 = (C1727Qp1) h;
                str3 = (String) c1727Qp12222.N;
                str4 = (String) c1727Qp12222.O;
                if (str4 != null) {
                }
                break;
            case 4:
                i2 = this.U;
                v412 = (V41) this.R;
                LX2.c(obj);
                h = obj;
                C1727Qp1 c1727Qp122222 = (C1727Qp1) h;
                str3 = (String) c1727Qp122222.N;
                str4 = (String) c1727Qp122222.O;
                if (str4 != null) {
                }
                break;
            case 5:
                i2 = this.U;
                str6 = (String) this.T;
                str3 = (String) this.S;
                v413 = (V41) this.R;
                LX2.c(obj);
                f = obj;
                str7 = (String) f;
                if (str7 == null) {
                }
                str5 = str3;
                str9 = this.Y;
                if (str9 != null) {
                }
                if (str5 != null) {
                }
                InterfaceC0543Ff0 interfaceC0543Ff0222 = MayaNotificationListener.N;
                C1310Mp0.z(this.X.getApplicationContext());
                if (!this.X.C3) {
                }
                break;
            case 6:
                i2 = this.U;
                str5 = (String) this.S;
                v414 = (V41) this.R;
                LX2.c(obj);
                h2 = obj;
                str4 = (String) h2;
                v413 = v414;
                String str1122 = str4;
                i3 = i2;
                str8 = str1122;
                str9 = this.Y;
                if (str9 != null) {
                }
                if (str5 != null) {
                }
                InterfaceC0543Ff0 interfaceC0543Ff02222 = MayaNotificationListener.N;
                C1310Mp0.z(this.X.getApplicationContext());
                if (!this.X.C3) {
                }
                break;
            case 7:
                LX2.c(obj);
            case 8:
                str8 = (String) this.S;
                str5 = (String) this.R;
                LX2.c(obj);
                h3 = obj;
                z2 = ((Boolean) h3).booleanValue();
                str10 = str8;
                if (this.X.C3) {
                }
                break;
            case 9:
                z4 = this.V;
                c = (W82) this.T;
                u41 = (U41) this.S;
                str10 = (String) this.R;
                LX2.c(obj);
                z3 = z4;
                MayaForegroundService mayaForegroundService72 = this.X;
                mayaForegroundService72.s0 = new C2824aT(u41, z3, mayaForegroundService72);
                C0082Au Z122 = this.X.Z1();
                Z122.t = str10 != null ? str10 : "";
                Z122.s.clear();
                Z122.u = EnumC0710Gv.P;
                C0082Au Z132 = this.X.Z1();
                s82 = Z132.r;
                if (s82 != null) {
                }
                S82 s8222 = new S82(Z132.a);
                Z132.r = s8222;
                KX2.d(Z132.d, null, 0, new C9187zu(s8222, null), 3);
                this.X.Z1().c(c, new LW0(this.X, 7));
                return c0589Fq2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
