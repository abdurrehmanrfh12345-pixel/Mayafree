package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* renamed from: Rc1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1779Rc1 implements InterfaceC2245Vp, InterfaceC5330kT, InterfaceC1307Mo1, InterfaceC0152Bl1, InterfaceC2421Xh, InterfaceC0736Hb1, TD1, InterfaceC7368sc2 {
    public static volatile HB1 X;
    public final /* synthetic */ int N;
    public static final C1779Rc1 O = new C1779Rc1(1);
    public static final C1779Rc1 P = new C1779Rc1(2);
    public static final C1779Rc1 Q = new C1779Rc1(4);
    public static final C1779Rc1 R = new C1779Rc1(6);
    public static final /* synthetic */ C1779Rc1 S = new C1779Rc1(7);
    public static final C1779Rc1 T = new C1779Rc1(8);
    public static final C1779Rc1 U = new C1779Rc1(9);
    public static final C1779Rc1 V = new C1779Rc1(10);
    public static final C1779Rc1 W = new C1779Rc1(11);
    public static final C1779Rc1 Y = new C1779Rc1(12);
    public static final C1779Rc1 Z = new C1779Rc1(13);
    public static final C3229c5 a0 = new C3229c5(9);
    public static final C3229c5 b0 = new C3229c5(10);
    public static final C1779Rc1 c0 = new C1779Rc1(15);
    public static final /* synthetic */ C1779Rc1 d0 = new C1779Rc1(16);
    public static final C1779Rc1 e0 = new C1779Rc1(17);

    public /* synthetic */ C1779Rc1(int i) {
        this.N = i;
    }

    public static C6655pl2 A() {
        return I(32.0f, 40.0f, C3370ce0.U, -0.5f);
    }

    public static C6655pl2 B() {
        return I(12.0f, 16.0f, C3370ce0.T, 0.9f);
    }

    public static C6655pl2 C() {
        return I(28.0f, 34.0f, C3370ce0.U, -0.6f);
    }

    public static C6655pl2 D() {
        return I(11.0f, 14.0f, C3370ce0.S, 0.2f);
    }

    public static C6655pl2 E() {
        return I(20.0f, 28.0f, C3370ce0.T, -0.2f);
    }

    public static C2677Zt F(byte[] bArr) {
        int length = bArr.length;
        AbstractC6890qi.b(bArr.length, 0, length);
        return new C2677Zt(AbstractC6140ni.m(bArr, 0, length));
    }

    public static C6655pl2 I(float f, float f2, C3370ce0 c3370ce0, float f3) {
        C3370ce0 c3370ce02;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        AbstractC0223Cd0 a = ((SV0) C1589Ph.c.getValue()).a();
        c1589Ph.a();
        long g = UO2.g(C1589Ph.e().P * f, 4294967296L);
        c1589Ph.a();
        long g2 = UO2.g(C1589Ph.e().P * f2, 4294967296L);
        if (JZ2.i()) {
            int i = c3370ce0.N;
            c3370ce02 = i >= 700 ? C3370ce0.W : i >= 600 ? C3370ce0.V : C3370ce0.U;
        } else {
            c3370ce02 = c3370ce0;
        }
        return new C6655pl2(0L, g, c3370ce02, a, UO2.g(f3, 4294967296L), null, 0, g2, null, 16645977);
    }

    public static final void h(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_setup", AbstractC8320wQ2.h(context, R.string.system_channel_setup, new Object[0]), 3));
        String h = AbstractC8320wQ2.h(context, R.string.system_enrol_notice_title, new Object[0]);
        String h2 = AbstractC8320wQ2.h(context, R.string.system_enrol_notice_text, new Object[0]);
        PendingIntent activity = PendingIntent.getActivity(context, 7364, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "settings_guardian").addFlags(335544320), 201326592);
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_setup");
        c6888qh1.v.icon = android.R.drawable.ic_lock_lock;
        c6888qh1.e = C6888qh1.c(h);
        c6888qh1.f = C6888qh1.c(h2);
        C6510pB1 c6510pB1 = new C6510pB1(12);
        c6510pB1.P = C6888qh1.c(h2);
        c6888qh1.e(c6510pB1);
        c6888qh1.d(8);
        c6888qh1.d(16);
        c6888qh1.g = activity;
        notificationManager.notify(7364, c6888qh1.b());
    }

    public static void j(Context context, C8390wi0 c8390wi0) {
        C1779Rc1 c1779Rc1 = R;
        long currentTimeMillis = System.currentTimeMillis();
        ZoneId systemDefault = ZoneId.systemDefault();
        synchronized (c1779Rc1) {
            context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).edit().putString("days", c1779Rc1.o(context).a(c8390wi0, currentTimeMillis, systemDefault).b()).apply();
        }
    }

    public static S03 l(C7571tR c7571tR, UR ur, long j, long j2) {
        SR sr;
        long j3 = c7571tR.o;
        UR ur2 = c7571tR.n;
        if (ur == ur2 && j2 == j3) {
            return new TR(1);
        }
        int ordinal = ur.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            sr = new SR(C7571tR.a(c7571tR, 0L, null, null, null, null, null, null, null, null, ur, 0L, 0L, j, 0L, 0L, null, 843775));
        } else if (ordinal != 2) {
            if (ordinal != 3) {
                if (ordinal != 4) {
                    throw new RuntimeException();
                }
                if (!c7571tR.c()) {
                    return new TR(2);
                }
                sr = new SR(C7571tR.a(c7571tR, 0L, null, null, null, null, null, null, null, null, ur, 0L, 0L, j, j, 0L, null, 843775));
            } else {
                if (ur2 != UR.S && ur2 != UR.T) {
                    return new TR(3);
                }
                if (j2 <= 0) {
                    return new TR(4);
                }
                if (j2 <= j) {
                    return new TR(5);
                }
                sr = new SR(C7571tR.a(c7571tR, 0L, null, null, null, null, null, null, null, null, ur, j2, 0L, j, 0L, j2 == j3 ? c7571tR.s : 0L, null, 696319));
            }
        } else {
            if (!c7571tR.c()) {
                return new TR(2);
            }
            sr = new SR(C7571tR.a(c7571tR, 0L, null, null, null, null, null, null, null, null, ur, 0L, 0L, j, 0L, 0L, null, 843775));
        }
        return sr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x007a, code lost:
    
        r11 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2677Zt p(String str) {
        int i;
        char charAt;
        byte[] bArr = AbstractC2705a.a;
        int length = str.length();
        while (length > 0 && ((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
            length--;
        }
        int i2 = (int) ((length * 6) / 8);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 < length) {
                char charAt2 = str.charAt(i3);
                if ('A' <= charAt2 && charAt2 < '[') {
                    i = charAt2 - 'A';
                } else if ('a' <= charAt2 && charAt2 < '{') {
                    i = charAt2 - 'G';
                } else if ('0' <= charAt2 && charAt2 < ':') {
                    i = charAt2 + 4;
                } else if (charAt2 != '+' && charAt2 != '-') {
                    if (charAt2 != '/' && charAt2 != '_') {
                        if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != '\t') {
                            break;
                        }
                        i3++;
                    } else {
                        i = 63;
                    }
                } else {
                    i = 62;
                }
                int i7 = i | (i5 << 6);
                i4++;
                if (i4 % 4 == 0) {
                    bArr2[i6] = (byte) (i7 >> 16);
                    int i8 = i6 + 2;
                    bArr2[i6 + 1] = (byte) (i7 >> 8);
                    i6 += 3;
                    bArr2[i8] = (byte) i7;
                }
                i5 = i7;
                i3++;
            } else {
                int i9 = i4 % 4;
                if (i9 != 1) {
                    if (i9 == 2) {
                        bArr2[i6] = (byte) ((i5 << 12) >> 16);
                        i6 = 1 + i6;
                    } else if (i9 == 3) {
                        int i10 = i5 << 6;
                        int i11 = 1 + i6;
                        bArr2[i6] = (byte) (i10 >> 16);
                        i6 += 2;
                        bArr2[i11] = (byte) (i10 >> 8);
                    }
                    if (i6 != i2) {
                        bArr2 = Arrays.copyOf(bArr2, i6);
                    }
                }
            }
        }
        if (bArr2 != null) {
            return new C2677Zt(bArr2);
        }
        return null;
    }

    public static C2677Zt q(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (AbstractC9107za.b(str.charAt(i2 + 1)) + (AbstractC9107za.b(str.charAt(i2)) << 4));
        }
        return new C2677Zt(bArr);
    }

    public static void r(InterfaceC2712a10 interfaceC2712a10, int i, long j, float f, float f2, float f3, float f4, float f5, int i2) {
        long j2;
        long j3;
        float f6 = (i2 & 16) != 0 ? 1.0f : f2;
        float f7 = (i2 & 32) != 0 ? 1.0f : f3;
        float f8 = (i2 & 64) != 0 ? 0.0f : f4;
        float f9 = (i2 & 128) != 0 ? 0.0f : f5;
        C4515hD c4515hD = (C4515hD) AbstractC5266kD.a.getValue();
        if (c4515hD == null) {
            return;
        }
        if (AbstractC5266kD.d.h() == 1) {
            C4109fb c4109fb = (C4109fb) AbstractC6140ni.w(c4515hD.c, i);
            if (c4109fb == null) {
                return;
            }
            float f10 = ((0.07f * f8) + 1.0f) * f7 * f;
            long a = HO2.a((f / 2.0f) + C7891ui1.e(j), ((f * 0.95f) + C7891ui1.f(j)) - ((f8 * f) * 0.14f));
            C4526hF2 F = interfaceC2712a10.F();
            long C = F.C();
            F.t().o();
            try {
                CP cp = (CP) F.O;
                if (f9 != 0.0f) {
                    cp.A(f9, a);
                }
                long a2 = OX2.a(c4109fb.a.getWidth(), c4109fb.a.getHeight());
                long a3 = MX2.a(AbstractC4078fT0.e(C7891ui1.e(a) - (f10 / 2.0f)), AbstractC4078fT0.e(C7891ui1.f(a) - (0.95f * f10)));
                int e = AbstractC4078fT0.e(f10);
                if (e < 1) {
                    e = 1;
                }
                int e2 = AbstractC4078fT0.e(f10);
                if (e2 < 1) {
                    e2 = 1;
                }
                j3 = C;
                try {
                    InterfaceC2712a10.s(interfaceC2712a10, c4109fb, 0L, a2, a3, OX2.a(e, e2), BU2.k(f6, 0.0f, 1.0f), null, 3, 448);
                    AbstractC5894mj.r(F, j3);
                } catch (Throwable th) {
                    th = th;
                    AbstractC5894mj.r(F, j3);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j3 = C;
            }
        } else {
            C4109fb c4109fb2 = (C4109fb) AbstractC6140ni.w(c4515hD.b, i);
            if (c4109fb2 == null) {
                return;
            }
            float q = 1.716f * f * AbstractC4244g8.q(f8, 0.07f, 1.0f, f7);
            float f11 = 1.25f * q;
            long a4 = HO2.a((f / 2.0f) + C7891ui1.e(j), ((0.7f * f) + C7891ui1.f(j)) - ((f8 * f) * 0.14f));
            float e3 = C7891ui1.e(a4) - (q / 2.0f);
            float f12 = C7891ui1.f(a4) - (0.6588f * f11);
            C4526hF2 F2 = interfaceC2712a10.F();
            long C2 = F2.C();
            F2.t().o();
            try {
                CP cp2 = (CP) F2.O;
                if (f9 != 0.0f) {
                    cp2.A(f9, a4);
                }
                long a5 = OX2.a(c4109fb2.a.getWidth(), c4109fb2.a.getHeight());
                long a6 = MX2.a(AbstractC4078fT0.e(e3), AbstractC4078fT0.e(f12));
                int e4 = AbstractC4078fT0.e(q);
                if (e4 < 1) {
                    e4 = 1;
                }
                int e5 = AbstractC4078fT0.e(f11);
                long a7 = OX2.a(e4, e5 < 1 ? 1 : e5);
                float k = BU2.k(f6, 0.0f, 1.0f);
                j2 = C2;
                try {
                    InterfaceC2712a10.s(interfaceC2712a10, c4109fb2, 0L, a5, a6, a7, k, null, 3, 448);
                    AbstractC5894mj.r(F2, j2);
                } catch (Throwable th3) {
                    th = th3;
                    AbstractC5894mj.r(F2, j2);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                j2 = C2;
            }
        }
    }

    public static C2677Zt s(String str) {
        C2677Zt c2677Zt = new C2677Zt(str.getBytes(GC.a));
        c2677Zt.P = str;
        return c2677Zt;
    }

    public static C6655pl2 x() {
        return I(15.0f, 20.0f, C3370ce0.T, 0.1f);
    }

    public static C6655pl2 z() {
        return I(18.0f, 24.0f, C3370ce0.T, -0.1f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object G(W82 w82, long j, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf02, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        U82 u82;
        int i;
        long longValue;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        InterfaceC1063Kf0 interfaceC1063Kf03;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        Object l;
        W82 w822;
        InterfaceC0439Ef0 interfaceC0439Ef05;
        InterfaceC0439Ef0 interfaceC0439Ef06;
        InterfaceC1063Kf0 interfaceC1063Kf04;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        long j2;
        long j3;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        InterfaceC6400ok1 c6150nk1;
        W82 w823;
        InterfaceC1063Kf0 interfaceC1063Kf05;
        InterfaceC0543Ff0 interfaceC0543Ff04;
        boolean z;
        W82 w824 = w82;
        long j4 = j;
        try {
            if (cs instanceof U82) {
                u82 = (U82) cs;
                int i2 = u82.a0;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    u82.a0 = i2 - Integer.MIN_VALUE;
                    Object obj = u82.Y;
                    Object obj2 = EnumC7579tT.N;
                    i = u82.a0;
                    if (i != 0) {
                        LX2.c(obj);
                        longValue = ((Number) interfaceC0439Ef02.a()).longValue();
                        try {
                            l = new Long(j4);
                            u82.Q = w824;
                            interfaceC0439Ef03 = interfaceC0439Ef0;
                            try {
                                u82.R = interfaceC0439Ef03;
                                interfaceC0959Jf02 = interfaceC0959Jf0;
                                try {
                                    u82.S = interfaceC0959Jf02;
                                    interfaceC1063Kf03 = interfaceC1063Kf02;
                                } catch (Throwable th) {
                                    th = th;
                                    interfaceC1063Kf03 = interfaceC1063Kf02;
                                    interfaceC0439Ef04 = interfaceC0439Ef02;
                                    interfaceC0543Ff02 = interfaceC0543Ff0;
                                    interfaceC0543Ff02.l("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                    W82 w825 = w824;
                                    c6150nk1 = new C6150nk1("threw");
                                    w823 = w825;
                                    InterfaceC0543Ff0 interfaceC0543Ff05 = interfaceC0543Ff02;
                                    interfaceC0959Jf03 = interfaceC0959Jf02;
                                    interfaceC1063Kf05 = interfaceC1063Kf03;
                                    j2 = j4;
                                    interfaceC0543Ff04 = interfaceC0543Ff05;
                                    if (!TX2.b(c6150nk1, C5900mk1.a)) {
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC0959Jf02 = interfaceC0959Jf0;
                                interfaceC1063Kf03 = interfaceC1063Kf02;
                                interfaceC0439Ef04 = interfaceC0439Ef02;
                                interfaceC0543Ff02 = interfaceC0543Ff0;
                                interfaceC0543Ff02.l("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                W82 w8252 = w824;
                                c6150nk1 = new C6150nk1("threw");
                                w823 = w8252;
                                InterfaceC0543Ff0 interfaceC0543Ff052 = interfaceC0543Ff02;
                                interfaceC0959Jf03 = interfaceC0959Jf02;
                                interfaceC1063Kf05 = interfaceC1063Kf03;
                                j2 = j4;
                                interfaceC0543Ff04 = interfaceC0543Ff052;
                                if (!TX2.b(c6150nk1, C5900mk1.a)) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC0439Ef03 = interfaceC0439Ef0;
                        }
                        try {
                            u82.T = interfaceC1063Kf03;
                            interfaceC0439Ef04 = interfaceC0439Ef02;
                            try {
                                u82.U = interfaceC0439Ef04;
                                interfaceC0543Ff02 = interfaceC0543Ff0;
                                try {
                                    u82.V = interfaceC0543Ff02;
                                    u82.W = j4;
                                    u82.X = longValue;
                                    u82.a0 = 1;
                                    obj = interfaceC1063Kf0.i(w824, l, u82);
                                    if (obj == obj2) {
                                        return obj2;
                                    }
                                    w822 = w824;
                                    interfaceC0439Ef05 = interfaceC0439Ef03;
                                    interfaceC0439Ef06 = interfaceC0439Ef04;
                                    interfaceC1063Kf04 = interfaceC1063Kf03;
                                    interfaceC0959Jf03 = interfaceC0959Jf02;
                                    j2 = j4;
                                    j3 = longValue;
                                    interfaceC0543Ff03 = interfaceC0543Ff02;
                                } catch (Throwable th4) {
                                    th = th4;
                                    interfaceC0543Ff02.l("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                    W82 w82522 = w824;
                                    c6150nk1 = new C6150nk1("threw");
                                    w823 = w82522;
                                    InterfaceC0543Ff0 interfaceC0543Ff0522 = interfaceC0543Ff02;
                                    interfaceC0959Jf03 = interfaceC0959Jf02;
                                    interfaceC1063Kf05 = interfaceC1063Kf03;
                                    j2 = j4;
                                    interfaceC0543Ff04 = interfaceC0543Ff0522;
                                    if (!TX2.b(c6150nk1, C5900mk1.a)) {
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                interfaceC0543Ff02 = interfaceC0543Ff0;
                                interfaceC0543Ff02.l("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                W82 w825222 = w824;
                                c6150nk1 = new C6150nk1("threw");
                                w823 = w825222;
                                InterfaceC0543Ff0 interfaceC0543Ff05222 = interfaceC0543Ff02;
                                interfaceC0959Jf03 = interfaceC0959Jf02;
                                interfaceC1063Kf05 = interfaceC1063Kf03;
                                j2 = j4;
                                interfaceC0543Ff04 = interfaceC0543Ff05222;
                                if (!TX2.b(c6150nk1, C5900mk1.a)) {
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            interfaceC0439Ef04 = interfaceC0439Ef02;
                            interfaceC0543Ff02 = interfaceC0543Ff0;
                            interfaceC0543Ff02.l("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                            W82 w8252222 = w824;
                            c6150nk1 = new C6150nk1("threw");
                            w823 = w8252222;
                            InterfaceC0543Ff0 interfaceC0543Ff052222 = interfaceC0543Ff02;
                            interfaceC0959Jf03 = interfaceC0959Jf02;
                            interfaceC1063Kf05 = interfaceC1063Kf03;
                            j2 = j4;
                            interfaceC0543Ff04 = interfaceC0543Ff052222;
                            if (!TX2.b(c6150nk1, C5900mk1.a)) {
                            }
                        }
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                LX2.c(obj);
                            }
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c6150nk1 = (InterfaceC6400ok1) u82.R;
                            interfaceC0543Ff04 = (InterfaceC0543Ff0) u82.Q;
                            LX2.c(obj);
                            if (((Boolean) obj).booleanValue()) {
                                interfaceC0543Ff04.l("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                                z = false;
                                return Boolean.valueOf(z);
                            }
                            if (((C5650lk1) c6150nk1).b) {
                                interfaceC0543Ff04.l("TTS cached (hunter-ondevice) - spoke in her own voice");
                            }
                            z = true;
                            return Boolean.valueOf(z);
                        }
                        j3 = u82.X;
                        j2 = u82.W;
                        interfaceC0543Ff03 = u82.V;
                        interfaceC0439Ef06 = u82.U;
                        interfaceC1063Kf04 = u82.T;
                        interfaceC0959Jf03 = u82.S;
                        interfaceC0439Ef05 = (InterfaceC0439Ef0) u82.R;
                        w822 = (W82) u82.Q;
                        try {
                            LX2.c(obj);
                        } catch (Throwable th7) {
                            th = th7;
                            InterfaceC0959Jf0 interfaceC0959Jf04 = interfaceC0959Jf03;
                            interfaceC0543Ff02 = interfaceC0543Ff03;
                            InterfaceC1063Kf0 interfaceC1063Kf06 = interfaceC1063Kf04;
                            interfaceC0439Ef04 = interfaceC0439Ef06;
                            W82 w826 = w822;
                            interfaceC0439Ef03 = interfaceC0439Ef05;
                            longValue = j3;
                            w824 = w826;
                            j4 = j2;
                            interfaceC1063Kf03 = interfaceC1063Kf06;
                            interfaceC0959Jf02 = interfaceC0959Jf04;
                            interfaceC0543Ff02.l("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                            W82 w82522222 = w824;
                            c6150nk1 = new C6150nk1("threw");
                            w823 = w82522222;
                            InterfaceC0543Ff0 interfaceC0543Ff0522222 = interfaceC0543Ff02;
                            interfaceC0959Jf03 = interfaceC0959Jf02;
                            interfaceC1063Kf05 = interfaceC1063Kf03;
                            j2 = j4;
                            interfaceC0543Ff04 = interfaceC0543Ff0522222;
                            if (!TX2.b(c6150nk1, C5900mk1.a)) {
                            }
                        }
                    }
                    long j5 = j3;
                    c6150nk1 = (InterfaceC6400ok1) obj;
                    interfaceC0543Ff04 = interfaceC0543Ff03;
                    w823 = w822;
                    interfaceC1063Kf05 = interfaceC1063Kf04;
                    interfaceC0439Ef04 = interfaceC0439Ef06;
                    interfaceC0439Ef03 = interfaceC0439Ef05;
                    longValue = j5;
                    if (!TX2.b(c6150nk1, C5900mk1.a)) {
                        String str = w823.a;
                        Long l2 = new Long(j2);
                        u82.Q = null;
                        u82.R = null;
                        u82.S = null;
                        u82.T = null;
                        u82.U = null;
                        u82.V = null;
                        u82.a0 = 2;
                        obj = interfaceC1063Kf05.i(str, l2, u82);
                        return obj == obj2 ? obj2 : obj;
                    }
                    if (c6150nk1 instanceof C6150nk1) {
                        String str2 = w823.a;
                        Long l3 = new Long(BU2.m(j2 - (((Number) interfaceC0439Ef04.a()).longValue() - longValue), 0L, j2));
                        u82.Q = null;
                        u82.R = null;
                        u82.S = null;
                        u82.T = null;
                        u82.U = null;
                        u82.V = null;
                        u82.a0 = 3;
                        obj = interfaceC1063Kf05.i(str2, l3, u82);
                        return obj == obj2 ? obj2 : obj;
                    }
                    if (!(c6150nk1 instanceof C5650lk1)) {
                        throw new RuntimeException();
                    }
                    if (((Boolean) interfaceC0439Ef03.a()).booleanValue()) {
                        interfaceC0543Ff04.l("TTS hunter-ondevice made the line and did not play it - a live session has the speaker");
                        z = true;
                        return Boolean.valueOf(z);
                    }
                    C3495d82 c3495d82 = ((C5650lk1) c6150nk1).a;
                    u82.Q = interfaceC0543Ff04;
                    u82.R = c6150nk1;
                    u82.S = null;
                    u82.T = null;
                    u82.U = null;
                    u82.V = null;
                    u82.a0 = 4;
                    obj = interfaceC0959Jf03.j(c3495d82, u82);
                    if (obj == obj2) {
                        return obj2;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
            long j52 = j3;
            c6150nk1 = (InterfaceC6400ok1) obj;
            interfaceC0543Ff04 = interfaceC0543Ff03;
            w823 = w822;
            interfaceC1063Kf05 = interfaceC1063Kf04;
            interfaceC0439Ef04 = interfaceC0439Ef06;
            interfaceC0439Ef03 = interfaceC0439Ef05;
            longValue = j52;
            if (!TX2.b(c6150nk1, C5900mk1.a)) {
            }
        } catch (CancellationException e) {
            throw e;
        }
        u82 = new U82(this, cs);
        Object obj3 = u82.Y;
        Object obj22 = EnumC7579tT.N;
        i = u82.a0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0098 -> B:10:0x009b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object H(Context context, CS cs) {
        DB db;
        int i;
        C1310Mp0 c1310Mp0;
        int i2;
        int i3;
        if (cs instanceof DB) {
            db = (DB) cs;
            int i4 = db.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                db.V = i4 - Integer.MIN_VALUE;
                Object obj = db.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = db.V;
                if (i != 0) {
                    LX2.c(obj);
                    M92 m92 = C2748aA.u;
                    m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    if (MainActivity.l0 && TX2.b(MainActivity.o0, "carrom")) {
                        return Boolean.TRUE;
                    }
                    if (MainActivity.l0) {
                        M92 m922 = MainActivity.m0;
                        m922.getClass();
                        m922.j(null, "carrom");
                    } else {
                        try {
                            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                            intent.addFlags(805306368);
                            intent.putExtra("open_route", "carrom");
                            context.startActivity(intent);
                        } catch (Throwable unused) {
                        }
                    }
                    c1310Mp0 = c1310Mp02;
                    i2 = 30;
                    i3 = 0;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = db.S;
                    i2 = db.R;
                    c1310Mp0 = db.Q;
                    LX2.c(obj);
                    c1310Mp0.getClass();
                    if (!MainActivity.l0 && TX2.b(MainActivity.o0, "carrom")) {
                        return Boolean.TRUE;
                    }
                    i3++;
                    if (i3 < i2) {
                        db.Q = c1310Mp0;
                        db.R = i2;
                        db.S = i3;
                        db.V = 1;
                        if (AbstractC4040fJ2.d(100L, db) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1310Mp0.getClass();
                        if (!MainActivity.l0) {
                        }
                        i3++;
                        if (i3 < i2) {
                            return Boolean.FALSE;
                        }
                    }
                }
            }
        }
        db = new DB(this, cs);
        Object obj2 = db.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = db.V;
        if (i != 0) {
        }
    }

    public synchronized FT2 J(long j, long j2) {
        FT2 jb1;
        try {
            HB1 hb1 = X;
            jb1 = hb1 == null ? KB1.a : j - hb1.c > 300000 ? IB1.a : j2 <= hb1.d ? LB1.a : new JB1(hb1);
            if (!(jb1 instanceof JB1)) {
                if (jb1 instanceof IB1) {
                }
            }
            X = null;
        } catch (Throwable th) {
            throw th;
        }
        return jb1;
    }

    @Override // defpackage.InterfaceC1307Mo1
    public boolean a() {
        return false;
    }

    @Override // defpackage.InterfaceC1307Mo1
    public long c(long j, int i, C6428or1 c6428or1) {
        c6428or1.getClass();
        FQ1 fq1 = (FQ1) c6428or1.P;
        return new C7891ui1(FQ1.a(fq1, fq1.h, j, fq1.g)).a;
    }

    @Override // defpackage.InterfaceC1307Mo1
    public InterfaceC0216Cb1 d() {
        return C9113zb1.b;
    }

    @Override // defpackage.InterfaceC7368sc2
    public InterfaceC7618tc2 e(C2608Zb2 c2608Zb2) {
        return new C0539Fe0((Context) c2608Zb2.c, (String) c2608Zb2.d, (C3874ef) c2608Zb2.e, c2608Zb2.a, c2608Zb2.b);
    }

    @Override // defpackage.InterfaceC0736Hb1
    public Object f(QD1 qd1) {
        return qd1.a.a();
    }

    @Override // defpackage.InterfaceC1307Mo1
    public Object g(long j, DQ1 dq1, CS cs) {
        DQ1 dq12 = new DQ1(dq1.U, cs);
        dq12.T = j;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object u = dq12.u(c0589Fq2);
        return u == EnumC7579tT.N ? u : c0589Fq2;
    }

    @Override // defpackage.TD1
    public /* bridge */ /* synthetic */ Object get() {
        return "com.google.android.datatransport.events";
    }

    @Override // defpackage.InterfaceC2421Xh
    public void i(PW pw, int i, int[] iArr, HD0 hd0, int[] iArr2) {
        if (hd0 == HD0.N) {
            AbstractC3385ci.c(i, iArr, iArr2, false);
        } else {
            AbstractC3385ci.b(iArr, iArr2, true);
        }
    }

    @Override // defpackage.InterfaceC0152Bl1
    public void m(Exception exc) {
        C4275gF2 c4275gF2 = AbstractC1044Ka1.R;
        if (Log.isLoggable((String) c4275gF2.O, 6)) {
            c4275gF2.q("Error preloading model resource");
        }
    }

    public void n(X30 x30) {
        x30.a(DY2.class, C5337kU2.a);
        x30.a(F03.class, C4598hX2.a);
        x30.a(EY2.class, C5837mU2.a);
        x30.a(HY2.class, C6837qU2.a);
        x30.a(FY2.class, C6337oU2.a);
        x30.a(GY2.class, C7086rU2.a);
        x30.a(PX2.class, SS2.a);
        x30.a(OX2.class, PS2.a);
        x30.a(C5603lY2.class, OT2.a);
        x30.a(AbstractC6966r03.class, MW2.a);
        x30.a(NX2.class, NS2.a);
        x30.a(MX2.class, KS2.a);
        x30.a(AbstractC8106vZ2.class, JV2.a);
        x30.a(AbstractC3717e13.class, AT2.a);
        x30.a(C4602hY2.class, GT2.a);
        x30.a(AbstractC3849eY2.class, C8832yT2.a);
        x30.a(AbstractC8606xZ2.class, KV2.a);
        x30.a(AbstractC6217o03.class, JW2.a);
        x30.a(AbstractC6467p03.class, KW2.a);
        x30.a(AbstractC5967n03.class, IW2.a);
        x30.a(OY2.class, IU2.a);
        x30.a(Z03.class, SR2.a);
        x30.a(PY2.class, KU2.a);
        x30.a(HZ2.class, VV2.a);
        x30.a(KZ2.class, C2839aW2.a);
        x30.a(JZ2.class, ZV2.a);
        x30.a(IZ2.class, XV2.a);
        x30.a(TZ2.class, C7094rW2.a);
        x30.a(UZ2.class, C7344sW2.a);
        x30.a(WZ2.class, C7844uW2.a);
        x30.a(VZ2.class, C7594tW2.a);
        x30.a(KY2.class, GU2.a);
        x30.a(XZ2.class, C8094vW2.a);
        x30.a(YZ2.class, C8344wW2.a);
        x30.a(ZZ2.class, C8594xW2.a);
        x30.a(AbstractC2710a03.class, C8844yW2.a);
        x30.a(AbstractC4465h03.class, BW2.a);
        x30.a(AbstractC4214g03.class, CW2.a);
        x30.a(SZ2.class, C4594hW2.a);
        x30.a(AbstractC6603pY2.class, YT2.a);
        x30.a(QZ2.class, C6595pW2.a);
        x30.a(PZ2.class, C4845iW2.a);
        x30.a(RZ2.class, C6845qW2.a);
        x30.a(AbstractC6717q03.class, LW2.a);
        x30.a(L03.class, C6099nX2.a);
        x30.a(BX2.class, C5329kS2.a);
        x30.a(AbstractC9098zX2.class, ZR2.a);
        x30.a(AbstractC8848yX2.class, WR2.a);
        x30.a(AX2.class, C4578hS2.a);
        x30.a(DX2.class, C6579pS2.a);
        x30.a(CX2.class, C5829mS2.a);
        x30.a(EX2.class, C7078rS2.a);
        x30.a(FX2.class, C7828uS2.a);
        x30.a(GX2.class, C8328wS2.a);
        x30.a(HX2.class, C9078zS2.a);
        x30.a(IX2.class, BS2.a);
        x30.a(RP2.class, KR2.a);
        x30.a(WP2.class, PR2.a);
        x30.a(UP2.class, MR2.a);
        x30.a(AbstractC6103nY2.class, UT2.a);
        x30.a(QX2.class, US2.a);
        x30.a(PN2.class, C3316cQ2.a);
        x30.a(MN2.class, C3817eQ2.a);
        x30.a(C3348cY2.class, C7832uT2.a);
        x30.a(VN2.class, C4319gQ2.a);
        x30.a(SN2.class, C4821iQ2.a);
        x30.a(JO2.class, JQ2.a);
        x30.a(HO2.class, LQ2.a);
        x30.a(C4562hO2.class, C5571lQ2.a);
        x30.a(C3308cO2.class, C6071nQ2.a);
        x30.a(YO2.class, ZQ2.a);
        x30.a(WO2.class, C3070bR2.a);
        x30.a(AbstractC4315gP2.class, C4825iR2.a);
        x30.a(AbstractC3813eP2.class, C5074jR2.a);
        x30.a(PP2.class, GR2.a);
        x30.a(NP2.class, IR2.a);
        x30.a(AbstractC5567lP2.class, C5575lR2.a);
        x30.a(AbstractC4817iP2.class, C6075nR2.a);
        x30.a(AbstractC6817qP2.class, C6825qR2.a);
        x30.a(AbstractC6067nP2.class, C7324sR2.a);
        x30.a(T03.class, UW2.a);
        x30.a(M03.class, WS2.a);
        x30.a(Q03.class, EU2.a);
        x30.a(P03.class, CU2.a);
        x30.a(N03.class, CT2.a);
        x30.a(S03.class, OW2.a);
        x30.a(R03.class, NW2.a);
        x30.a(U03.class, VW2.a);
        x30.a(O03.class, QT2.a);
        x30.a(X03.class, C6599pX2.a);
        x30.a(W03.class, C6849qX2.a);
        x30.a(V03.class, C6349oX2.a);
        x30.a(CP0.class, XW2.a);
        x30.a(AbstractC5853mY2.class, ST2.a);
        x30.a(AbstractC6853qY2.class, C2831aU2.a);
        x30.a(AbstractC7348sX2.class, UR2.a);
        x30.a(AbstractC4853iY2.class, IT2.a);
        x30.a(AbstractC6353oY2.class, WT2.a);
        x30.a(AbstractC3599dY2.class, C8332wT2.a);
        x30.a(SX2.class, C3078bT2.a);
        x30.a(TX2.class, C3829eT2.a);
        x30.a(RX2.class, ZS2.a);
        x30.a(UX2.class, C4582hT2.a);
        x30.a(JY2.class, AU2.a);
        x30.a(IY2.class, C8836yU2.a);
        x30.a(KN2.class, ZP2.a);
        x30.a(I03.class, C5349kX2.a);
        x30.a(K03.class, C5849mX2.a);
        x30.a(J03.class, C5599lX2.a);
        x30.a(AbstractC7098rX2.class, RR2.a);
        x30.a(LX2.class, IS2.a);
        x30.a(KX2.class, GS2.a);
        x30.a(JX2.class, ES2.a);
        x30.a(AbstractC6857qZ2.class, EV2.a);
        x30.a(AbstractC7606tZ2.class, HV2.a);
        x30.a(AbstractC7356sZ2.class, GV2.a);
        x30.a(EO2.class, EQ2.a);
        x30.a(BO2.class, HQ2.a);
        x30.a(AbstractC8856yZ2.class, MV2.a);
        x30.a(DZ2.class, QV2.a);
        x30.a(AbstractC9106zZ2.class, NV2.a);
        x30.a(AZ2.class, OV2.a);
        x30.a(PO2.class, OQ2.a);
        x30.a(MO2.class, QQ2.a);
        x30.a(AbstractC8216w03.class, C3344cX2.a);
        x30.a(C8499x9.class, C3094bX2.a);
        x30.a(G03.class, C4849iX2.a);
        x30.a(H03.class, C5098jX2.a);
        x30.a(LZ2.class, C3090bW2.a);
        x30.a(OZ2.class, C4343gW2.a);
        x30.a(MZ2.class, C3591dW2.a);
        x30.a(NZ2.class, C4092fW2.a);
        x30.a(AbstractC5353kY2.class, MT2.a);
        x30.a(AbstractC3312cP2.class, C3821eR2.a);
        x30.a(AbstractC2811aP2.class, C4323gR2.a);
        x30.a(AbstractC5102jY2.class, KT2.a);
        x30.a(AbstractC4100fY2.class, ET2.a);
        x30.a(EZ2.class, RV2.a);
        x30.a(GZ2.class, UV2.a);
        x30.a(FZ2.class, SV2.a);
        x30.a(UO2.class, SQ2.a);
        x30.a(SO2.class, TQ2.a);
        x30.a(AbstractC7835uU1.class, C5841mV2.a);
        x30.a(AbstractC4606hZ2.class, C6341oV2.a);
        x30.a(AbstractC4857iZ2.class, C6591pV2.a);
        x30.a(AbstractC7062rO2.class, C8070vQ2.a);
        x30.a(AbstractC6563pO2.class, C8570xQ2.a);
        x30.a(AbstractC3853eZ2.class, C4339gV2.a);
        x30.a(AbstractC4104fZ2.class, C4841iV2.a);
        x30.a(YT1.class, C5341kV2.a);
        x30.a(AbstractC6063nO2.class, C6821qQ2.a);
        x30.a(AbstractC5313kO2.class, C7320sQ2.a);
        x30.a(AbstractC5106jZ2.class, C7090rV2.a);
        x30.a(AbstractC5357kZ2.class, C7340sV2.a);
        x30.a(AbstractC5607lZ2.class, C7590tV2.a);
        x30.a(AbstractC5857mZ2.class, C9090zV2.a);
        x30.a(AbstractC9062zO2.class, AQ2.a);
        x30.a(AbstractC8312wO2.class, CQ2.a);
        x30.a(AbstractC7716u03.class, YW2.a);
        x30.a(AbstractC7466t03.class, ZW2.a);
        x30.a(AbstractC7102rY2.class, C3332cU2.a);
        x30.a(AbstractC7602tY2.class, C4335gU2.a);
        x30.a(AbstractC7352sY2.class, C3833eU2.a);
        x30.a(AbstractC7852uY2.class, C4837iU2.a);
        x30.a(AbstractC4716i03.class, DW2.a);
        x30.a(AbstractC4965j03.class, EW2.a);
        x30.a(BP2.class, C9074zR2.a);
        x30.a(AbstractC8816yP2.class, AR2.a);
        x30.a(AbstractC8466x03.class, C3595dX2.a);
        x30.a(AbstractC2961b03.class, C9094zW2.a);
        x30.a(AbstractC3211c03.class, AW2.a);
        x30.a(AbstractC8066vP2.class, C7824uR2.a);
        x30.a(AbstractC7316sP2.class, C8574xR2.a);
        x30.a(AbstractC7966v03.class, C2843aX2.a);
        x30.a(AbstractC3603dZ2.class, OU2.a);
        x30.a(AbstractC3352cZ2.class, C3837eV2.a);
        x30.a(ZY2.class, YU2.a);
        x30.a(VY2.class, WU2.a);
        x30.a(AbstractC2851aZ2.class, C2835aV2.a);
        x30.a(AbstractC3102bZ2.class, C3336cV2.a);
        x30.a(UY2.class, UU2.a);
        x30.a(RY2.class, MU2.a);
        x30.a(TY2.class, SU2.a);
        x30.a(SY2.class, QU2.a);
        x30.a(AbstractC6357oZ2.class, CV2.a);
        x30.a(XX2.class, C6083nT2.a);
        x30.a(AbstractC6107nZ2.class, AV2.a);
        x30.a(AbstractC6607pZ2.class, DV2.a);
        x30.a(WX2.class, C5583lT2.a);
        x30.a(AbstractC3098bY2.class, C6333oT2.a);
        x30.a(AbstractC7216s03.class, WW2.a);
        x30.a(AbstractC5216k03.class, FW2.a);
        x30.a(E03.class, C4347gX2.a);
        x30.a(AbstractC5717m03.class, HW2.a);
        x30.a(AbstractC5467l03.class, GW2.a);
        x30.a(AbstractC8716y03.class, C3845eX2.a);
        x30.a(HP2.class, DR2.a);
        x30.a(EP2.class, ER2.a);
        x30.a(AbstractC8966z03.class, C4096fX2.a);
        x30.a(VX2.class, C5082jT2.a);
    }

    public synchronized C5641li0 o(Context context) {
        C5641li0 c5641li0 = C5641li0.b;
        return AS2.m(context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).getString("days", null));
    }

    public C3063bQ t(Context context) {
        C3063bQ c3063bQ = C3063bQ.f;
        if (c3063bQ == null) {
            synchronized (this) {
                c3063bQ = C3063bQ.f;
                if (c3063bQ == null) {
                    c3063bQ = new C3063bQ(context.getApplicationContext());
                    C3063bQ.f = c3063bQ;
                }
            }
        }
        return c3063bQ;
    }

    public String toString() {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#End";
            default:
                return super.toString();
        }
    }

    public N20 u(Context context) {
        N20 n20 = N20.c;
        if (n20 == null) {
            synchronized (this) {
                n20 = N20.c;
                if (n20 == null) {
                    n20 = new N20(context.getApplicationContext());
                    N20.c = n20;
                }
            }
        }
        return n20;
    }

    public C6655pl2 v() {
        return I(16.0f, 24.0f, C3370ce0.R, 0.0f);
    }

    public C6655pl2 w() {
        return I(14.0f, 20.0f, C3370ce0.R, 0.0f);
    }

    public C6655pl2 y() {
        return I(13.0f, 18.0f, C3370ce0.S, 0.0f);
    }

    public C1779Rc1(Set set) {
        this.N = 0;
        new HashMap();
        new HashMap();
        Iterator it = set.iterator();
        if (it.hasNext()) {
            AbstractC8232w42.l(it.next());
            throw null;
        }
    }
}
