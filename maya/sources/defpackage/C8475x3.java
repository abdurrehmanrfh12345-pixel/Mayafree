package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: x3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8475x3 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8475x3(Context context, InterfaceC0439Ef0 interfaceC0439Ef0, C2663Zp1 c2663Zp1, C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, C6315oP0 c6315oP02) {
        super(3);
        this.O = 7;
        this.Q = context;
        this.P = interfaceC0439Ef0;
        this.R = c2663Zp1;
        this.S = c6315oP0;
        this.T = interfaceC1367Nd1;
        this.U = c6315oP02;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        String m;
        EnumC4208fz2 enumC4208fz2;
        int i2;
        String g;
        int i3;
        String g2;
        Object rk1;
        String h;
        int i4 = 3;
        int i5 = 0;
        int i6 = 2;
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2663Zp1 c2663Zp1 = (C2663Zp1) this.R;
            c2663Zp1.h();
            String g3 = p13.g(R.string.settings_core_perm_intro, to);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(C9113zb1.b, 16));
            int h2 = c2663Zp1.h();
            to.b0(1754487748);
            boolean e = to.e(h2);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            Context context = (Context) this.Q;
            if (e || Q == c0767Hj0) {
                C8139vi c8139vi = C8139vi.a;
                int i7 = Build.VERSION.SDK_INT;
                C8389wi e2 = C8139vi.e(context);
                if (i7 >= 34 && (i = e2.a) != 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    boolean b = C8139vi.b(context);
                    if (i7 >= 34 && !b && i > 0) {
                        long j = e2.b;
                        if (j > 0 && currentTimeMillis - j < 604800000) {
                            z = true;
                            Q = Boolean.valueOf(z);
                            to.l0(Q);
                        }
                    }
                }
                z = false;
                Q = Boolean.valueOf(z);
                to.l0(Q);
            }
            boolean booleanValue = ((Boolean) Q).booleanValue();
            to.r(false);
            int h3 = c2663Zp1.h();
            to.b0(1754494760);
            boolean e3 = to.e(h3);
            Object Q2 = to.Q();
            if (e3 || Q2 == c0767Hj0) {
                C8139vi c8139vi2 = C8139vi.a;
                Q2 = Boolean.valueOf(C8139vi.e(context).i > 0);
                to.l0(Q2);
            }
            boolean booleanValue2 = ((Boolean) Q2).booleanValue();
            to.r(false);
            String g4 = p13.g(R.string.settings_core_perm_assistant_title, to);
            String g5 = p13.g(R.string.settings_core_perm_assistant_desc, to);
            boolean z2 = MayaVoiceInteractionService.N;
            boolean d = p13.d(context);
            C7909un c7909un = new C7909un(booleanValue, context, i4);
            if (booleanValue) {
                m = booleanValue2 ? AT0.m(to, 1754520173, R.string.shell_assistant_nudge_declined, to, false) : AT0.m(to, 1754522729, R.string.shell_assistant_nudge_body, to, false);
            } else {
                to.b0(-1444492729);
                to.r(false);
                m = null;
            }
            AbstractC7074rR2.h(g4, g5, d, "MAYA", c7909un, null, m, p13.g(R.string.shell_assistant_nudge_skip, to), (!booleanValue || booleanValue2) ? null : new C2259Vs1(context, c2663Zp1, i6), to, 3072, 32);
            int h4 = c2663Zp1.h();
            to.b0(1754549091);
            boolean e4 = to.e(h4);
            Object Q3 = to.Q();
            if (e4 || Q3 == c0767Hj0) {
                C3706dz2 c3706dz2 = C3706dz2.a;
                Context applicationContext = context.getApplicationContext();
                Set set = C5711lz2.a;
                C5461kz2 c = C3706dz2.c(applicationContext);
                long currentTimeMillis2 = System.currentTimeMillis();
                if (RQ2.b(applicationContext, "android.permission.RECORD_AUDIO") == 0 && C5711lz2.e(c.l, currentTimeMillis2, 86400000L)) {
                    enumC4208fz2 = EnumC4208fz2.MIC_PERMISSION;
                } else if (C5711lz2.e(c.n, currentTimeMillis2, 86400000L)) {
                    enumC4208fz2 = EnumC4208fz2.MIC_SILENCED;
                } else if (C5711lz2.e(c.m, currentTimeMillis2, 86400000L)) {
                    enumC4208fz2 = EnumC4208fz2.MIC_BUSY;
                } else {
                    Q3 = null;
                    to.l0(Q3);
                }
                Q3 = enumC4208fz2;
                to.l0(Q3);
            }
            EnumC4208fz2 enumC4208fz22 = (EnumC4208fz2) Q3;
            to.r(false);
            String g6 = p13.g(R.string.settings_core_perm_mic_title, to);
            String g7 = p13.g(R.string.settings_core_perm_mic_desc, to);
            boolean z3 = RQ2.b(context, "android.permission.RECORD_AUDIO") == 0;
            C6315oP0 c6315oP0 = (C6315oP0) this.S;
            C4885ih c4885ih = new C4885ih(c6315oP0, 23);
            to.b0(1754563521);
            if (enumC4208fz22 == null) {
                g = null;
            } else {
                switch (enumC4208fz22) {
                    case MIC_PERMISSION:
                        i2 = R.string.shell_wake_health_mic_permission;
                        break;
                    case MIC_SILENCED:
                        i2 = R.string.shell_wake_health_mic_silenced;
                        break;
                    case MIC_BUSY:
                        i2 = R.string.shell_wake_health_mic_busy;
                        break;
                    case LEASE:
                        i2 = R.string.shell_wake_health_lease;
                        break;
                    case BATTERY:
                        i2 = R.string.shell_wake_health_battery;
                        break;
                    case AUTOSTART:
                    case SWIPE_KILL:
                        i2 = R.string.shell_wake_health_autostart;
                        break;
                    default:
                        throw new RuntimeException();
                }
                g = p13.g(i2, to);
            }
            to.r(false);
            to.b0(1754567331);
            if (enumC4208fz22 == null) {
                g2 = null;
            } else {
                switch (enumC4208fz22) {
                    case MIC_PERMISSION:
                        i3 = R.string.shell_wake_health_button_mic;
                        break;
                    case MIC_SILENCED:
                    case MIC_BUSY:
                        i3 = R.string.shell_wake_health_button_listen;
                        break;
                    case LEASE:
                        i3 = R.string.shell_wake_health_button_rearm;
                        break;
                    case BATTERY:
                        i3 = R.string.shell_wake_health_button_battery;
                        break;
                    case AUTOSTART:
                    case SWIPE_KILL:
                        i3 = R.string.shell_wake_health_button_autostart;
                        break;
                    default:
                        throw new RuntimeException();
                }
                g2 = p13.g(i3, to);
            }
            to.r(false);
            to.b0(1754567026);
            if (g2 == null) {
                g2 = p13.g(R.string.settings_core_perm_fix, to);
            }
            String str = g2;
            to.r(false);
            AbstractC7074rR2.h(g6, g7, z3, null, c4885ih, null, g, str, enumC4208fz22 != null ? new GR0(context, enumC4208fz22, c2663Zp1, 15) : null, to, 0, 40);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.T;
            C2887ai2 c2887ai2 = (C2887ai2) interfaceC1367Nd1.getValue();
            if (c2887ai2 == null || !c2887ai2.a) {
                c2887ai2 = null;
            }
            to.b0(1754598831);
            if (c2887ai2 != null) {
                to.b0(635209346);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj0) {
                    Q4 = new C4635hh(21, c2663Zp1);
                    to.l0(Q4);
                }
                to.r(false);
                AbstractC7074rR2.l(c2887ai2, (InterfaceC0439Ef0) Q4, to, 48);
            }
            to.r(false);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_camera_title, to), p13.g(R.string.settings_core_perm_camera_desc, to), RQ2.b(context, "android.permission.CAMERA") == 0, null, new C4885ih(c6315oP0, 24), null, null, null, null, to, 0, 488);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_calls_title, to), p13.g(R.string.settings_core_perm_calls_desc, to), RQ2.b(context, "android.permission.CALL_PHONE") == 0, null, new C4885ih(c6315oP0, 15), null, null, null, null, to, 0, 488);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_location_title, to), p13.g(R.string.settings_core_perm_location_desc, to), RQ2.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || RQ2.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0, null, new C4885ih(c6315oP0, 16), null, null, null, null, to, 0, 488);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_contacts_title, to), p13.g(R.string.settings_core_perm_contacts_desc, to), RQ2.b(context, "android.permission.READ_CONTACTS") == 0, null, new C4885ih(c6315oP0, 17), null, null, null, null, to, 0, 488);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_sms_title, to), p13.g(R.string.settings_core_perm_sms_desc, to), RQ2.b(context, "android.permission.SEND_SMS") == 0, null, new C4885ih(c6315oP0, 18), null, null, null, null, to, 0, 488);
            String g8 = p13.g(R.string.settings_core_perm_gallery_title, to);
            String g9 = p13.g(R.string.settings_core_perm_gallery_desc, to);
            int i8 = Build.VERSION.SDK_INT;
            AbstractC7074rR2.h(g8, g9, i8 < 33 ? RQ2.b(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 : RQ2.b(context, "android.permission.READ_MEDIA_IMAGES") == 0, null, new C4885ih(c6315oP0, 19), null, null, null, null, to, 0, 488);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_answer_title, to), p13.g(R.string.settings_core_perm_answer_desc, to), RQ2.b(context, "android.permission.READ_PHONE_STATE") == 0 && RQ2.b(context, "android.permission.ANSWER_PHONE_CALLS") == 0 && RQ2.b(context, "android.permission.READ_CALL_LOG") == 0, null, new C4885ih(c6315oP0, 20), null, null, null, null, to, 0, 488);
            to.b0(1754720179);
            if (i8 >= 31) {
                AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_bluetooth_title, to), p13.g(R.string.settings_core_perm_bluetooth_desc, to), RQ2.b(context, "android.permission.BLUETOOTH_CONNECT") == 0, null, new C4885ih(c6315oP0, 21), null, null, null, null, to, 0, 488);
            }
            to.r(false);
            to.b0(1754735733);
            if (i8 >= 33) {
                AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_app_notif_title, to), p13.g(R.string.settings_core_perm_app_notif_desc, to), RQ2.b(context, "android.permission.POST_NOTIFICATIONS") == 0, null, new C4885ih(c6315oP0, 22), null, null, null, null, to, 0, 488);
            }
            to.r(false);
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            boolean A = C1310Mp0.A(context);
            to.b0(1754766744);
            Object Q5 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q5 == c0767Hj0) {
                Q5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q5;
            to.r(false);
            AbstractC6793qJ2.e(to, new C2155Us1(null, interfaceC1367Nd12, context), Integer.valueOf(c2663Zp1.h()));
            String g10 = p13.g(R.string.settings_core_perm_notif_access_title, to);
            String g11 = p13.g(R.string.settings_core_perm_notif_access_desc, to);
            C6819qQ0 c6819qQ0 = new C6819qQ0(context, 20);
            to.b0(1754797655);
            String h5 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? p13.h(R.string.settings_core_perm_notif_broken, new Object[]{p13.g(R.string.settings_core_perm_repair, to)}, to) : null;
            to.r(false);
            AbstractC7074rR2.h(g10, g11, A, null, c6819qQ0, null, h5, p13.g(R.string.settings_core_perm_repair, to), new C2259Vs1(context, c2663Zp1, i5), to, 0, 40);
            C3707e c3707e = C3707e.a;
            EnumC6462p l = C3707e.l(context);
            int ordinal = l.ordinal();
            String str2 = ordinal != 1 ? ordinal != 2 ? "For WhatsApp/YouTube control and screen reading (enable 'Maya' in the list)." : "Switched on, but Android isn't running it — Maya can't tap or read the screen until it's restarted." : "Reconnecting…";
            EnumC6462p enumC6462p = EnumC6462p.N;
            EnumC6462p enumC6462p2 = EnumC6462p.O;
            AbstractC7074rR2.h("Accessibility service", str2, l == enumC6462p || l == enumC6462p2, l == enumC6462p2 ? "Connecting" : "Granted", new C2259Vs1(context, c2663Zp1, 1), null, l == EnumC6462p.P ? "Open Accessibility > Maya and turn it OFF, then ON again — that's the only thing that revives it. The Accessibility page says why it stopped." : null, "Open page", (InterfaceC0439Ef0) this.P, to, 12582918, 32);
            to.b0(1754879288);
            Object Q6 = to.Q();
            if (Q6 == c0767Hj0) {
                Q6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q6;
            to.r(false);
            String g12 = p13.g(R.string.settings_core_perm_battery_title, to);
            String g13 = p13.g(R.string.settings_core_perm_battery_desc, to);
            boolean isIgnoringBatteryOptimizations = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
            String g14 = p13.g(R.string.settings_core_perm_battery_exempt, to);
            C3417cq c3417cq = new C3417cq(13, interfaceC1367Nd13, context);
            to.b0(1754908437);
            String g15 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue() ? p13.g(R.string.settings_core_perm_battery_missing, to) : null;
            to.r(false);
            AbstractC7074rR2.h(g12, g13, isIgnoringBatteryOptimizations, g14, c3417cq, null, g15, null, null, to, 100663296, 160);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_overlay_title, to), p13.g(R.string.settings_core_perm_overlay_desc, to), Settings.canDrawOverlays(context), null, new C6819qQ0(context, 21), null, null, null, null, to, 0, 488);
            int h6 = c2663Zp1.h();
            to.b0(1754936858);
            boolean e5 = to.e(h6);
            Object Q7 = to.Q();
            EnumC0366Dn enumC0366Dn = EnumC0366Dn.Q;
            if (e5 || Q7 == c0767Hj0) {
                try {
                    rk1 = AbstractC0470En.c(context);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = enumC0366Dn;
                }
                Q7 = (EnumC0366Dn) rk1;
                to.l0(Q7);
            }
            EnumC0366Dn enumC0366Dn2 = (EnumC0366Dn) Q7;
            to.r(false);
            to.b0(1754942540);
            if (enumC0366Dn2 != EnumC0366Dn.N) {
                to.b0(1754944152);
                Object Q8 = to.Q();
                if (Q8 == c0767Hj0) {
                    Q8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                    to.l0(Q8);
                }
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q8;
                to.r(false);
                String g16 = p13.g(R.string.settings_core_perm_bg_title, to);
                int ordinal2 = enumC0366Dn2.ordinal();
                if (ordinal2 == 2) {
                    to.b0(1754952670);
                    h = p13.h(R.string.settings_core_perm_bg_denied, new Object[]{p13.g(R.string.settings_core_perm_grant, to)}, to);
                    to.r(false);
                } else if (ordinal2 != 3) {
                    h = AT0.m(to, 1754962732, R.string.settings_core_perm_bg_allowed, to, false);
                } else {
                    to.b0(1754958495);
                    h = p13.h(R.string.settings_core_perm_bg_unknown, new Object[]{p13.g(R.string.settings_core_perm_check, to)}, to);
                    to.r(false);
                }
                boolean z4 = enumC0366Dn2 == EnumC0366Dn.O;
                String m2 = enumC0366Dn2 == enumC0366Dn ? AT0.m(to, 1754969735, R.string.settings_core_perm_check, to, false) : AT0.m(to, 1754971495, R.string.settings_core_perm_grant, to, false);
                to.b0(1754977075);
                String g17 = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue() ? p13.g(R.string.settings_core_perm_bg_missing, to) : null;
                to.r(false);
                AbstractC7074rR2.h(g16, h, z4, null, new C3417cq(14, interfaceC1367Nd14, context), m2, g17, null, null, to, 100663296, 136);
            }
            to.r(false);
            AbstractC7074rR2.h(p13.g(R.string.settings_core_perm_capture_title, to), p13.g(R.string.settings_core_perm_capture_desc, to), false, p13.g(R.string.settings_core_perm_capture_test_grant, to), new C2363Ws1(c7797uL, context, (C6315oP0) this.U), null, null, null, null, to, 384, 480);
            C2887ai2 c2887ai22 = (C2887ai2) interfaceC1367Nd1.getValue();
            C2887ai2 c2887ai23 = (c2887ai22 == null || !(c2887ai22.a ^ true)) ? null : c2887ai22;
            if (c2887ai23 != null) {
                to.b0(635622370);
                Object Q9 = to.Q();
                if (Q9 == c0767Hj0) {
                    Q9 = new C4635hh(20, c2663Zp1);
                    to.l0(Q9);
                }
                to.r(false);
                AbstractC7074rR2.l(c2887ai23, (InterfaceC0439Ef0) Q9, to, 48);
            }
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        TO to;
        InterfaceC9053zM1 interfaceC9053zM1;
        boolean z;
        boolean z2;
        PE pe;
        C1854Rv0 c1854Rv0;
        int i = 17;
        InterfaceC9053zM1 interfaceC9053zM12 = (InterfaceC9053zM1) obj;
        TO to2 = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to2.g(interfaceC9053zM12) ? 4 : 2;
        }
        int i2 = intValue;
        if ((i2 & 91) == 18 && to2.F()) {
            to2.V();
        } else {
            J92 j92 = (J92) this.R;
            boolean z3 = ((C8019vE) j92.getValue()).a || ((C8019vE) j92.getValue()).b;
            to2.b0(-1862938877);
            PE pe2 = (PE) this.P;
            boolean a = pe2.a();
            C0767Hj0 c0767Hj0 = OO.a;
            if (a) {
                C3299cM1 c3299cM1 = (C3299cM1) this.Q;
                boolean z4 = !(c3299cM1 != null && c3299cM1.c());
                to2.b0(-1862932614);
                boolean z5 = pe2.l;
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                if (z4) {
                    z2 = z5;
                    pe = pe2;
                    z = false;
                    to = to2;
                    interfaceC9053zM1 = interfaceC9053zM12;
                    AbstractC5833mT2.b(interfaceC9053zM12, AbstractC9086zU2.e(), p13.g(R.string.toolsui_proom_act_maya, to2), new EA((AS) interfaceC7329sT, 16), (!z5 || pe2.v || z3) ? false : true, AbstractC2018Tk0.v, to, (i2 & 14) | 196608, 0);
                } else {
                    z2 = z5;
                    pe = pe2;
                    to = to2;
                    interfaceC9053zM1 = interfaceC9053zM12;
                    z = false;
                }
                to.r(z);
                to.b0(-1862924161);
                if (z4) {
                    AbstractC5833mT2.b(interfaceC9053zM1, AbstractC7606tZ2.b(), p13.g(R.string.toolsui_proom_act_suggest, to), new EA((AS) interfaceC7329sT, i), (!z2 || z3) ? z : true, null, to, i2 & 14, 16);
                }
                to.r(z);
                C1854Rv0 c1854Rv02 = JT2.a;
                if (c1854Rv02 != null) {
                    c1854Rv0 = c1854Rv02;
                } else {
                    C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Handshake", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = AbstractC8936yt2.a;
                    L62 l62 = new L62(ZK.b);
                    C0622Fz a2 = AbstractC6454oy.a(16.48f, 10.41f);
                    a2.g(-0.39f, 0.39f, -1.04f, 0.39f, -1.43f, 0.0f);
                    a2.k(-4.47f, -4.46f);
                    a2.k(-7.05f, 7.04f);
                    a2.k(-0.66f, -0.63f);
                    a2.g(-1.17f, -1.17f, -1.17f, -3.07f, 0.0f, -4.24f);
                    a2.k(4.24f, -4.24f);
                    a2.g(1.17f, -1.17f, 3.07f, -1.17f, 4.24f, 0.0f);
                    a2.j(16.48f, 9.0f);
                    a2.f(16.87f, 9.39f, 16.87f, 10.02f, 16.48f, 10.41f);
                    a2.e();
                    a2.l(17.18f, 8.29f);
                    a2.g(0.78f, 0.78f, 0.78f, 2.05f, 0.0f, 2.83f);
                    a2.g(-1.27f, 1.27f, -2.61f, 0.22f, -2.83f, 0.0f);
                    a2.k(-3.76f, -3.76f);
                    a2.k(-5.57f, 5.57f);
                    a2.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    a2.g(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
                    a2.k(4.62f, -4.62f);
                    a2.k(0.71f, 0.71f);
                    a2.k(-4.62f, 4.62f);
                    a2.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    a2.g(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
                    a2.k(4.62f, -4.62f);
                    a2.k(0.71f, 0.71f);
                    a2.k(-4.62f, 4.62f);
                    a2.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    a2.g(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    a2.k(4.62f, -4.62f);
                    a2.k(0.71f, 0.71f);
                    a2.k(-4.62f, 4.62f);
                    a2.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    a2.g(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    a2.k(8.32f, -8.34f);
                    a2.g(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
                    a2.k(-4.24f, -4.24f);
                    a2.g(-1.15f, -1.15f, -3.01f, -1.17f, -4.18f, -0.06f);
                    a2.j(17.18f, 8.29f);
                    a2.e();
                    C1750Qv0.a(c1750Qv0, a2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    C1854Rv0 b = c1750Qv0.b();
                    JT2.a = b;
                    c1854Rv0 = b;
                }
                int i4 = i2 & 14;
                AbstractC5833mT2.b(interfaceC9053zM1, c1854Rv0, p13.g(R.string.toolsui_proom_act_draw, to), new EA((AS) interfaceC7329sT, 18), pe.r == 1 ? true : z, null, to, i4, 16);
                C1854Rv0 u = M03.u();
                String g = p13.g(R.string.toolsui_proom_act_resign, to);
                to.b0(-1862907947);
                Object Q = to.Q();
                if (Q == c0767Hj0) {
                    Q = new A71((InterfaceC1367Nd1) this.T, i);
                    to.l0(Q);
                }
                to.r(z);
                AbstractC5833mT2.b(interfaceC9053zM1, u, g, (InterfaceC0439Ef0) Q, false, AbstractC2018Tk0.w, to, i4 | 199680, 8);
            } else {
                to = to2;
                interfaceC9053zM1 = interfaceC9053zM12;
                z = false;
            }
            to.r(z);
            C1854Rv0 p = M03.p();
            String g2 = p13.g(R.string.toolsui_proom_act_chat, to);
            to.b0(-1862903152);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new A71((InterfaceC1367Nd1) this.U, 18);
                to.l0(Q2);
            }
            to.r(z);
            AbstractC5833mT2.b(interfaceC9053zM1, p, g2, (InterfaceC0439Ef0) Q2, false, null, to, (i2 & 14) | 3072, 24);
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5106jZ2.b(p13.g(R.string.settings_core_personal_yt_channel, to), null, to, 0, 2);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
            String str = (String) interfaceC1367Nd1.getValue();
            C2895ak2 o = AbstractC5106jZ2.o(to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            AS as = (AS) ((InterfaceC7329sT) this.Q);
            IW1 iw1 = (IW1) this.R;
            AbstractC6028nG.i(str, new F3(19, as, interfaceC1367Nd1, iw1), d, false, false, null, null, TN.g, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to, 12583296, 12582912, 0, 1965944);
            AbstractC5106jZ2.b(AT0.g(c9113zb1, 12, to, R.string.settings_core_personal_yt_key, to), null, to, 0, 2);
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.S;
            String str2 = (String) interfaceC1367Nd12.getValue();
            to.b0(-757565208);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.T;
            if (Q == c0767Hj0) {
                Q = new C5726m3(interfaceC1367Nd12, interfaceC1367Nd13, 19);
                to.l0(Q);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q;
            to.r(false);
            String g = p13.g(R.string.settings_core_personal_yt_key_hint, to);
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.U;
            boolean booleanValue = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
            to.b0(-757553574);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C6348oX1(interfaceC1367Nd14, 2);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6357oZ2.g(str2, interfaceC0543Ff0, g, booleanValue, (InterfaceC0439Ef0) Q2, to, 24624);
            AbstractC6357oZ2.f(((Boolean) AbstractC4244g8.r(c9113zb1, 10, to, interfaceC1367Nd13)).booleanValue(), false, null, new C5848mX1(2, interfaceC1367Nd12, interfaceC1367Nd13, iw1), to, 0, 6);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        int i = 11;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0767Hj0 c0767Hj0 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.U;
        Object obj5 = this.Q;
        Object obj6 = this.R;
        Object obj7 = this.T;
        Object obj8 = this.P;
        Object obj9 = this.S;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.j(RY2.a(), p13.g(R.string.settings_core_advanced_guardian_title, to), (InterfaceC0439Ef0) obj8, null, p13.g(R.string.settings_core_advanced_guardian_sub, to), null, 0L, false, "page.guardian", to, 100663296, 232);
                    AbstractC5106jZ2.j(M03.K(), p13.g(R.string.settings_core_advanced_faces_title, to), (InterfaceC0439Ef0) obj5, null, p13.g(R.string.settings_core_advanced_faces_sub, to), null, 0L, false, "page.faces", to, 100663296, 232);
                    AbstractC5106jZ2.j(M03.D(), p13.g(R.string.settings_core_advanced_sos_title, to), (InterfaceC0439Ef0) obj6, null, p13.g(R.string.settings_core_advanced_sos_sub, to), null, 0L, false, "page.sos", to, 100663296, 232);
                    AbstractC5106jZ2.j(M03.z0(), p13.g(R.string.settings_core_advanced_touch_guard_title, to), (InterfaceC0439Ef0) obj9, null, p13.g(R.string.settings_core_advanced_touch_guard_sub, to), null, 0L, false, "page.touch_guard", to, 100663296, 232);
                    AbstractC5106jZ2.j(TZ2.b(), p13.g(R.string.settings_core_advanced_screen_lock_title, to), (InterfaceC0439Ef0) obj7, null, p13.g(R.string.settings_core_advanced_screen_lock_sub, to), null, 0L, false, "page.screen_lock", to, 100663296, 232);
                    AbstractC5106jZ2.j(RY2.a(), p13.g(R.string.settings_core_advanced_permissions_title, to), (InterfaceC0439Ef0) obj4, null, p13.g(R.string.settings_core_advanced_permissions_sub, to), null, 0L, false, "page.permissions", to, 113246208, 104);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj8;
                    AbstractC3940ev1.b(((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new C2089Uc((AS) ((InterfaceC7329sT) obj5), (InterfaceC1367Nd1) obj8, (Context) obj6, (Context) obj9, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj4, 2), false, to2, 0);
                    boolean z5 = !((Boolean) AbstractC4244g8.r(c9113zb1, 10, to2, interfaceC1367Nd1)).booleanValue();
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    to2.b0(-187599844);
                    Object Q = to2.Q();
                    if (Q == c0767Hj0) {
                        Q = new r((InterfaceC1367Nd1) obj7, 17);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q, d, z5, null, null, null, null, null, null, AbstractC8301wM.d, to2, 805306422, 504);
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj8;
                    boolean z6 = ((Integer) interfaceC1367Nd12.getValue()) == null;
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(new C4885ih((C6315oP0) obj5, 2), d.d(c9113zb1, 1.0f), z6, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to3, 14), null, null, null, null, AbstractC1416Np2.o(981023349, to3, new C1689Qg(interfaceC1367Nd12, 2)), to3, 805306416, 488);
                    if (((Integer) AbstractC4244g8.r(c9113zb1, 10, to3, interfaceC1367Nd12)) == null) {
                        f = 1.0f;
                        z = true;
                    } else {
                        f = 1.0f;
                        z = false;
                    }
                    AbstractC6028nG.g(new C1509On((AS) ((InterfaceC7329sT) obj6), (InterfaceC1367Nd1) obj8, (Context) obj9, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj4), d.d(c9113zb1, f), z, null, null, null, null, null, null, AM.a, to3, 805306416, 504);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj6;
                    String str2 = (String) interfaceC1367Nd13.getValue();
                    to4.b0(-685763307);
                    Object Q2 = to4.Q();
                    Object obj10 = Q2;
                    if (Q2 == c0767Hj0) {
                        C6975r3 c6975r3 = new C6975r3(interfaceC1367Nd13, 22);
                        to4.l0(c6975r3);
                        obj10 = c6975r3;
                    }
                    to4.r(false);
                    InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
                    C5802mM c5802mM = QM.a;
                    C5802mM c5802mM2 = QM.b;
                    C1589Ph.a.a();
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) obj10, d2, false, false, null, null, c5802mM, c5802mM2, null, null, null, null, false, null, null, null, true, 0, 0, AbstractC6304oM1.b(C1589Ph.b().O * 20), AbstractC5106jZ2.o(to4), to4, 113246640, 12582912, 0, 917112);
                    InterfaceC0216Cb1 b = FY2.b(AbstractC4244g8.d(c9113zb1, X51.c, to4, c9113zb1, 1.0f), FY2.d(0, to4, 0, 1));
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to4, 6);
                    int i2 = to4.P;
                    InterfaceC3431ct1 n = to4.n();
                    InterfaceC0216Cb1 h = CP0.h(to4, b);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to4.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, JO.f, b2);
                    YQ2.c(to4, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to4, i2, c6060nO);
                    }
                    YQ2.c(to4, JO.d, h);
                    String g = p13.g(R.string.shell_conn_all, to4);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj9;
                    boolean z7 = ((HP) interfaceC1367Nd14.getValue()) == null;
                    to4.b0(-421432711);
                    Object Q3 = to4.Q();
                    Object obj11 = Q3;
                    if (Q3 == c0767Hj0) {
                        XH xh = new XH(interfaceC1367Nd14, 6);
                        to4.l0(xh);
                        obj11 = xh;
                    }
                    to4.r(false);
                    G03.d(g, z7, (InterfaceC0439Ef0) obj11, to4, 384);
                    to4.b0(-421430573);
                    List list = GP.a;
                    HP[] values = HP.values();
                    ArrayList arrayList = new ArrayList();
                    for (HP hp : values) {
                        List list2 = GP.a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (((YP) it.next()).c == hp) {
                                    arrayList.add(hp);
                                }
                            }
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        HP hp2 = (HP) it2.next();
                        String str3 = hp2.N;
                        boolean z8 = ((HP) interfaceC1367Nd14.getValue()) == hp2;
                        to4.b0(756825274);
                        boolean g2 = to4.g(hp2);
                        Object Q4 = to4.Q();
                        if (g2 || Q4 == c0767Hj0) {
                            Q4 = new D1(22, hp2, interfaceC1367Nd14);
                            to4.l0(Q4);
                        }
                        to4.r(false);
                        G03.d(str3, z8, (InterfaceC0439Ef0) Q4, to4, 0);
                    }
                    to4.r(false);
                    to4.r(true);
                    to4.b0(-685730637);
                    List list3 = (List) obj8;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj4;
                    WP wp = (WP) obj7;
                    if (!list3.isEmpty()) {
                        z2 = false;
                        AbstractC5106jZ2.h(IB0.h(c9113zb1, X51.f, to4, R.string.shell_conn_group_connected, to4), null, AbstractC1416Np2.o(-13873062, to4, new C5568lQ((ArrayList) list3, wp, interfaceC1367Nd15, false ? 1 : 0)), to4, 384);
                    } else {
                        z2 = false;
                    }
                    to4.r(z2);
                    float f2 = X51.f;
                    AbstractC8216w03.a(to4, d.f(c9113zb1, f2));
                    List list4 = (List) obj5;
                    if (list4.isEmpty() && list3.isEmpty()) {
                        to4.b0(217766404);
                        R03.a(p13.h(R.string.shell_conn_no_match, new Object[]{(String) interfaceC1367Nd13.getValue()}, to4), null, null, to4, 0);
                        to4.r(false);
                    } else if (!list4.isEmpty()) {
                        to4.b0(217901347);
                        AbstractC5106jZ2.h(p13.g(list3.isEmpty() ? R.string.shell_conn_group_connectors : R.string.shell_conn_group_available, to4), null, AbstractC1416Np2.o(1172736314, to4, new C5568lQ((ArrayList) list4, wp, interfaceC1367Nd15, 1)), to4, 384);
                        to4.r(false);
                    } else {
                        to4.b0(218447195);
                        to4.r(false);
                    }
                    AbstractC5106jZ2.a(IB0.h(c9113zb1, f2, to4, R.string.shell_conn_privacy_note, to4), null, EnumC2685Zv.N, to4, 384, 2);
                    AbstractC8216w03.a(to4, d.f(c9113zb1, f2));
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                    return c0589Fq2;
                }
                String g3 = p13.g(R.string.settings_safety_docs_intro, to5);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to5, 0, 0, 65530);
                float f3 = 16;
                AbstractC8216w03.a(to5, d.f(c9113zb1, f3));
                to5.b0(-1167028486);
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj8;
                if (((List) interfaceC1367Nd16.getValue()).isEmpty()) {
                    String g4 = p13.g(R.string.settings_safety_docs_empty, to5);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to5, 0, 0, 65530);
                    to5.r(false);
                    return c0589Fq2;
                }
                for (Iterator it3 = ((List) AT0.c(to5, false, -1167015890, interfaceC1367Nd16)).iterator(); it3.hasNext(); it3 = it3) {
                    File file = (File) it3.next();
                    C1589Ph.a.a();
                    Context context = (Context) obj5;
                    C2848aZ c2848aZ = (C2848aZ) obj6;
                    AbstractC6028nG.f(a.e(androidx.compose.foundation.layout.a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, 12, 7), false, null, null, new C8353wZ(context, c2848aZ, file, 0), 7), AbstractC6304oM1.b(f3), HY2.a(C1589Ph.c().h, to5), null, null, AbstractC1416Np2.o(2083118374, to5, new C2975b4(file, c2848aZ, context, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7)), to5, 196608);
                }
                to5.r(false);
                File file2 = (File) ((InterfaceC1367Nd1) obj9).getValue();
                to5.b0(-1166869183);
                if (file2 != null) {
                    String absolutePath = file2.getAbsolutePath();
                    to5.b0(1454579058);
                    boolean g5 = to5.g(absolutePath);
                    Object Q5 = to5.Q();
                    if (g5 || Q5 == c0767Hj0) {
                        Q5 = AbstractC6217o03.g(AbstractC1564Pa2.o0(file2.getName(), "."), C7562tO2.d0);
                        to5.l0(Q5);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) Q5;
                    Object k = AbstractC2628Zg2.k(1454584284, to5, false);
                    InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) obj9;
                    if (k == c0767Hj0) {
                        k = new XH(interfaceC1367Nd18, 8);
                        to5.l0(k);
                    }
                    to5.r(false);
                    AbstractC7578tS2.a((InterfaceC0439Ef0) k, AbstractC1416Np2.o(184521172, to5, new C2089Uc((C2848aZ) obj6, file2, (Context) obj5, interfaceC1367Nd17, interfaceC1367Nd18, (C2663Zp1) obj4, 4)), null, AbstractC1416Np2.o(314385750, to5, new C7225s3(interfaceC1367Nd18, 11)), null, UM.f, AbstractC1416Np2.o(-1638301031, to5, new K8(10, interfaceC1367Nd17, file2)), null, 0L, 0L, 0L, 0L, 0.0f, null, to5, 1772598, 0, 16276);
                }
                to5.r(false);
                InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) obj7;
                File file3 = (File) interfaceC1367Nd19.getValue();
                if (file3 == null) {
                    return c0589Fq2;
                }
                to5.b0(1454648225);
                Object Q6 = to5.Q();
                if (Q6 == c0767Hj0) {
                    Q6 = new XH(interfaceC1367Nd19, 10);
                    to5.l0(Q6);
                }
                to5.r(false);
                int i3 = 12;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q6, AbstractC1416Np2.o(113269707, to5, new Q6((C2848aZ) obj6, file3, interfaceC1367Nd19, (C2663Zp1) obj4, 5)), null, AbstractC1416Np2.o(359077581, to5, new C7225s3(interfaceC1367Nd19, i3)), null, UM.i, AbstractC1416Np2.o(727789392, to5, new K(file3, i3)), null, 0L, 0L, 0L, 0L, 0.0f, null, to5, 1772598, 0, 16276);
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    List<C7958uz0> list5 = (List) ((InterfaceC1367Nd1) obj8).getValue();
                    if (list5 == null) {
                        to6.b0(-178257561);
                        String g6 = p13.g(R.string.settings_safety_common_loading, to6);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to6, 0, 0, 65530);
                        to6.r(false);
                    } else if (list5.isEmpty()) {
                        to6.b0(-1114123764);
                        HR2.b(d.d(c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, WM.a, to6, 12582918, 126);
                        to6.r(false);
                    } else {
                        to6.b0(-177679287);
                        to6.b0(-1114109743);
                        for (C7958uz0 c7958uz0 : list5) {
                            to6.b0(1585556908);
                            boolean g7 = to6.g(c7958uz0);
                            Object Q7 = to6.Q();
                            if (g7 || Q7 == c0767Hj0) {
                                Q7 = new D1(27, c7958uz0, (InterfaceC1367Nd1) obj5);
                                to6.l0(Q7);
                            }
                            to6.r(false);
                            AbstractC8066vP2.c(c7958uz0, (InterfaceC0439Ef0) Q7, new C6246o8((InterfaceC7329sT) obj6, (Context) obj9, (Object) c7958uz0, (InterfaceC1367Nd1) obj7, 13), to6, 0);
                            AbstractC8216w03.a(to6, d.f(c9113zb1, 8));
                        }
                        Object k2 = AbstractC2628Zg2.k(-1114096135, to6, false);
                        Object obj12 = k2;
                        if (k2 == c0767Hj0) {
                            XH xh2 = new XH((InterfaceC1367Nd1) obj4, 13);
                            to6.l0(xh2);
                            obj12 = xh2;
                        }
                        to6.r(false);
                        RX2.c((InterfaceC0439Ef0) obj12, null, false, null, null, null, null, null, null, WM.b, to6, 805306374, 510);
                        to6.r(false);
                    }
                    AbstractC8216w03.a(to6, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    to7.b0(-1293302110);
                    if (((C3056bO0) obj8).c) {
                        z3 = false;
                        YS2.c(p13.g(R.string.toolsui_proom_rules_end, to7), false, to7, 0, 2);
                    } else {
                        z3 = false;
                    }
                    to7.r(z3);
                    C3306cO0 c3306cO0 = (C3306cO0) obj5;
                    if (!c3306cO0.c() && c3306cO0.q == null && (!c3306cO0.a() || c3306cO0.u.isEmpty())) {
                        C9204zy0 v = BU2.v(0, ((C8060vO0) obj6).a);
                        ArrayList arrayList2 = new ArrayList();
                        C8954yy0 it4 = v.iterator();
                        while (it4.P) {
                            Object next = it4.next();
                            if (((Number) next).intValue() != c3306cO0.d) {
                                arrayList2.add(next);
                            }
                        }
                        boolean a = c3306cO0.a();
                        Set set = c3306cO0.y;
                        String str4 = (String) obj9;
                        List list6 = (List) obj7;
                        if (a) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it5 = arrayList2.iterator();
                            while (it5.hasNext()) {
                                Object next2 = it5.next();
                                if (!set.contains(Integer.valueOf(((Number) next2).intValue()))) {
                                    arrayList3.add(next2);
                                }
                            }
                            str = SK.R(arrayList3, ", ", null, null, new C1457Oa(26, (ArrayList) list6), 30);
                        } else {
                            str = str4;
                        }
                        if (c3306cO0.a()) {
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it6 = arrayList2.iterator();
                            while (it6.hasNext()) {
                                Object next3 = it6.next();
                                if (set.contains(Integer.valueOf(((Number) next3).intValue()))) {
                                    arrayList4.add(next3);
                                }
                            }
                            str4 = SK.R(arrayList4, ", ", null, null, new C1457Oa(25, (ArrayList) list6), 30);
                        }
                        if (c3306cO0.o) {
                            to7.b0(-1293280157);
                            YS2.c(p13.h(R.string.toolsui_proom_rematch_waiting, new Object[]{str}, to7), false, to7, 0, 2);
                            to7.r(false);
                        } else {
                            to7.b0(-1436875754);
                            to7.b0(-1293276304);
                            if (c3306cO0.p) {
                                z4 = false;
                                YS2.c(p13.h(R.string.toolsui_proom_rematch_them, new Object[]{str4}, to7), false, to7, 0, 2);
                            } else {
                                z4 = false;
                            }
                            to7.r(z4);
                            AbstractC5833mT2.q(p13.g(R.string.toolsui_proom_rematch, to7), new EA((AS) ((InterfaceC7329sT) obj4), 6), null, M03.l0(), false, to7, 0, 20);
                            to7.r(false);
                        }
                    }
                }
                return c0589Fq2;
            case 7:
                return c(obj, obj2, obj3);
            case 8:
                return e(obj, obj2, obj3);
            case 9:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC5106jZ2.a(p13.g(R.string.settings_core_optional_search_note, to8), null, EnumC2685Zv.N, to8, 384, 2);
                    float f4 = 10;
                    AbstractC8216w03.a(to8, d.f(c9113zb1, f4));
                    InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) obj8;
                    String str5 = (String) interfaceC1367Nd110.getValue();
                    to8.b0(234897421);
                    Object Q8 = to8.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) obj5;
                    if (Q8 == c0767Hj0) {
                        Q8 = new C5726m3(interfaceC1367Nd110, interfaceC1367Nd111, 15);
                        to8.l0(Q8);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q8;
                    to8.r(false);
                    String g8 = p13.g(R.string.settings_core_optional_tavily_hint, to8);
                    InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) obj6;
                    boolean k3 = AbstractC6357oZ2.k(interfaceC1367Nd112);
                    to8.b0(234903874);
                    Object Q9 = to8.Q();
                    if (Q9 == c0767Hj0) {
                        Q9 = new A71(interfaceC1367Nd112, 27);
                        to8.l0(Q9);
                    }
                    to8.r(false);
                    AbstractC6357oZ2.g(str5, interfaceC0543Ff0, g8, k3, (InterfaceC0439Ef0) Q9, to8, 24624);
                    float f5 = 8;
                    AbstractC8216w03.a(to8, d.f(c9113zb1, f5));
                    InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) obj9;
                    String str6 = (String) interfaceC1367Nd113.getValue();
                    to8.b0(234909516);
                    Object Q10 = to8.Q();
                    if (Q10 == c0767Hj0) {
                        Q10 = new C5726m3(interfaceC1367Nd113, interfaceC1367Nd111, 16);
                        to8.l0(Q10);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q10;
                    to8.r(false);
                    String g9 = p13.g(R.string.settings_core_optional_brave_hint, to8);
                    boolean booleanValue = ((Boolean) interfaceC1367Nd112.getValue()).booleanValue();
                    to8.b0(234915906);
                    Object Q11 = to8.Q();
                    if (Q11 == c0767Hj0) {
                        Q11 = new A71(interfaceC1367Nd112, 28);
                        to8.l0(Q11);
                    }
                    to8.r(false);
                    AbstractC6357oZ2.g(str6, interfaceC0543Ff02, g9, booleanValue, (InterfaceC0439Ef0) Q11, to8, 24624);
                    AbstractC8216w03.a(to8, d.f(c9113zb1, f5));
                    InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) obj7;
                    String str7 = (String) interfaceC1367Nd114.getValue();
                    to8.b0(234921515);
                    Object Q12 = to8.Q();
                    if (Q12 == c0767Hj0) {
                        Q12 = new C5726m3(interfaceC1367Nd114, interfaceC1367Nd111, 17);
                        to8.l0(Q12);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff03 = (InterfaceC0543Ff0) Q12;
                    to8.r(false);
                    String g10 = p13.g(R.string.settings_core_optional_serp_hint, to8);
                    boolean booleanValue2 = ((Boolean) interfaceC1367Nd112.getValue()).booleanValue();
                    to8.b0(234927842);
                    Object Q13 = to8.Q();
                    if (Q13 == c0767Hj0) {
                        Q13 = new A71(interfaceC1367Nd112, 29);
                        to8.l0(Q13);
                    }
                    to8.r(false);
                    AbstractC6357oZ2.g(str7, interfaceC0543Ff03, g10, booleanValue2, (InterfaceC0439Ef0) Q13, to8, 24624);
                    AbstractC6357oZ2.f(((Boolean) AbstractC4244g8.r(c9113zb1, f4, to8, interfaceC1367Nd111)).booleanValue(), false, null, new C1461Ob((IW1) obj4, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj5, 19), to8, 0, 6);
                }
                return c0589Fq2;
            case 10:
                return f(obj, obj2, obj3);
            default:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    for (C4614hb2 c4614hb2 : AbstractC4865ib2.a) {
                        C5802mM o = AbstractC1416Np2.o(-483752814, to9, new RM1(c4614hb2, i));
                        to9.b0(-1630584113);
                        boolean g11 = to9.g(c4614hb2);
                        Object Q14 = to9.Q();
                        if (g11 || Q14 == c0767Hj0) {
                            Q14 = new C4316gQ(16, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj4, c4614hb2, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj7);
                            to9.l0(Q14);
                        }
                        to9.r(false);
                        AbstractC8611xb.b(o, (InterfaceC0439Ef0) Q14, null, null, null, false, null, null, null, to9, 6, 508);
                        i = 11;
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8475x3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(3);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
        this.T = obj5;
        this.U = obj6;
    }
}
