package com.getmaya.android.social;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.ui.UnlockActivity;
import defpackage.A52;
import defpackage.AS;
import defpackage.AbstractC1326Mt0;
import defpackage.AbstractC1564Pa2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC5565lP0;
import defpackage.AbstractC5784mH1;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC6588pV;
import defpackage.AbstractC6966r03;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC7990v62;
import defpackage.AbstractC8320wQ2;
import defpackage.AbstractC8486x52;
import defpackage.C0589Fq2;
import defpackage.C0900Iq1;
import defpackage.C1222Lt0;
import defpackage.C1642Pu0;
import defpackage.C1742Qt0;
import defpackage.C1850Ru0;
import defpackage.C2735a62;
import defpackage.C3180bt0;
import defpackage.C3487d62;
import defpackage.C3707e;
import defpackage.C3737e62;
import defpackage.C4239g62;
import defpackage.C5435kt0;
import defpackage.C5491l62;
import defpackage.C6216o02;
import defpackage.C6510pB1;
import defpackage.C6534pH1;
import defpackage.C6888qh1;
import defpackage.C7490t62;
import defpackage.C8736y52;
import defpackage.C8986z52;
import defpackage.C9114zb2;
import defpackage.CP0;
import defpackage.CS;
import defpackage.E52;
import defpackage.E62;
import defpackage.EnumC7197rw1;
import defpackage.EnumC7579tT;
import defpackage.EnumC8236w52;
import defpackage.F52;
import defpackage.G52;
import defpackage.H52;
import defpackage.HT2;
import defpackage.IB0;
import defpackage.IW1;
import defpackage.KX2;
import defpackage.LX2;
import defpackage.RK1;
import defpackage.SK;
import defpackage.UG;
import defpackage.W5;
import defpackage.WZ2;
import defpackage.Y52;
import defpackage.YK1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/social/SocialAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "w52", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SocialAlarmReceiver extends BroadcastReceiver {
    public static final AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    /* JADX WARN: Removed duplicated region for block: B:13:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(SocialAlarmReceiver socialAlarmReceiver, Context context, C3737e62 c3737e62, Uri uri, int i, String str, String str2, String str3, int i2, CS cs) {
        C8986z52 c8986z52;
        int i3;
        Object rk1;
        Uri uri2;
        C5491l62 c5491l62;
        int i4;
        Object obj;
        SocialAlarmReceiver socialAlarmReceiver2;
        Context context2;
        String str4;
        String str5;
        EnumC8236w52 enumC8236w52;
        Context context3;
        SocialAlarmReceiver socialAlarmReceiver3;
        AbstractC7990v62 abstractC7990v62;
        String str6 = str2;
        socialAlarmReceiver.getClass();
        if (cs instanceof C8986z52) {
            c8986z52 = (C8986z52) cs;
            int i5 = c8986z52.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c8986z52.a0 = i5 - Integer.MIN_VALUE;
                Object obj2 = c8986z52.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i3 = c8986z52.a0;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i3 != 0) {
                    LX2.c(obj2);
                    if (!c3737e62.a.getBoolean("daily_auto", false)) {
                        f(i2, context, str6, str3);
                        return c0589Fq2;
                    }
                    try {
                        String string = c3737e62.a.getString("default_platform", "INSTAGRAM");
                        if (string == null) {
                            string = "";
                        }
                        rk1 = EnumC7197rw1.valueOf(string);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj3 = EnumC7197rw1.Q;
                    if (rk1 instanceof RK1) {
                        rk1 = obj3;
                    }
                    List list = C5491l62.j;
                    C5491l62 j = CP0.j((EnumC7197rw1) rk1, i);
                    c8986z52.Q = socialAlarmReceiver;
                    c8986z52.R = context;
                    uri2 = uri;
                    c8986z52.S = uri2;
                    c8986z52.T = str;
                    c8986z52.U = str6;
                    c8986z52.V = str3;
                    c8986z52.W = j;
                    c8986z52.X = i2;
                    c8986z52.a0 = 1;
                    Enum d = socialAlarmReceiver.d(context, c8986z52);
                    if (d == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5491l62 = j;
                    i4 = i2;
                    obj = d;
                    socialAlarmReceiver2 = socialAlarmReceiver;
                    context2 = context;
                    str4 = str3;
                    str5 = str;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i4 = c8986z52.X;
                        c5491l62 = (C5491l62) c8986z52.U;
                        str4 = c8986z52.T;
                        str6 = (String) c8986z52.S;
                        context3 = c8986z52.R;
                        socialAlarmReceiver3 = c8986z52.Q;
                        LX2.c(obj2);
                        abstractC7990v62 = (AbstractC7990v62) obj2;
                        File file = W5.a;
                        IB0.l("SOCIAL auto-post ", c5491l62.a(), " -> ", AbstractC5784mH1.a(abstractC7990v62.getClass()).b());
                        if (abstractC7990v62 instanceof C7490t62) {
                            String h = AbstractC8320wQ2.h(context3, R.string.system_social_not_posted, str4);
                            socialAlarmReceiver3.getClass();
                            f(i4, context3, str6, h);
                        } else {
                            String h2 = AbstractC8320wQ2.h(context3, R.string.system_social_posted, c5491l62.a());
                            socialAlarmReceiver3.getClass();
                            f(i4, context3, h2, str4);
                        }
                        return c0589Fq2;
                    }
                    i4 = c8986z52.X;
                    c5491l62 = c8986z52.W;
                    str4 = c8986z52.V;
                    str6 = (String) c8986z52.U;
                    str5 = c8986z52.T;
                    Uri uri3 = (Uri) c8986z52.S;
                    context2 = c8986z52.R;
                    socialAlarmReceiver2 = c8986z52.Q;
                    LX2.c(obj2);
                    uri2 = uri3;
                    obj = obj2;
                }
                enumC8236w52 = (EnumC8236w52) obj;
                if ((enumC8236w52 != null ? -1 : AbstractC8486x52.a[enumC8236w52.ordinal()]) == -1) {
                    File file2 = W5.a;
                    YK1.d("SOCIAL auto-post blocked: ", enumC8236w52.N);
                    String h3 = AbstractC8320wQ2.h(context2, R.string.system_social_post_it_yourself, str4, AbstractC8320wQ2.h(context2, enumC8236w52.O, new Object[0]));
                    socialAlarmReceiver2.getClass();
                    f(i4, context2, str6, h3);
                    return c0589Fq2;
                }
                E62 e62 = new E62(context2);
                c8986z52.Q = socialAlarmReceiver2;
                c8986z52.R = context2;
                c8986z52.S = str6;
                c8986z52.T = str4;
                c8986z52.U = c5491l62;
                c8986z52.V = null;
                c8986z52.W = null;
                c8986z52.X = i4;
                c8986z52.a0 = 2;
                obj2 = E62.e(e62, uri2, c5491l62, str5, c8986z52, 8);
                if (obj2 == enumC7579tT) {
                    return enumC7579tT;
                }
                context3 = context2;
                socialAlarmReceiver3 = socialAlarmReceiver2;
                abstractC7990v62 = (AbstractC7990v62) obj2;
                File file3 = W5.a;
                IB0.l("SOCIAL auto-post ", c5491l62.a(), " -> ", AbstractC5784mH1.a(abstractC7990v62.getClass()).b());
                if (abstractC7990v62 instanceof C7490t62) {
                }
                return c0589Fq2;
            }
        }
        c8986z52 = new C8986z52(socialAlarmReceiver, cs);
        Object obj22 = c8986z52.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i3 = c8986z52.a0;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i3 != 0) {
        }
        enumC8236w52 = (EnumC8236w52) obj;
        if ((enumC8236w52 != null ? -1 : AbstractC8486x52.a[enumC8236w52.ordinal()]) == -1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(SocialAlarmReceiver socialAlarmReceiver, Context context, C3737e62 c3737e62, C3487d62 c3487d62, CS cs) {
        G52 g52;
        int i;
        C3737e62 c3737e622;
        Uri uri;
        SocialAlarmReceiver socialAlarmReceiver2;
        Context context2;
        C5491l62 c5491l62;
        String str;
        Uri uri2;
        EnumC8236w52 enumC8236w52;
        Context context3;
        SocialAlarmReceiver socialAlarmReceiver3;
        AbstractC7990v62 abstractC7990v62;
        SocialAlarmReceiver socialAlarmReceiver4 = socialAlarmReceiver;
        Context context4 = context;
        C3487d62 c3487d622 = c3487d62;
        socialAlarmReceiver.getClass();
        if (cs instanceof G52) {
            g52 = (G52) cs;
            int i2 = g52.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g52.Y = i2 - Integer.MIN_VALUE;
                G52 g522 = g52;
                Object obj = g522.W;
                Object obj2 = EnumC7579tT.N;
                i = g522.Y;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!AbstractC2396Xa2.p(c3487d622.e)) {
                        uri = Uri.parse(c3487d622.e);
                        c3737e622 = c3737e62;
                    } else {
                        String str2 = c3487d622.f;
                        if (!AbstractC2396Xa2.p(str2)) {
                            g522.Q = socialAlarmReceiver4;
                            g522.R = context4;
                            c3737e622 = c3737e62;
                            g522.S = c3737e622;
                            g522.T = c3487d622;
                            g522.Y = 1;
                            obj = socialAlarmReceiver4.e(g522, context4, str2);
                            if (obj == obj2) {
                                return obj2;
                            }
                        } else {
                            c3737e622 = c3737e62;
                            uri = null;
                        }
                    }
                    if (uri == null) {
                        File file = W5.a;
                        W5.c("SOCIAL queued post " + c3487d622.a + ": no image");
                    } else {
                        C1850Ru0 c1850Ru0 = C1850Ru0.a;
                        String uri3 = uri.toString();
                        String str3 = c3487d622.f;
                        if (AbstractC2396Xa2.p(str3)) {
                            str3 = "scheduled post";
                        }
                        c1850Ru0.b(uri3, str3, C1642Pu0.b);
                        EnumC7197rw1.P.getClass();
                        EnumC7197rw1 enumC7197rw1 = (EnumC7197rw1) SK.M(C3180bt0.s(c3487d622.c));
                        if (enumC7197rw1 == null) {
                            enumC7197rw1 = EnumC7197rw1.Q;
                        }
                        String lowerCase = c3487d622.d.toLowerCase(Locale.ROOT);
                        int i3 = (AbstractC1564Pa2.x(lowerCase, "story", false) || AbstractC1564Pa2.x(lowerCase, "stories", false) || AbstractC1564Pa2.x(lowerCase, "status", false)) ? 1 : 2;
                        List list = C5491l62.j;
                        C5491l62 j = CP0.j(enumC7197rw1, i3);
                        String h = AbstractC8320wQ2.h(context4, R.string.system_social_scheduled_ready, new Object[0]);
                        if (c3737e622.a.getBoolean("daily_auto", false)) {
                            g522.Q = socialAlarmReceiver4;
                            g522.R = context4;
                            g522.S = c3487d622;
                            g522.T = uri;
                            g522.U = j;
                            g522.V = h;
                            g522.Y = 2;
                            Object d = socialAlarmReceiver4.d(context4, g522);
                            if (d == obj2) {
                                return obj2;
                            }
                            socialAlarmReceiver2 = socialAlarmReceiver4;
                            context2 = context4;
                            c5491l62 = j;
                            str = h;
                            uri2 = uri;
                            obj = d;
                            enumC8236w52 = (EnumC8236w52) obj;
                            if (enumC8236w52 == null) {
                            }
                        } else {
                            String h2 = AbstractC8320wQ2.h(context4, R.string.system_social_scheduled_open, j.a());
                            socialAlarmReceiver4.getClass();
                            f(90202, context4, h, h2);
                        }
                    }
                    return c0589Fq2;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) g522.U;
                        c5491l62 = (C5491l62) g522.T;
                        c3487d622 = (C3487d62) g522.S;
                        context3 = g522.R;
                        socialAlarmReceiver3 = g522.Q;
                        LX2.c(obj);
                        abstractC7990v62 = (AbstractC7990v62) obj;
                        File file2 = W5.a;
                        IB0.l("SOCIAL scheduled ", c5491l62.a(), " -> ", AbstractC5784mH1.a(abstractC7990v62.getClass()).b());
                        if (abstractC7990v62 instanceof C7490t62) {
                            String h3 = AbstractC8320wQ2.h(context3, R.string.system_social_not_posted, c5491l62.a());
                            socialAlarmReceiver3.getClass();
                            f(90202, context3, str, h3);
                        } else {
                            String h4 = AbstractC8320wQ2.h(context3, R.string.system_social_posted, c5491l62.a());
                            String p0 = AbstractC1564Pa2.p0(80, c3487d622.g);
                            socialAlarmReceiver3.getClass();
                            f(90202, context3, h4, p0);
                        }
                        return c0589Fq2;
                    }
                    str = g522.V;
                    c5491l62 = (C5491l62) g522.U;
                    Uri uri4 = (Uri) g522.T;
                    C3487d62 c3487d623 = (C3487d62) g522.S;
                    Context context5 = g522.R;
                    SocialAlarmReceiver socialAlarmReceiver5 = g522.Q;
                    LX2.c(obj);
                    context2 = context5;
                    socialAlarmReceiver2 = socialAlarmReceiver5;
                    uri2 = uri4;
                    c3487d622 = c3487d623;
                    enumC8236w52 = (EnumC8236w52) obj;
                    if (enumC8236w52 == null) {
                        String h5 = AbstractC8320wQ2.h(context2, R.string.system_social_scheduled_blocked, c5491l62.a(), AbstractC8320wQ2.h(context2, enumC8236w52.O, new Object[0]));
                        socialAlarmReceiver2.getClass();
                        f(90202, context2, str, h5);
                        return c0589Fq2;
                    }
                    E62 e62 = new E62(context2);
                    String str4 = c3487d622.g;
                    g522.Q = socialAlarmReceiver2;
                    g522.R = context2;
                    g522.S = c3487d622;
                    g522.T = c5491l62;
                    g522.U = str;
                    g522.V = null;
                    g522.Y = 3;
                    obj = E62.e(e62, uri2, c5491l62, str4, g522, 8);
                    if (obj == obj2) {
                        return obj2;
                    }
                    context3 = context2;
                    socialAlarmReceiver3 = socialAlarmReceiver2;
                    abstractC7990v62 = (AbstractC7990v62) obj;
                    File file22 = W5.a;
                    IB0.l("SOCIAL scheduled ", c5491l62.a(), " -> ", AbstractC5784mH1.a(abstractC7990v62.getClass()).b());
                    if (abstractC7990v62 instanceof C7490t62) {
                    }
                    return c0589Fq2;
                }
                C3487d62 c3487d624 = (C3487d62) g522.T;
                C3737e62 c3737e623 = (C3737e62) g522.S;
                Context context6 = g522.R;
                SocialAlarmReceiver socialAlarmReceiver6 = g522.Q;
                LX2.c(obj);
                c3487d622 = c3487d624;
                socialAlarmReceiver4 = socialAlarmReceiver6;
                c3737e622 = c3737e623;
                context4 = context6;
                uri = (Uri) obj;
                if (uri == null) {
                }
                return c0589Fq2;
            }
        }
        g52 = new G52(socialAlarmReceiver4, cs);
        G52 g5222 = g52;
        Object obj3 = g5222.W;
        Object obj22 = EnumC7579tT.N;
        i = g5222.Y;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        uri = (Uri) obj3;
        if (uri == null) {
        }
        return c0589Fq22;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(SocialAlarmReceiver socialAlarmReceiver, Context context, Y52 y52, CS cs) {
        H52 h52;
        int i;
        String str;
        socialAlarmReceiver.getClass();
        if (cs instanceof H52) {
            h52 = (H52) cs;
            int i2 = h52.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h52.S = i2 - Integer.MIN_VALUE;
                Object obj = h52.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = h52.S;
                if (i != 0) {
                    LX2.c(obj);
                    IW1 d = IW1.g.d(context);
                    C9114zb2 c9114zb2 = new C9114zb2(d.g(), d.e());
                    String a2 = C2735a62.a(y52);
                    h52.S = 1;
                    obj = C9114zb2.q(c9114zb2, "You write short original motivational lines. Output ONLY the line.", a2, h52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                str = (String) obj;
                if (str != null) {
                    return null;
                }
                String p0 = AbstractC1564Pa2.p0(140, AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"'));
                if (!AbstractC2396Xa2.p(p0)) {
                    return p0;
                }
                return null;
            }
        }
        h52 = new H52(socialAlarmReceiver, cs);
        Object obj2 = h52.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = h52.S;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
    }

    public static void f(int i, Context context, String str, String str2) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_social", AbstractC8320wQ2.h(context, R.string.system_channel_social, new Object[0]), 3));
        PendingIntent activity = PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).addFlags(335544320), 201326592);
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_social");
        c6888qh1.v.icon = android.R.drawable.ic_menu_gallery;
        c6888qh1.e = C6888qh1.c(str);
        c6888qh1.f = C6888qh1.c(str2);
        C6510pB1 c6510pB1 = new C6510pB1(12);
        c6510pB1.P = C6888qh1.c(str2);
        c6888qh1.e(c6510pB1);
        c6888qh1.d(16);
        c6888qh1.g = activity;
        HT2.d(context, c6888qh1, "maya_social");
        notificationManager.notify(i, c6888qh1.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum d(Context context, CS cs) {
        C8736y52 c8736y52;
        Object obj;
        int i;
        if (cs instanceof C8736y52) {
            c8736y52 = (C8736y52) cs;
            int i2 = c8736y52.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8736y52.T = i2 - Integer.MIN_VALUE;
                obj = c8736y52.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8736y52.T;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c8736y52.Q = context;
                    c8736y52.T = 1;
                    obj = C3707e.a.a(2500L, c8736y52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                            return EnumC8236w52.R;
                        }
                        return null;
                    }
                    context = c8736y52.Q;
                    LX2.c(obj);
                }
                if (obj != null) {
                    return EnumC8236w52.P;
                }
                if (WZ2.a(context)) {
                    return null;
                }
                if (WZ2.e(context) && !C0900Iq1.a.b(context)) {
                    return EnumC8236w52.Q;
                }
                C5435kt0 c5435kt0 = UnlockActivity.O;
                c8736y52.Q = null;
                c8736y52.T = 2;
                obj = UnlockActivity.O.t(context, true, null, c8736y52);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                if (((Boolean) obj).booleanValue()) {
                }
            }
        }
        c8736y52 = new C8736y52(this, cs);
        obj = c8736y52.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8736y52.T;
        if (i != 0) {
        }
        if (obj != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Comparable e(CS cs, Context context, String str) {
        A52 a52;
        int i;
        AbstractC1326Mt0 abstractC1326Mt0;
        String W;
        if (cs instanceof A52) {
            a52 = (A52) cs;
            int i2 = a52.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a52.U = i2 - Integer.MIN_VALUE;
                Object obj = a52.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = a52.U;
                if (i != 0) {
                    LX2.c(obj);
                    IW1 d = IW1.g.d(context);
                    C1742Qt0 c1742Qt0 = new C1742Qt0(context, d.d(), d.g());
                    C6216o02 c6216o02 = C1642Pu0.b;
                    a52.Q = context;
                    a52.R = str;
                    a52.U = 1;
                    obj = C1742Qt0.i(c1742Qt0, str, c6216o02, a52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = a52.R;
                    context = a52.Q;
                    LX2.c(obj);
                }
                abstractC1326Mt0 = (AbstractC1326Mt0) obj;
                if ((abstractC1326Mt0 instanceof C1222Lt0) || (W = UG.W(context, str, ((C1222Lt0) abstractC1326Mt0).a, null)) == null || !AbstractC2396Xa2.u(W, "content://", false)) {
                    return null;
                }
                return Uri.parse(W);
            }
        }
        a52 = new A52(this, cs);
        Object obj2 = a52.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = a52.U;
        if (i != 0) {
        }
        abstractC1326Mt0 = (AbstractC1326Mt0) obj2;
        if (abstractC1326Mt0 instanceof C1222Lt0) {
            return null;
        }
        return Uri.parse(W);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        C3737e62 s = C3737e62.b.s(applicationContext);
        AbstractC6966r03.a(applicationContext);
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            AS as = a;
            if (hashCode != -1761462317) {
                if (hashCode == -348674314 && action.equals("com.getmaya.android.social.DAILY_STORY")) {
                    SharedPreferences sharedPreferences = s.a;
                    if (sharedPreferences.getBoolean("daily_on", false)) {
                        int a2 = C4239g62.a();
                        if (sharedPreferences.getInt("daily_last_day", -1) == a2) {
                            W5.c("SOCIAL daily already done today");
                            return;
                        } else {
                            sharedPreferences.edit().putInt("daily_last_day", a2).apply();
                            KX2.d(as, null, 0, new E52(this, applicationContext, s, a2, null), 3);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (action.equals("com.getmaya.android.social.QUEUED_POST")) {
                long currentTimeMillis = System.currentTimeMillis();
                List b = s.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : b) {
                    if (((C3487d62) obj).b <= currentTimeMillis) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C3487d62 c3487d62 = (C3487d62) it.next();
                    s.c(c3487d62.a);
                    C6534pH1 c6534pH1 = C4239g62.a;
                    if (currentTimeMillis - c3487d62.b > 10800000) {
                        File file = W5.a;
                        W5.c("SOCIAL queued post " + c3487d62.a + " dropped as stale");
                    } else {
                        KX2.d(as, null, 0, new F52(this, applicationContext, s, c3487d62, null), 3);
                    }
                }
                AbstractC6966r03.a(applicationContext);
            }
        }
    }
}
