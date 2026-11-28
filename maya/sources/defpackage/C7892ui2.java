package defpackage;

import android.app.DownloadManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.io.File;
import java.util.Locale;
import java.util.Set;

/* renamed from: ui2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7892ui2 {
    public static final C7892ui2 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final M92 c;
    public static final M92 d;
    public static volatile F82 e;
    public static volatile boolean f;
    public static volatile C1727Qp1 g;
    public static volatile int h;
    public static final C0021Ae2 i;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, ui2] */
    static {
        M92 b2 = AbstractC8066vP2.b(C4892ii2.b);
        c = b2;
        d = b2;
        i = new C0021Ae2(C5253k92.X);
    }

    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        long i2 = i(applicationContext);
        if (i2 > 0) {
            try {
                ((DownloadManager) applicationContext.getSystemService("download")).remove(i2);
            } catch (Throwable unused) {
            }
        }
        b(applicationContext);
        F82 f82 = e;
        if (f82 != null) {
            f82.g(null);
        }
        M92 m92 = c;
        C4642hi2 c4642hi2 = new C4642hi2(7);
        m92.getClass();
        m92.j(null, c4642hi2);
        W5.c("TERMUX get cancelled");
    }

    public static void b(Context context) {
        try {
            context.getSharedPreferences("maya_termux_get", 0).edit().remove("download_id").apply();
        } catch (Throwable unused) {
        }
    }

    public static void e(Context context, Context context2) {
        String str;
        Context applicationContext = context.getApplicationContext();
        M92 m92 = c;
        AbstractC5643li2 abstractC5643li2 = (AbstractC5643li2) m92.getValue();
        if (abstractC5643li2 instanceof C5393ki2) {
            str = ((C5393ki2) abstractC5643li2).a;
        } else if (!(abstractC5643li2 instanceof C5142ji2)) {
            return;
        } else {
            str = ((C5142ji2) abstractC5643li2).a;
        }
        boolean q = AbstractC8082vT2.q(applicationContext, Uri.parse(str), context2);
        File file = W5.a;
        W5.c("TERMUX get installer opened=" + q + " from=" + (context2 != null ? "activity" : "app"));
        Object c5142ji2 = q ? new C5142ji2(str) : new C4642hi2(6);
        m92.getClass();
        m92.j(null, c5142ji2);
    }

    public static void f(Context context) {
        C1310Mp0 c1310Mp0 = MainActivity.k0;
        if (MainActivity.l0) {
            KX2.d(b, AbstractC5315kP0.a, 0, new C6893qi2(context, null), 2);
            return;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        try {
            NotificationChannel notificationChannel = new NotificationChannel("maya_terminal_get", AbstractC8320wQ2.h(context, R.string.toolsui_term_channel, new Object[0]), 3);
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
        } catch (Throwable unused) {
        }
        PendingIntent activity = PendingIntent.getActivity(context, 63, new Intent(context, (Class<?>) MainActivity.class).putExtra("open_route", "terminal").addFlags(335544320), 201326592);
        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_terminal_get");
        c6888qh1.v.icon = R.drawable.ic_stat_maya;
        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.toolsui_term_get_install, new Object[0]));
        c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.toolsui_term_get_ready, new Object[0]));
        c6888qh1.d(16);
        c6888qh1.g = activity;
        HT2.d(context, c6888qh1, "maya_terminal_get");
        try {
            notificationManager.notify(7362, c6888qh1.b());
        } catch (Throwable unused2) {
        }
    }

    public static AbstractC5643li2 h(long j, Context context) {
        Object rk1;
        Object rk12;
        String str;
        try {
            rk1 = ((DownloadManager) context.getSystemService("download")).query(new DownloadManager.Query().setFilterById(j));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        Cursor cursor = (Cursor) rk1;
        if (cursor == null) {
            return new C4642hi2(5);
        }
        try {
            if (!cursor.moveToFirst()) {
                AbstractC5643li2 c2 = AbstractC5893mi2.c(null, 0, 0L, 0L, null);
                PZ2.s(cursor, null);
                return c2;
            }
            int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("status"));
            int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("reason"));
            long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_so_far"));
            long j3 = cursor.getLong(cursor.getColumnIndexOrThrow("total_size"));
            h = i3;
            if (i2 == 8) {
                try {
                    Uri uriForDownloadedFile = ((DownloadManager) context.getSystemService("download")).getUriForDownloadedFile(j);
                    rk12 = uriForDownloadedFile != null ? uriForDownloadedFile.toString() : null;
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                if (rk12 instanceof RK1) {
                    rk12 = null;
                }
                str = (String) rk12;
            } else {
                str = null;
            }
            Set set = AbstractC5893mi2.a;
            AbstractC5643li2 c3 = AbstractC5893mi2.c(Integer.valueOf(i2), i3, j2, j3, str);
            PZ2.s(cursor, null);
            return c3;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                PZ2.s(cursor, th3);
                throw th4;
            }
        }
    }

    public static long i(Context context) {
        Object rk1;
        try {
            rk1 = Long.valueOf(context.getSharedPreferences("maya_termux_get", 0).getLong("download_id", -1L));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1L;
        }
        return ((Number) rk1).longValue();
    }

    public static void j(Context context, Context context2) {
        Context applicationContext = context.getApplicationContext();
        M92 m92 = c;
        AbstractC5643li2 abstractC5643li2 = (AbstractC5643li2) m92.getValue();
        C4892ii2 c4892ii2 = C4892ii2.a;
        if (TX2.b(abstractC5643li2, c4892ii2) || (abstractC5643li2 instanceof C4391gi2)) {
            return;
        }
        if (TX2.b(abstractC5643li2, C4892ii2.b) || (abstractC5643li2 instanceof C4642hi2) || TX2.b(abstractC5643li2, C4892ii2.c)) {
            m92.getClass();
            m92.j(null, c4892ii2);
        }
        KX2.d(b, null, 0, new C7392si2(applicationContext, context2, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        C6143ni2 c6143ni2;
        int i2;
        Context applicationContext;
        C7892ui2 c7892ui2;
        boolean booleanValue;
        if (cs instanceof C6143ni2) {
            c6143ni2 = (C6143ni2) cs;
            int i3 = c6143ni2.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6143ni2.U = i3 - Integer.MIN_VALUE;
                Object obj = c6143ni2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c6143ni2.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    applicationContext = context.getApplicationContext();
                    g(applicationContext);
                    LV lv = AbstractC7349sY.b;
                    C6393oi2 c6393oi2 = new C6393oi2(applicationContext, null);
                    c6143ni2.Q = this;
                    c6143ni2.R = applicationContext;
                    c6143ni2.U = 1;
                    obj = KX2.h(lv, c6393oi2, c6143ni2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7892ui2 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    applicationContext = c6143ni2.R;
                    c7892ui2 = c6143ni2.Q;
                    LX2.c(obj);
                }
                booleanValue = ((Boolean) obj).booleanValue();
                M92 m92 = c;
                if (booleanValue) {
                    Object value = m92.getValue();
                    C4892ii2 c4892ii2 = C4892ii2.c;
                    if (!TX2.b(value, c4892ii2) && !TX2.b(m92.getValue(), C4892ii2.b)) {
                        W5.c("TERMUX get installed (seen by the package manager)");
                    }
                    m92.getClass();
                    m92.j(null, c4892ii2);
                    c7892ui2.getClass();
                    b(applicationContext);
                }
                return m92.getValue();
            }
        }
        c6143ni2 = new C6143ni2(this, cs);
        Object obj2 = c6143ni2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c6143ni2.U;
        if (i2 != 0) {
        }
        booleanValue = ((Boolean) obj2).booleanValue();
        M92 m922 = c;
        if (booleanValue) {
        }
        return m922.getValue();
    }

    public final void d(Context context, C3889ei2 c3889ei2, C1727Qp1 c1727Qp1) {
        Object rk1;
        try {
            DownloadManager.Request notificationVisibility = new DownloadManager.Request(Uri.parse((String) c1727Qp1.O)).setTitle("Termux.apk").setMimeType("application/vnd.android.package-archive").setNotificationVisibility(1);
            if (c1727Qp1.N == EnumC4140fi2.N) {
                notificationVisibility.addRequestHeader("Accept", "application/octet-stream");
            }
            if (Build.VERSION.SDK_INT >= 29) {
                notificationVisibility.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "Termux.apk");
            } else {
                notificationVisibility.setDestinationInExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS, "Termux.apk");
            }
            rk1 = Long.valueOf(((DownloadManager) context.getSystemService("download")).enqueue(notificationVisibility));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Long l = (Long) (rk1 instanceof RK1 ? null : rk1);
        if (l == null || l.longValue() <= 0) {
            File file = W5.a;
            Throwable a2 = SK1.a(rk1);
            YK1.d("TERMUX get enqueue failed: ", a2 != null ? a2.getClass().getSimpleName() : null);
            g = null;
            M92 m92 = c;
            C4642hi2 c4642hi2 = new C4642hi2(5);
            m92.getClass();
            m92.j(null, c4642hi2);
            return;
        }
        try {
            context.getSharedPreferences("maya_termux_get", 0).edit().putLong("download_id", l.longValue()).apply();
        } catch (Throwable unused) {
        }
        g = new C1727Qp1(c3889ei2, c1727Qp1.N);
        File file2 = W5.a;
        W5.c("TERMUX get download started size=" + c3889ei2.b + " route=" + ((EnumC4140fi2) c1727Qp1.N).name().toLowerCase(Locale.ROOT));
        M92 m922 = c;
        C4391gi2 c4391gi2 = new C4391gi2(0L, c3889ei2.b);
        m922.getClass();
        m922.j(null, c4391gi2);
        k(l.longValue(), context);
    }

    public final synchronized void g(Context context) {
        try {
            if (f) {
                return;
            }
            f = true;
            long i2 = i(context);
            if (i2 <= 0) {
                return;
            }
            AbstractC5643li2 h2 = h(i2, context);
            if (h2 instanceof C4391gi2) {
                M92 m92 = c;
                m92.getClass();
                m92.j(null, h2);
                k(i2, context);
            } else if (h2 instanceof C5393ki2) {
                M92 m922 = c;
                m922.getClass();
                m922.j(null, h2);
            } else {
                b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(long j, Context context) {
        F82 f82 = e;
        if (f82 != null) {
            f82.g(null);
        }
        e = KX2.d(b, null, 0, new C7642ti2(context, j, null), 3);
    }
}
