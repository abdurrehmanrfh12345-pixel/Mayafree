package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class XS1 {
    public static final long a = AbstractC5216k03.d(4281652121L);
    public static final ExecutorService b = Executors.newSingleThreadExecutor();

    public static final void a(boolean z, InterfaceC9036zI0 interfaceC9036zI0, PS1 ps1, C6916qo1 c6916qo1, PS1 ps12, TO to, int i) {
        to.d0(502950830);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1750969373);
        Object Q = to.Q();
        Object obj = OO.a;
        Object obj2 = Q;
        if (Q == obj) {
            C6264oC1 c6264oC1 = new C6264oC1(context);
            c6264oC1.setScaleType(EnumC5764mC1.FILL_CENTER);
            to.l0(c6264oC1);
            obj2 = c6264oC1;
        }
        C6264oC1 c6264oC12 = (C6264oC1) obj2;
        Object k = AbstractC2628Zg2.k(-1750965554, to, false);
        if (k == obj) {
            k = Executors.newSingleThreadExecutor();
            to.l0(k);
        }
        ExecutorService executorService = (ExecutorService) k;
        to.r(false);
        AbstractC6793qJ2.b(C0589Fq2.a, new C3489d70(executorService, 2), to);
        AbstractC6793qJ2.b(Boolean.valueOf(z), new C6232o41(z, context, c6264oC12, executorService, interfaceC9036zI0, ps1, ps12, c6916qo1), to);
        a.a(new C4743i70(c6264oC12, 3), d.c, null, to, 48);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4173fr(z, interfaceC9036zI0, ps1, c6916qo1, ps12, i);
        }
    }

    public static final void b(C5582lT1 c5582lT1, float f, TO to, int i) {
        to.d0(1024265856);
        C2945ax0 a2 = BX2.a(BX2.e(0, to, "selfie"), 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1100, 0, AbstractC5473l20.d, 2), 1, 4), "arrow", to, 29112, 0);
        J92 b2 = AbstractC1881Sc.b(c5582lT1.d, AbstractC4833iT2.q(150, 0, null, 6), "hold", to, 3120, 20);
        C1589Ph.a.a();
        FY2.a(d.c, new MS1(c5582lT1.b == null && c5582lT1.c != null, c5582lT1, C1589Ph.c().k, f, b2, a2), to, 6);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1498Ok0(c5582lT1, f, i, 4);
        }
    }

    public static final void c(U80 u80, C6819qQ0 c6819qQ0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-1536717439);
        if ((i & 14) == 0) {
            i2 = (to.g(u80) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c6819qQ0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb1, 24);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            if (u80 instanceof Q80) {
                to.b0(-637196370);
                String g = p13.g(R.string.toolsui_selfie_model_wait, to);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                int i4 = i2;
                AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                C7992v70 c7992v70 = new C7992v70(u80, 2);
                InterfaceC0216Cb1 p = d.p(c9113zb1, 220);
                c1589Ph.a();
                AbstractC7517tD1.b(c7992v70, p, C1589Ph.c().k, 0L, 0, 0.0f, null, to, 48, 120);
                RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, QN.h, to, ((i4 >> 6) & 14) | 805306368, 510);
                to.r(false);
            } else {
                int i5 = i2;
                if (u80 instanceof R80) {
                    to.b0(-636510557);
                    String h2 = p13.h(R.string.settings_safety_capture_model_failed, new Object[]{AbstractC2628Zg2.q(((R80) u80).a).toLowerCase(Locale.ROOT).replace('_', ' ')}, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                    RX2.c(c6819qQ0, null, false, null, null, null, null, null, null, QN.i, to, ((i5 >> 3) & 14) | 805306368, 510);
                    RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, QN.j, to, ((i5 >> 6) & 14) | 805306368, 510);
                    to.r(false);
                } else {
                    to.b0(-635931663);
                    String g2 = p13.g(R.string.toolsui_selfie_model_wait, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                    RX2.c(c6819qQ0, null, false, null, null, null, null, null, null, QN.k, to, ((i5 >> 3) & 14) | 805306368, 510);
                    RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, QN.l, to, ((i5 >> 6) & 14) | 805306368, 510);
                    to.r(false);
                }
            }
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8242w70(u80, c6819qQ0, interfaceC0439Ef0, i, 1);
        }
    }

    public static final void d(C4885ih c4885ih, TO to, int i) {
        int i2;
        to.d0(248676789);
        if ((i & 14) == 0) {
            i2 = (to.i(c4885ih) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            C2449Xo c2449Xo = C7363sb1.b0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb1, 16);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g = p13.g(R.string.settings_safety_capture_need_camera, to);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, 10));
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            c1589Ph.a();
            AbstractC6028nG.c(c4885ih, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, QN.f, to, (i2 & 14) | 805306368, 494);
            AbstractC8216w03.a(to, d.f(c9113zb1, 6));
            RX2.c(new C6819qQ0(context, 23), null, false, null, null, null, null, null, null, QN.g, to, 805306368, 510);
            String g2 = p13.g(R.string.settings_safety_capture_need_camera_hint, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 15, c4885ih);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0263, code lost:
    
        if (defpackage.TX2.b(r77.Q(), java.lang.Integer.valueOf(r14)) == false) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(C8584xU0 c8584xU0, TO to, int i) {
        int i2;
        EnumC1120Kt1 enumC1120Kt1;
        boolean z;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        String f;
        EnumC1120Kt1 enumC1120Kt12;
        long j;
        C0995Jo0 c0995Jo0;
        C4832iT1 c4832iT1;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        InterfaceC0259Cm0 interfaceC0259Cm0;
        EnumC1120Kt1 enumC1120Kt13;
        C6060nO c6060nO3;
        C9113zb1 c9113zb1;
        C6060nO c6060nO4;
        C6060nO c6060nO5;
        int i3;
        C1569Pc c1569Pc;
        InterfaceC1693Qh interfaceC1693Qh;
        C6060nO c6060nO6;
        int i4;
        Throwable th;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Context context;
        C4832iT1 c4832iT12;
        C0995Jo0 c0995Jo02;
        EnumC1120Kt1 enumC1120Kt14;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        boolean z3;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        EnumC1120Kt1 enumC1120Kt15;
        String str;
        TO to2;
        boolean z4;
        boolean z5;
        boolean z6;
        String str2;
        int i5;
        int i6;
        C8584xU0 c8584xU02 = c8584xU0;
        to.d0(1038020434);
        if ((i & 14) == 0) {
            i2 = (to.i(c8584xU02) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context2.getApplicationContext();
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            InterfaceC0259Cm0 interfaceC0259Cm02 = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
            to.b0(2012304887);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = (GS1) JS1.b.getValue();
                to.l0(Q);
            }
            GS1 gs1 = (GS1) Q;
            Object k = AbstractC2628Zg2.k(2012306811, to, false);
            if (k == c0767Hj0) {
                String str3 = gs1 != null ? gs1.a : null;
                if (str3 == null) {
                    str3 = "";
                }
                k = new C4832iT1(str3);
                to.l0(k);
            }
            C4832iT1 c4832iT13 = (C4832iT1) k;
            to.r(false);
            InterfaceC1367Nd1 b2 = AbstractC6217o03.b(c4832iT13.h, to);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(Y80.j, to);
            to.b0(2012312884);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC6454oy.c(RQ2.b(context2, "android.permission.CAMERA") == 0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) Q2;
            to.r(false);
            H2 h2 = new H2(6);
            to.b0(2012321472);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new TR0(interfaceC1367Nd15, 25);
                to.l0(Q3);
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q3, to, 56);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C5493l70(interfaceC9036zI0, context2, interfaceC1367Nd15, 1), to);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            AbstractC6793qJ2.e(to, new OS1(r, interfaceC1367Nd15, applicationContext, null), c0589Fq2);
            AbstractC6793qJ2.b(c0589Fq2, new PS1(c4832iT13, 0), to);
            boolean z7 = ((U80) d.getValue()) instanceof T80;
            to.b0(2012377932);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) Q4;
            to.r(false);
            AbstractC6793qJ2.e(to, new RS1(z7, applicationContext, interfaceC1367Nd16, null), Boolean.valueOf(z7));
            boolean z8 = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue() && z7 && !((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
            EnumC1120Kt1 enumC1120Kt16 = ((C5582lT1) b2.getValue()).a;
            EnumC1120Kt1 enumC1120Kt17 = EnumC1120Kt1.N;
            EnumC1120Kt1 enumC1120Kt18 = EnumC1120Kt1.O;
            EnumC1120Kt1 enumC1120Kt19 = EnumC1120Kt1.P;
            boolean z9 = enumC1120Kt16 == enumC1120Kt17 || ((C5582lT1) b2.getValue()).a == enumC1120Kt18 || ((C5582lT1) b2.getValue()).a == enumC1120Kt19;
            to.b0(2012389844);
            if (z8 && z9 && !((Boolean) to.l(AbstractC3242c80.a)).booleanValue()) {
                enumC1120Kt1 = enumC1120Kt18;
                z = false;
                z2 = true;
            } else {
                enumC1120Kt1 = enumC1120Kt18;
                z = false;
                z2 = false;
            }
            to.r(z);
            boolean z10 = z8;
            AbstractC6793qJ2.e(to, new SS1(c4832iT13, interfaceC0259Cm02, applicationContext, b2, null), ((C5582lT1) b2.getValue()).a);
            to.b0(2012412133);
            Object Q5 = to.Q();
            if (Q5 == c0767Hj0) {
                Q5 = AbstractC6209nz0.a(0.0f);
                to.l0(Q5);
            }
            C1569Pc c1569Pc2 = (C1569Pc) Q5;
            to.r(false);
            boolean z11 = z9;
            AbstractC6793qJ2.e(to, new TS1(interfaceC0259Cm02, c1569Pc2, b2, null), ((C5582lT1) b2.getValue()).a);
            C9113zb1 c9113zb12 = C9113zb1.b;
            FillElement fillElement = d.c;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.a(fillElement, K03.d(), null, 6), 20, 16);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo03 = JO.b;
            InterfaceC1693Qh interfaceC1693Qh2 = to.a;
            if (!(interfaceC1693Qh2 instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo03);
            } else {
                to.o0();
            }
            C6060nO c6060nO7 = JO.f;
            YQ2.c(to, c6060nO7, a2);
            C6060nO c6060nO8 = JO.e;
            YQ2.c(to, c6060nO8, n2);
            C6060nO c6060nO9 = JO.g;
            if (to.O) {
                interfaceC1367Nd1 = interfaceC1367Nd15;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd15;
            }
            AbstractC4244g8.n(i7, to, i7, c6060nO9);
            C6060nO c6060nO10 = JO.d;
            YQ2.c(to, c6060nO10, h);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_selfie_label, to), null, K03.e().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
            AbstractC2020Tk2.b(IB0.h(c9113zb12, 4, to, R.string.toolsui_selfie_title, to), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 0, 0, 65530);
            int ordinal = ((C5582lT1) AbstractC4244g8.i(c9113zb12, 6, to, b2)).a.ordinal();
            if (ordinal == 3) {
                f = AT0.f(to, 1659534038, R.string.toolsui_selfie_saved, to, false);
            } else if (ordinal == 4) {
                to.b0(1659536563);
                EnumC4330gT1 enumC4330gT1 = ((C5582lT1) b2.getValue()).h;
                int i8 = enumC4330gT1 == null ? -1 : VS1.a[enumC4330gT1.ordinal()];
                f = p13.g((i8 == -1 || i8 == 1) ? R.string.toolsui_selfie_timeout_no_face : i8 != 2 ? R.string.toolsui_selfie_timeout_pose : R.string.toolsui_selfie_timeout_dark, to);
                to.r(false);
            } else if (ordinal != 5) {
                f = AT0.f(to, 1659541878, R.string.toolsui_selfie_intro, to, false);
            } else {
                to.b0(1659538987);
                String str4 = ((C5582lT1) b2.getValue()).i;
                f = p13.h(R.string.toolsui_selfie_failed, new Object[]{str4 != null ? str4 : ""}, to);
                to.r(false);
            }
            String str5 = f;
            EnumC1120Kt1 enumC1120Kt110 = ((C5582lT1) b2.getValue()).a;
            EnumC1120Kt1 enumC1120Kt111 = EnumC1120Kt1.R;
            EnumC1120Kt1 enumC1120Kt112 = EnumC1120Kt1.Q;
            long j2 = a;
            if (enumC1120Kt110 == enumC1120Kt111 || ((C5582lT1) b2.getValue()).a == EnumC1120Kt1.S) {
                enumC1120Kt12 = enumC1120Kt112;
                j = K03.e().o;
            } else if (((C5582lT1) b2.getValue()).a == enumC1120Kt112) {
                enumC1120Kt12 = enumC1120Kt112;
                j = j2;
            } else {
                enumC1120Kt12 = enumC1120Kt112;
                j = K03.e().q;
            }
            AbstractC2020Tk2.b(str5, null, j, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
            InterfaceC0216Cb1 f2 = LZ2.f(androidx.compose.foundation.layout.a.e(AbstractC4244g8.d(c9113zb12, 12, to, c9113zb12, 1.0f), 0.75f), AbstractC6304oM1.b(28));
            long j3 = ZK.b;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(androidx.compose.foundation.a.b(f2, j3, c2366Wt0), z2 && ((C5582lT1) b2.getValue()).a != enumC1120Kt19, null, null, new US1(applicationContext, c4832iT13, interfaceC0259Cm02, 0), 6);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i9 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, e);
            if (!(interfaceC1693Qh2 instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                c0995Jo0 = c0995Jo03;
                to.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo03;
                to.o0();
            }
            YQ2.c(to, c6060nO7, e2);
            YQ2.c(to, c6060nO8, n3);
            if (to.O) {
                c4832iT1 = c4832iT13;
            } else {
                c4832iT1 = c4832iT13;
                if (TX2.b(to.Q(), Integer.valueOf(i9))) {
                    c6060nO2 = c6060nO10;
                    c6060nO = c6060nO9;
                    YQ2.c(to, c6060nO2, h3);
                    if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                        to.b0(1582995955);
                        d(new C4885ih(r, 27), to, 0);
                        to.r(false);
                        i4 = 2;
                        c6060nO6 = c6060nO2;
                        c9113zb1 = c9113zb12;
                        context = applicationContext;
                        interfaceC1693Qh = interfaceC1693Qh2;
                        c6060nO4 = c6060nO;
                        c6060nO5 = c6060nO7;
                        interfaceC0259Cm0 = interfaceC0259Cm02;
                        c6060nO3 = c6060nO8;
                        c1569Pc = c1569Pc2;
                        c4832iT12 = c4832iT1;
                        enumC1120Kt13 = enumC1120Kt12;
                        th = null;
                        i3 = 14;
                        c0995Jo02 = c0995Jo0;
                        interfaceC1367Nd12 = b2;
                        enumC1120Kt14 = enumC1120Kt1;
                        c8584xU02 = c8584xU0;
                    } else if (z7) {
                        C0995Jo0 c0995Jo04 = c0995Jo0;
                        interfaceC0259Cm0 = interfaceC0259Cm02;
                        c8584xU02 = c8584xU0;
                        if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                            to.b0(1828532912);
                            AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_engine_failed, to), androidx.compose.foundation.layout.a.m(c9113zb12, 24), K03.e().o, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 48, 0, 65016);
                            to.r(false);
                            c6060nO3 = c6060nO8;
                            c9113zb1 = c9113zb12;
                            c6060nO4 = c6060nO;
                            c6060nO5 = c6060nO7;
                            i3 = 14;
                            context = applicationContext;
                            enumC1120Kt14 = enumC1120Kt1;
                            c1569Pc = c1569Pc2;
                            interfaceC1693Qh = interfaceC1693Qh2;
                            c4832iT12 = c4832iT1;
                            c6060nO6 = c6060nO2;
                            enumC1120Kt13 = enumC1120Kt12;
                            i4 = 2;
                            th = null;
                            interfaceC1367Nd12 = b2;
                            c0995Jo02 = c0995Jo04;
                        } else {
                            C6060nO c6060nO11 = c6060nO2;
                            enumC1120Kt13 = enumC1120Kt12;
                            if (((C5582lT1) b2.getValue()).a != enumC1120Kt13 || ((C5582lT1) b2.getValue()).f == null) {
                                c6060nO3 = c6060nO8;
                                c9113zb1 = c9113zb12;
                                c6060nO4 = c6060nO;
                                c6060nO5 = c6060nO7;
                                i3 = 14;
                                EnumC1120Kt1 enumC1120Kt113 = enumC1120Kt1;
                                c1569Pc = c1569Pc2;
                                interfaceC1693Qh = interfaceC1693Qh2;
                                C4832iT1 c4832iT14 = c4832iT1;
                                c6060nO6 = c6060nO11;
                                i4 = 2;
                                th = null;
                                interfaceC1367Nd12 = b2;
                                to.b0(1829083472);
                                context = applicationContext;
                                a(z2, interfaceC9036zI0, new PS1(c4832iT14, 1), new C6916qo1(15, applicationContext, c4832iT14), new PS1(c4832iT14, 2), to, 64);
                                to.b0(1583035356);
                                if (z11) {
                                    b((C5582lT1) interfaceC1367Nd12.getValue(), ((Number) c1569Pc.d()).floatValue(), to, 8);
                                }
                                to.r(false);
                                if (((C5582lT1) interfaceC1367Nd12.getValue()).e > 0) {
                                    enumC1120Kt14 = enumC1120Kt113;
                                    if (((C5582lT1) interfaceC1367Nd12.getValue()).a == enumC1120Kt14) {
                                        c0995Jo02 = c0995Jo04;
                                        c4832iT12 = c4832iT14;
                                        AbstractC2020Tk2.b(String.valueOf(((C5582lT1) interfaceC1367Nd12.getValue()).e), null, ZK.d, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.A(), to, 196992, 0, 65498);
                                    } else {
                                        c4832iT12 = c4832iT14;
                                        c0995Jo02 = c0995Jo04;
                                    }
                                } else {
                                    c4832iT12 = c4832iT14;
                                    c0995Jo02 = c0995Jo04;
                                    enumC1120Kt14 = enumC1120Kt113;
                                }
                                to.r(false);
                            } else {
                                to.b0(1583016002);
                                c6060nO3 = c6060nO8;
                                c6060nO6 = c6060nO11;
                                c9113zb1 = c9113zb12;
                                c1569Pc = c1569Pc2;
                                interfaceC1367Nd12 = b2;
                                c6060nO5 = c6060nO7;
                                i4 = 2;
                                th = null;
                                interfaceC1693Qh = interfaceC1693Qh2;
                                c6060nO4 = c6060nO;
                                i3 = 14;
                                AbstractC4088fV2.b(new C4109fb(((C5582lT1) b2.getValue()).f), null, fillElement, JR.a, to, 25016, 232);
                                to.r(false);
                                c0995Jo02 = c0995Jo04;
                                c4832iT12 = c4832iT1;
                                enumC1120Kt14 = enumC1120Kt1;
                                context = applicationContext;
                            }
                        }
                    } else {
                        to.b0(1582999459);
                        U80 u80 = (U80) d.getValue();
                        C6819qQ0 c6819qQ0 = new C6819qQ0(applicationContext, 24);
                        to.b0(1583001845);
                        C0995Jo0 c0995Jo05 = c0995Jo0;
                        boolean z12 = (i2 & 14) == 4;
                        Object Q6 = to.Q();
                        if (z12 || Q6 == c0767Hj0) {
                            interfaceC0259Cm0 = interfaceC0259Cm02;
                            interfaceC1367Nd13 = b2;
                            c8584xU02 = c8584xU0;
                            Q6 = new D4(c8584xU02, 16);
                            to.l0(Q6);
                        } else {
                            interfaceC0259Cm0 = interfaceC0259Cm02;
                            interfaceC1367Nd13 = b2;
                            c8584xU02 = c8584xU0;
                        }
                        to.r(false);
                        c(u80, c6819qQ0, (InterfaceC0439Ef0) Q6, to, 0);
                        to.r(false);
                        c6060nO6 = c6060nO2;
                        c9113zb1 = c9113zb12;
                        context = applicationContext;
                        interfaceC1693Qh = interfaceC1693Qh2;
                        c6060nO4 = c6060nO;
                        c6060nO5 = c6060nO7;
                        c6060nO3 = c6060nO8;
                        i3 = 14;
                        enumC1120Kt14 = enumC1120Kt1;
                        c1569Pc = c1569Pc2;
                        c0995Jo02 = c0995Jo05;
                        c4832iT12 = c4832iT1;
                        enumC1120Kt13 = enumC1120Kt12;
                        i4 = 2;
                        th = null;
                        interfaceC1367Nd12 = interfaceC1367Nd13;
                    }
                    to.b0(1583048427);
                    if (((Number) c1569Pc.d()).floatValue() <= 0.0f) {
                        z3 = false;
                        AbstractC5426kr.a(androidx.compose.foundation.a.b(fillElement, ZK.b(((Number) c1569Pc.d()).floatValue(), ZK.d), c2366Wt0), to, 0);
                    } else {
                        z3 = false;
                    }
                    to.r(z3);
                    to.r(true);
                    float f3 = i3;
                    C9113zb1 c9113zb13 = c9113zb1;
                    AbstractC8216w03.a(to, d.f(c9113zb13, f3));
                    to.b0(1659629693);
                    if (z10 && z11) {
                        if (((C5582lT1) interfaceC1367Nd12.getValue()).a != enumC1120Kt19) {
                            i6 = 1659632214;
                            z6 = false;
                        } else {
                            z6 = false;
                            if (((C5582lT1) interfaceC1367Nd12.getValue()).a == enumC1120Kt14) {
                                i6 = 1659635190;
                            } else {
                                if (((C5582lT1) interfaceC1367Nd12.getValue()).b != null) {
                                    to.b0(1659637871);
                                    switch (((C5582lT1) interfaceC1367Nd12.getValue()).b.ordinal()) {
                                        case 0:
                                            i5 = R.string.toolsui_selfie_hint_no_face;
                                            break;
                                        case 1:
                                            i5 = R.string.toolsui_selfie_hint_dark;
                                            break;
                                        case 2:
                                            i5 = R.string.toolsui_selfie_hint_too_far;
                                            break;
                                        case 3:
                                            i5 = R.string.toolsui_selfie_hint_too_close;
                                            break;
                                        case 4:
                                            i5 = R.string.toolsui_selfie_hint_move_up;
                                            break;
                                        case 5:
                                            i5 = R.string.toolsui_selfie_hint_move_down;
                                            break;
                                        case 6:
                                            i5 = R.string.toolsui_selfie_hint_off_centre;
                                            break;
                                        case 7:
                                            i5 = R.string.toolsui_selfie_hint_turned;
                                            break;
                                        case 8:
                                            i5 = R.string.toolsui_selfie_hint_tilted;
                                            break;
                                        default:
                                            throw new RuntimeException();
                                    }
                                    str2 = p13.g(i5, to);
                                    to.r(false);
                                } else if (((C5582lT1) interfaceC1367Nd12.getValue()).c != null) {
                                    str2 = AT0.f(to, 1659640250, R.string.toolsui_selfie_hint_hold, to, false);
                                } else {
                                    to.b0(-90686858);
                                    to.r(false);
                                    str2 = " ";
                                }
                                AbstractC2020Tk2.b(str2, null, ((C5582lT1) interfaceC1367Nd12.getValue()).b == null ? j2 : K03.e().q, 0L, null, C3370ce0.T, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 196608, 0, 64986);
                            }
                        }
                        str2 = AT0.f(to, i6, R.string.toolsui_selfie_smile, to, z6);
                        AbstractC2020Tk2.b(str2, null, ((C5582lT1) interfaceC1367Nd12.getValue()).b == null ? j2 : K03.e().q, 0L, null, C3370ce0.T, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 196608, 0, 64986);
                    }
                    interfaceC1367Nd14 = interfaceC1367Nd12;
                    if (((C5582lT1) AT0.c(to, false, 1659651717, interfaceC1367Nd14)).a == enumC1120Kt13) {
                        String str6 = c4832iT12.a;
                        if (!AbstractC2396Xa2.p(str6)) {
                            enumC1120Kt15 = enumC1120Kt19;
                            AbstractC2020Tk2.b(p13.h(R.string.toolsui_selfie_send_hint, new Object[]{str6}, to), null, K03.e().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                            to.r(false);
                            str = ((C5582lT1) interfaceC1367Nd14.getValue()).j;
                            to.b0(1659661389);
                            if (str != null) {
                                AbstractC2020Tk2.b(str, null, K03.e().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                            }
                            to.r(false);
                            AbstractC8216w03.a(to, d.f(c9113zb13, f3));
                            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.X, to, 6);
                            int i10 = to.P;
                            InterfaceC3431ct1 n4 = to.n();
                            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb13);
                            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw th;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo02);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, c6060nO5, b3);
                            YQ2.c(to, c6060nO3, n4);
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                                AbstractC4244g8.n(i10, to, i10, c6060nO4);
                            }
                            YQ2.c(to, c6060nO6, h4);
                            int ordinal2 = ((C5582lT1) interfaceC1367Nd14.getValue()).a.ordinal();
                            if (ordinal2 == 0 || ordinal2 == 1 || ordinal2 == i4) {
                                to.b0(1831306172);
                                to.b0(1583095598);
                                if (z10) {
                                    US1 us1 = new US1(context, c4832iT12, interfaceC0259Cm0, 1);
                                    boolean z13 = ((C5582lT1) interfaceC1367Nd14.getValue()).a != enumC1120Kt15;
                                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                                    to2 = to;
                                    z4 = false;
                                    AbstractC6028nG.c(us1, null, z13, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, QN.a, to, 805306368, 490);
                                } else {
                                    to2 = to;
                                    z4 = false;
                                }
                                to2.r(z4);
                                AbstractC6028nG.g(c8584xU0, null, false, null, null, null, null, null, null, QN.b, to, (i2 & 14) | 805306368, 510);
                                to2.r(z4);
                            } else if (ordinal2 == 3) {
                                to.b0(1583114026);
                                C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                                to2 = to;
                                AbstractC6028nG.c(c8584xU0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, QN.c, to, 805306368 | (i2 & 14), 494);
                                to2.r(false);
                            } else if (ordinal2 == 4 || ordinal2 == 5) {
                                to.b0(1832139948);
                                C5776mF1 c5776mF1 = new C5776mF1(c4832iT12, 6);
                                C9169zp1 c9169zp13 = AbstractC1429Nt.a;
                                AbstractC6028nG.c(c5776mF1, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, QN.d, to, 805306368, 494);
                                AbstractC6028nG.g(c8584xU0, null, false, null, null, null, null, null, null, QN.e, to, (i2 & 14) | 805306368, 510);
                                to.r(false);
                                to2 = to;
                            } else {
                                to.b0(1832505562);
                                to.r(false);
                                z5 = true;
                                to2 = to;
                                to2.r(z5);
                                to2.r(z5);
                            }
                            z5 = true;
                            to2.r(z5);
                            to2.r(z5);
                        }
                    }
                    enumC1120Kt15 = enumC1120Kt19;
                    to.r(false);
                    str = ((C5582lT1) interfaceC1367Nd14.getValue()).j;
                    to.b0(1659661389);
                    if (str != null) {
                    }
                    to.r(false);
                    AbstractC8216w03.a(to, d.f(c9113zb13, f3));
                    C8803yM1 b32 = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.X, to, 6);
                    int i102 = to.P;
                    InterfaceC3431ct1 n42 = to.n();
                    InterfaceC0216Cb1 h42 = CP0.h(to, c9113zb13);
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    }
                }
            }
            c6060nO = c6060nO9;
            AbstractC4244g8.n(i9, to, i9, c6060nO);
            c6060nO2 = c6060nO10;
            YQ2.c(to, c6060nO2, h3);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            }
            to.b0(1583048427);
            if (((Number) c1569Pc.d()).floatValue() <= 0.0f) {
            }
            to.r(z3);
            to.r(true);
            float f32 = i3;
            C9113zb1 c9113zb132 = c9113zb1;
            AbstractC8216w03.a(to, d.f(c9113zb132, f32));
            to.b0(1659629693);
            if (z10) {
                if (((C5582lT1) interfaceC1367Nd12.getValue()).a != enumC1120Kt19) {
                }
                str2 = AT0.f(to, i6, R.string.toolsui_selfie_smile, to, z6);
                AbstractC2020Tk2.b(str2, null, ((C5582lT1) interfaceC1367Nd12.getValue()).b == null ? j2 : K03.e().q, 0L, null, C3370ce0.T, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 196608, 0, 64986);
            }
            interfaceC1367Nd14 = interfaceC1367Nd12;
            if (((C5582lT1) AT0.c(to, false, 1659651717, interfaceC1367Nd14)).a == enumC1120Kt13) {
            }
            enumC1120Kt15 = enumC1120Kt19;
            to.r(false);
            str = ((C5582lT1) interfaceC1367Nd14.getValue()).j;
            to.b0(1659661389);
            if (str != null) {
            }
            to.r(false);
            AbstractC8216w03.a(to, d.f(c9113zb132, f32));
            C8803yM1 b322 = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.X, to, 6);
            int i1022 = to.P;
            InterfaceC3431ct1 n422 = to.n();
            InterfaceC0216Cb1 h422 = CP0.h(to, c9113zb132);
            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 16, c8584xU02);
        }
    }

    public static final void f(C4832iT1 c4832iT1, String str, long j) {
        Object value;
        c4832iT1.g = true;
        M92 m92 = c4832iT1.h;
        do {
            value = m92.getValue();
        } while (!m92.h(value, C5582lT1.a((C5582lT1) value, EnumC1120Kt1.S, null, null, 0.0f, 0, null, null, null, str, null, 750)));
        M92 m922 = JS1.e;
        FS1 fs1 = new FS1(3, j, "", str);
        m922.getClass();
        m922.j(null, fs1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0124, code lost:
    
        if ((!defpackage.AbstractC2396Xa2.p(r0)) != false) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1727Qp1 g(Context context, InterfaceC7188ru0 interfaceC7188ru0) {
        String rk1;
        Bitmap bitmap;
        try {
            ByteBuffer r = interfaceC7188ru0.k()[0].r();
            int remaining = r.remaining();
            byte[] bArr = new byte[remaining];
            r.get(bArr);
            int a2 = interfaceC7188ru0.p().a();
            interfaceC7188ru0.close();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
            int i = 1;
            while (true) {
                int i2 = i * 2;
                if (Math.max(options.outWidth, options.outHeight) / i2 < 1600) {
                    break;
                }
                i = i2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining, options2);
            if (decodeByteArray == null) {
                throw new IllegalStateException("decode");
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(a2);
            matrix.postScale(-1.0f, 1.0f);
            Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
            if (createBitmap != decodeByteArray) {
                decodeByteArray.recycle();
            }
            String g = AbstractC1815Rl1.g("Maya_selfie_", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()), ".jpg");
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", g);
            contentValues.put("mime_type", "image/jpeg");
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                contentValues.put("relative_path", "Pictures/Maya");
                contentValues.put("is_pending", (Integer) 1);
            } else {
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Maya");
                file.mkdirs();
                contentValues.put("_data", new File(file, g).getAbsolutePath());
            }
            Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (insert == null) {
                throw new IllegalStateException("MediaStore refused the file");
            }
            try {
                OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                if (openOutputStream == null) {
                    throw new IllegalStateException("could not open the file");
                }
                try {
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 92, openOutputStream);
                    PZ2.s(openOutputStream, null);
                    if (i3 >= 29) {
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", (Integer) 0);
                        contentResolver.update(insert, contentValues2, null, null);
                    }
                    try {
                        Cursor query = context.getContentResolver().query(insert, new String[]{"_data"}, null, null, null);
                        if (query != null) {
                            try {
                                if (query.moveToFirst() && (rk1 = query.getString(0)) != null) {
                                }
                                rk1 = null;
                                PZ2.s(query, null);
                            } finally {
                            }
                        } else {
                            rk1 = null;
                        }
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    String str = rk1 instanceof RK1 ? null : rk1;
                    if (str == null) {
                        str = AbstractC5894mj.s("/storage/emulated/0/Pictures/Maya/", g);
                    }
                    float min = Math.min(1.0f, 720.0f / Math.max(createBitmap.getWidth(), createBitmap.getHeight()));
                    if (min < 1.0f) {
                        int width = (int) (createBitmap.getWidth() * min);
                        if (width < 1) {
                            width = 1;
                        }
                        int height = (int) (createBitmap.getHeight() * min);
                        if (height < 1) {
                            height = 1;
                        }
                        bitmap = Bitmap.createScaledBitmap(createBitmap, width, height, true);
                    } else {
                        bitmap = createBitmap;
                    }
                    if (bitmap != createBitmap) {
                        createBitmap.recycle();
                    }
                    return new C1727Qp1(bitmap, str);
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    contentResolver.delete(insert, null, null);
                } catch (Throwable unused) {
                }
                createBitmap.recycle();
                throw th2;
            }
        } catch (Throwable th3) {
            interfaceC7188ru0.close();
            throw th3;
        }
    }

    public static final void h(Context context, C4832iT1 c4832iT1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Object value;
        Object value2;
        EnumC1120Kt1 enumC1120Kt1 = ((C5582lT1) c4832iT1.h.getValue()).a;
        if (enumC1120Kt1 == EnumC1120Kt1.N || enumC1120Kt1 == EnumC1120Kt1.O) {
            C3680dt0 c3680dt0 = c4832iT1.f;
            if (c3680dt0 == null) {
                M92 m92 = c4832iT1.h;
                do {
                    value2 = m92.getValue();
                } while (!m92.h(value2, C5582lT1.a((C5582lT1) value2, null, null, null, 0.0f, 0, null, null, null, null, AbstractC8320wQ2.h(context, R.string.settings_safety_capture_camera_busy, new Object[0]), 511)));
            } else {
                M92 m922 = c4832iT1.h;
                do {
                    value = m922.getValue();
                } while (!m922.h(value, C5582lT1.a((C5582lT1) value, EnumC1120Kt1.P, null, null, 0.0f, 0, null, null, null, null, null, 1006)));
                interfaceC0543Ff0.l(new C0363Dm0());
                c3680dt0.I(b, new WS1(context, c4832iT1));
            }
        }
    }

    public static final float i(Bitmap bitmap, int i, int i2, int i3, int i4) {
        int l = BU2.l(i, 0, bitmap.getWidth() - 1);
        int l2 = BU2.l(i2, 0, bitmap.getHeight() - 1);
        int l3 = BU2.l(i3, l + 1, bitmap.getWidth());
        int l4 = BU2.l(i4, l2 + 1, bitmap.getHeight());
        int i5 = 0;
        float f = 0.0f;
        for (int i6 = 0; i6 < 12; i6++) {
            for (int i7 = 0; i7 < 12; i7++) {
                float f2 = 12;
                int pixel = bitmap.getPixel(((int) (((i7 + 0.5f) * ((l3 - l) - 1)) / f2)) + l, ((int) (((i6 + 0.5f) * ((l4 - l2) - 1)) / f2)) + l2);
                f += ((pixel & 255) * 0.114f) + (((pixel >> 8) & 255) * 0.587f) + (((pixel >> 16) & 255) * 0.299f);
                i5++;
            }
        }
        if (i5 == 0) {
            return 0.0f;
        }
        return f / i5;
    }
}
