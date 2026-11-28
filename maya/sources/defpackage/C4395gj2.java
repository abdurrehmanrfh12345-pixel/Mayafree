package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.getmaya.android.termux.TermuxResultReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: gj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4395gj2 {
    public static final C4395gj2 a = new Object();
    public static final AtomicInteger b = new AtomicInteger(1000);
    public static final long c = System.currentTimeMillis();
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final LinkedHashMap e = new LinkedHashMap();

    public static Integer c(C0973Ji2 c0973Ji2) {
        Bundle bundle;
        C0869Ii2 c0869Ii2 = c0973Ji2.g;
        if (c0869Ii2 == null || (bundle = c0869Ii2.a) == null) {
            return null;
        }
        int i = bundle.getInt("err", -1);
        if (i == -1 || i == 0) {
            return Integer.valueOf(bundle.getInt("exitCode", -1));
        }
        return null;
    }

    public static void e(C0973Ji2 c0973Ji2) {
        LinkedHashMap linkedHashMap = d;
        synchronized (linkedHashMap) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0062, code lost:
    
        if (r1 != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC2220Vi2 f(Context context, Intent intent) {
        Object rk1;
        int i;
        int C;
        Object rk12;
        String str;
        String concat;
        try {
            rk1 = context.startService(intent);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a2 = SK1.a(rk1);
        if (a2 == null) {
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            if (rk1 != null) {
                return null;
            }
            W5.c("TERMUX start failed: no RunCommandService in the installed Termux");
            return new C1804Ri2("the installed Termux has no RunCommandService");
        }
        String message = a2.getMessage();
        if (message == null) {
            message = "";
        }
        File file = W5.a;
        W5.c("TERMUX start failed: ".concat(message));
        boolean z = a2 instanceof SecurityException;
        boolean z2 = a2 instanceof IllegalStateException;
        if (!AbstractC1564Pa2.x(message, "without permission", true)) {
            if (!AbstractC1564Pa2.x(message, "app is in background", true)) {
                i = 3;
                if (!AbstractC1564Pa2.x(message, "Unable to start service", true)) {
                    if (!z) {
                    }
                }
                C = AbstractC8195vw.C(i);
                if (C == 0) {
                    return C1284Mi2.a;
                }
                if (C != 1) {
                    if (C == 2) {
                        return new C1804Ri2(AbstractC1564Pa2.p0(200, message));
                    }
                    throw new RuntimeException();
                }
                try {
                    rk12 = context.startForegroundService(intent);
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                boolean z3 = ((ComponentName) (rk12 instanceof RK1 ? null : rk12)) != null;
                if (z3) {
                    concat = "ok";
                } else {
                    Throwable a3 = SK1.a(rk12);
                    if (a3 == null || (str = a3.getMessage()) == null) {
                        str = "Android took it and named no service";
                    }
                    concat = "failed: ".concat(str);
                }
                File file2 = W5.a;
                YK1.d("TERMUX start retry foreground -> ", concat);
                return z3 ? null : C1492Oi2.a;
            }
            i = 2;
            C = AbstractC8195vw.C(i);
            if (C == 0) {
            }
        }
        i = 1;
        C = AbstractC8195vw.C(i);
        if (C == 0) {
        }
    }

    public static boolean g(C0973Ji2 c0973Ji2) {
        boolean z;
        LinkedHashMap linkedHashMap = d;
        synchronized (linkedHashMap) {
            z = linkedHashMap.get(Integer.valueOf(c0973Ji2.a)) == c0973Ji2;
        }
        return z;
    }

    public static WJ2 h(Context context, String str, String str2, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        AbstractC2220Vi2 l = l(context);
        if (l != null) {
            return new C2428Xi2(l);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = d;
        synchronized (linkedHashMap) {
            try {
                m(elapsedRealtime);
                if (str2.length() > 0) {
                    Object obj = null;
                    for (Object obj2 : linkedHashMap.values()) {
                        if (TX2.b(((C0973Ji2) obj2).c, str2)) {
                            obj = obj2;
                        }
                    }
                    C0973Ji2 c0973Ji2 = (C0973Ji2) obj;
                    if (c0973Ji2 != null) {
                        if (c0973Ji2.e.d0() && !z) {
                            d.remove(Integer.valueOf(c0973Ji2.a));
                        }
                        return new C2324Wi2(c0973Ji2, true);
                    }
                }
                int incrementAndGet = b.incrementAndGet();
                long j = c;
                if (j < 0) {
                    j = -(j + 1);
                }
                String str3 = Long.toString(j, 36) + "x" + (incrementAndGet < 0 ? -(incrementAndGet + 1) : incrementAndGet);
                C0973Ji2 c0973Ji22 = new C0973Ji2(incrementAndGet, elapsedRealtime, str3, str2);
                Integer valueOf = Integer.valueOf(incrementAndGet);
                LinkedHashMap linkedHashMap2 = d;
                linkedHashMap2.put(valueOf, c0973Ji22);
                String str4 = (String) interfaceC0543Ff0.l(str3);
                Intent intent = new Intent("com.termux.RUN_COMMAND");
                intent.setClassName("com.termux", "com.termux.app.RunCommandService");
                intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
                intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", str4});
                intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", str);
                intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
                intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Maya");
                intent.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", o(context, incrementAndGet));
                AbstractC2220Vi2 f = f(context, intent);
                if (f == null) {
                    return new C2324Wi2(c0973Ji22, false);
                }
                linkedHashMap2.remove(Integer.valueOf(incrementAndGet));
                return new C2428Xi2(f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ WJ2 i(C4395gj2 c4395gj2, Context context, String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        c4395gj2.getClass();
        return h(context, str, str2, true, interfaceC0543Ff0);
    }

    public static C0973Ji2 j(Context context, String str) {
        LinkedHashMap linkedHashMap;
        Object rk1;
        if (l(context) != null) {
            return null;
        }
        int incrementAndGet = b.incrementAndGet();
        C0973Ji2 c0973Ji2 = new C0973Ji2(incrementAndGet, SystemClock.elapsedRealtime(), "", "");
        synchronized (e) {
            while (true) {
                try {
                    linkedHashMap = e;
                    if (linkedHashMap.size() < 24) {
                        break;
                    }
                    linkedHashMap.remove(SK.J(linkedHashMap.keySet()));
                } catch (Throwable th) {
                    throw th;
                }
            }
            linkedHashMap.put(Integer.valueOf(incrementAndGet), c0973Ji2);
        }
        Intent intent = new Intent("com.termux.RUN_COMMAND");
        intent.setClassName("com.termux", "com.termux.app.RunCommandService");
        intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
        intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-c", str});
        intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
        intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
        intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Maya");
        intent.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", o(context, incrementAndGet));
        try {
            rk1 = context.startService(intent);
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        if (rk1 != null) {
            return c0973Ji2;
        }
        LinkedHashMap linkedHashMap2 = e;
        synchronized (linkedHashMap2) {
        }
        return null;
    }

    public static boolean k(Context context) {
        Object rk1;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.termux");
        if (launchIntentForPackage == null) {
            return false;
        }
        launchIntentForPackage.addFlags(268435456);
        try {
            context.startActivity(launchIntentForPackage);
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static AbstractC2220Vi2 l(Context context) {
        Object rk1;
        try {
            context.getPackageManager().getPackageInfo("com.termux", 0);
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        if (!((Boolean) rk1).booleanValue()) {
            return C1388Ni2.a;
        }
        if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
            return null;
        }
        return C1284Mi2.a;
    }

    public static void m(long j) {
        Object obj;
        Iterator it = d.values().iterator();
        while (it.hasNext()) {
            C0973Ji2 c0973Ji2 = (C0973Ji2) it.next();
            if (c0973Ji2.e.d0() && j - c0973Ji2.f > 600000) {
                it.remove();
            }
        }
        while (true) {
            LinkedHashMap linkedHashMap = d;
            if (linkedHashMap.size() < 16) {
                return;
            }
            Iterator it2 = linkedHashMap.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it2.next();
                    if (((C0973Ji2) obj).e.d0()) {
                        break;
                    }
                }
            }
            C0973Ji2 c0973Ji22 = (C0973Ji2) obj;
            if (c0973Ji22 == null) {
                c0973Ji22 = (C0973Ji2) SK.J(d.values());
            }
            d.remove(Integer.valueOf(c0973Ji22.a));
        }
    }

    public static AbstractC2220Vi2 n(Bundle bundle) {
        int i = bundle.getInt("err", -1);
        String string = bundle.getString("errmsg");
        if (string == null) {
            string = "";
        }
        if (i != -1 && i != 0) {
            return AbstractC1564Pa2.x(string, "allow-external-apps", true) ? C1077Ki2.a : new C1700Qi2(i, string);
        }
        String string2 = bundle.getString("stdout");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString("stderr");
        String str = string3 != null ? string3 : "";
        String string4 = bundle.getString("stdout_original_length");
        Integer k = string4 != null ? AbstractC2292Wa2.k(10, string4) : null;
        return new C1596Pi2(bundle.getInt("exitCode", -1), string2, str, k != null && k.intValue() > string2.length());
    }

    public static PendingIntent o(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) TermuxResultReceiver.class);
        intent.setAction("com.getmaya.android.TERMUX_RESULT");
        intent.putExtra("maya_exec_id", i);
        return PendingIntent.getBroadcast(context, i, intent, (Build.VERSION.SDK_INT >= 31 ? 33554432 : 0) | 134217728);
    }

    public static /* synthetic */ Object r(C4395gj2 c4395gj2, Context context, String str, int i, C8642xi2 c8642xi2, boolean z, String str2, DS ds, int i2) {
        return c4395gj2.q(context, str, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? null : c8642xi2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : str2, ds);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C0973Ji2 c0973Ji2, long j, CS cs) {
        C2532Yi2 c2532Yi2;
        int i;
        C4395gj2 c4395gj2;
        C0869Ii2 c0869Ii2;
        if (cs instanceof C2532Yi2) {
            c2532Yi2 = (C2532Yi2) cs;
            int i2 = c2532Yi2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2532Yi2.U = i2 - Integer.MIN_VALUE;
                Object obj = c2532Yi2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2532Yi2.U;
                if (i != 0) {
                    LX2.c(obj);
                    long f = BU2.f(j, 0L);
                    C2636Zi2 c2636Zi2 = new C2636Zi2(c0973Ji2, null);
                    c2532Yi2.Q = this;
                    c2532Yi2.R = c0973Ji2;
                    c2532Yi2.U = 1;
                    obj = AbstractC6067nP2.e(f, c2636Zi2, c2532Yi2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4395gj2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0973Ji2 = c2532Yi2.R;
                    c4395gj2 = c2532Yi2.Q;
                    LX2.c(obj);
                }
                c0869Ii2 = (C0869Ii2) obj;
                if (c0869Ii2 != null) {
                    return null;
                }
                c4395gj2.getClass();
                e(c0973Ji2);
                Bundle bundle = c0869Ii2.a;
                return bundle == null ? new C1700Qi2(-1, "Termux ne nateeje ke bina jawab bheja") : n(bundle);
            }
        }
        c2532Yi2 = new C2532Yi2(this, cs);
        Object obj2 = c2532Yi2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2532Yi2.U;
        if (i != 0) {
        }
        c0869Ii2 = (C0869Ii2) obj2;
        if (c0869Ii2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C0973Ji2 c0973Ji2, long j, CS cs) {
        C2891aj2 c2891aj2;
        int i;
        C4395gj2 c4395gj2;
        C0869Ii2 c0869Ii2;
        if (cs instanceof C2891aj2) {
            c2891aj2 = (C2891aj2) cs;
            int i2 = c2891aj2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2891aj2.U = i2 - Integer.MIN_VALUE;
                Object obj = c2891aj2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2891aj2.U;
                if (i != 0) {
                    LX2.c(obj);
                    long f = BU2.f(j, 0L);
                    C3142bj2 c3142bj2 = new C3142bj2(c0973Ji2, null);
                    c2891aj2.Q = this;
                    c2891aj2.R = c0973Ji2;
                    c2891aj2.U = 1;
                    obj = AbstractC6067nP2.e(f, c3142bj2, c2891aj2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4395gj2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0973Ji2 = c2891aj2.R;
                    c4395gj2 = c2891aj2.Q;
                    LX2.c(obj);
                }
                c0869Ii2 = (C0869Ii2) obj;
                if (c0869Ii2 != null) {
                    return null;
                }
                LinkedHashMap linkedHashMap = e;
                synchronized (linkedHashMap) {
                }
                Bundle bundle = c0869Ii2.a;
                if (bundle == null) {
                    return new C1700Qi2(-1, "");
                }
                c4395gj2.getClass();
                return n(bundle);
            }
        }
        c2891aj2 = new C2891aj2(this, cs);
        Object obj2 = c2891aj2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2891aj2.U;
        if (i != 0) {
        }
        c0869Ii2 = (C0869Ii2) obj2;
        if (c0869Ii2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, C0973Ji2 c0973Ji2, String str, CS cs) {
        C3392cj2 c3392cj2;
        int i;
        int i2;
        String str2;
        C4395gj2 c4395gj2;
        C0973Ji2 c0973Ji22;
        int i3;
        C0873Ij2 c0873Ij2;
        Object obj;
        C0873Ij2 c0873Ij22;
        C0973Ji2 c0973Ji23;
        String str3;
        AbstractC2220Vi2 abstractC2220Vi2;
        if (cs instanceof C3392cj2) {
            c3392cj2 = (C3392cj2) cs;
            int i4 = c3392cj2.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3392cj2.X = i4 - Integer.MIN_VALUE;
                C3392cj2 c3392cj22 = c3392cj2;
                Object obj2 = c3392cj22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3392cj22.X;
                if (i != 0) {
                    LX2.c(obj2);
                    c0973Ji2.getClass();
                    int elapsedRealtime = (int) ((SystemClock.elapsedRealtime() - c0973Ji2.d) / 1000);
                    c3392cj22.Q = this;
                    c3392cj22.R = c0973Ji2;
                    c3392cj22.S = str;
                    c3392cj22.U = elapsedRealtime;
                    c3392cj22.X = 1;
                    i2 = 60;
                    obj2 = r(this, context, c0973Ji2.b, 0, null, false, null, c3392cj22, 60);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str;
                    c4395gj2 = this;
                    c0973Ji22 = c0973Ji2;
                    i3 = elapsedRealtime;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3 = c3392cj22.U;
                        c0873Ij22 = c3392cj22.T;
                        str3 = c3392cj22.S;
                        c0973Ji23 = c3392cj22.R;
                        c4395gj2 = c3392cj22.Q;
                        LX2.c(obj2);
                        i2 = 60;
                        abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
                        if (abstractC2220Vi2 == null) {
                            return abstractC2220Vi2;
                        }
                        c4395gj2.getClass();
                        e(c0973Ji23);
                        File file = W5.a;
                        Boolean valueOf = c0873Ij22 != null ? Boolean.valueOf(c0873Ij22.b) : null;
                        W5.c("TERMUX vanished " + i3 + "s started=" + valueOf + ": " + AbstractC1564Pa2.p0(i2, str3));
                        return new C2116Ui2(i3);
                    }
                    i3 = c3392cj22.U;
                    str2 = c3392cj22.S;
                    c0973Ji22 = c3392cj22.R;
                    C4395gj2 c4395gj22 = c3392cj22.Q;
                    LX2.c(obj2);
                    c4395gj2 = c4395gj22;
                    i2 = 60;
                }
                c0873Ij2 = (C0873Ij2) obj2;
                C0249Cj2 c0249Cj2 = C0249Cj2.d;
                C0249Cj2 c0249Cj22 = C0249Cj2.c;
                if (c0873Ij2 != null) {
                    if (!c0873Ij2.a().isEmpty()) {
                        obj = new C0353Dj2(c0873Ij2.a());
                    } else if (c0873Ij2.f) {
                        obj = c0249Cj22;
                    }
                    if (obj instanceof C0353Dj2) {
                        File file2 = W5.a;
                        C0353Dj2 c0353Dj2 = (C0353Dj2) obj;
                        String R = SK.R(c0353Dj2.c, ",", null, null, null, 62);
                        String p0 = AbstractC1564Pa2.p0(i2, str2);
                        StringBuilder l = AbstractC8195vw.l("TERMUX still running ", i3, "s pids=", R, ": ");
                        l.append(p0);
                        W5.c(l.toString());
                        return new C1908Si2(i3, c0353Dj2.c);
                    }
                    if (!obj.equals(c0249Cj22)) {
                        if (!obj.equals(c0249Cj2)) {
                            throw new RuntimeException();
                        }
                        if (c0873Ij2 == null) {
                            c4395gj2.getClass();
                            e(c0973Ji22);
                        }
                        File file3 = W5.a;
                        String str4 = c0873Ij2 == null ? "unanswered" : "scan-broken";
                        String p02 = AbstractC1564Pa2.p0(i2, str2);
                        StringBuilder l2 = AbstractC8195vw.l("TERMUX timeout ", i3, "s look=", str4, ": ");
                        l2.append(p02);
                        W5.c(l2.toString());
                        return new C2012Ti2(i3);
                    }
                    c3392cj22.Q = c4395gj2;
                    c3392cj22.R = c0973Ji22;
                    c3392cj22.S = str2;
                    c3392cj22.T = c0873Ij2;
                    c3392cj22.U = i3;
                    c3392cj22.X = 2;
                    Object a2 = c4395gj2.a(c0973Ji22, 1500L, c3392cj22);
                    if (a2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    String str5 = str2;
                    c0873Ij22 = c0873Ij2;
                    obj2 = a2;
                    c0973Ji23 = c0973Ji22;
                    str3 = str5;
                    abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
                    if (abstractC2220Vi2 == null) {
                    }
                }
                obj = c0249Cj2;
                if (obj instanceof C0353Dj2) {
                }
            }
        }
        c3392cj2 = new C3392cj2(this, cs);
        C3392cj2 c3392cj222 = c3392cj2;
        Object obj22 = c3392cj222.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3392cj222.X;
        if (i != 0) {
        }
        c0873Ij2 = (C0873Ij2) obj22;
        C0249Cj2 c0249Cj23 = C0249Cj2.d;
        C0249Cj2 c0249Cj222 = C0249Cj2.c;
        if (c0873Ij2 != null) {
        }
        obj = c0249Cj23;
        if (obj instanceof C0353Dj2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(Context context, String str, int i, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, CS cs) {
        C3643dj2 c3643dj2;
        int i2;
        C0973Ji2 c0973Ji2;
        String str3;
        C4395gj2 c4395gj2;
        int i3;
        AbstractC2220Vi2 abstractC2220Vi2;
        if (cs instanceof C3643dj2) {
            c3643dj2 = (C3643dj2) cs;
            int i4 = c3643dj2.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3643dj2.W = i4 - Integer.MIN_VALUE;
                C3643dj2 c3643dj22 = c3643dj2;
                Object obj = c3643dj22.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3643dj22.W;
                if (i2 != 0) {
                    LX2.c(obj);
                    WJ2 i5 = i(this, context, str, null, interfaceC0543Ff02, 12);
                    if (i5 instanceof C2428Xi2) {
                        return ((C2428Xi2) i5).h;
                    }
                    if (!(i5 instanceof C2324Wi2)) {
                        throw new RuntimeException();
                    }
                    c0973Ji2 = ((C2324Wi2) i5).h;
                    interfaceC0543Ff0.l(c0973Ji2);
                    c3643dj22.Q = this;
                    str3 = str2;
                    c3643dj22.R = str3;
                    c3643dj22.S = c0973Ji2;
                    c3643dj22.T = i;
                    c3643dj22.W = 1;
                    obj = a(c0973Ji2, i * 1000, c3643dj22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4395gj2 = this;
                    i3 = i;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c3643dj22.T;
                    c0973Ji2 = c3643dj22.S;
                    str3 = c3643dj22.R;
                    c4395gj2 = c3643dj22.Q;
                    LX2.c(obj);
                }
                abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                if (abstractC2220Vi2 == null) {
                    return abstractC2220Vi2;
                }
                c4395gj2.getClass();
                e(c0973Ji2);
                File file = W5.a;
                W5.c("TERMUX timeout " + i3 + "s: " + AbstractC1564Pa2.p0(60, str3));
                return new C2012Ti2(i3);
            }
        }
        c3643dj2 = new C3643dj2(this, cs);
        C3643dj2 c3643dj222 = c3643dj2;
        Object obj2 = c3643dj222.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3643dj222.W;
        if (i2 != 0) {
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
        if (abstractC2220Vi2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x014c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Context context, String str, int i, C8642xi2 c8642xi2, boolean z, String str2, CS cs) {
        C4144fj2 c4144fj2;
        int i2;
        String str3;
        C1596Pi2 c1596Pi2;
        EnumC0769Hj2 enumC0769Hj2;
        Integer k;
        int i3 = 10;
        if (cs instanceof C4144fj2) {
            c4144fj2 = (C4144fj2) cs;
            int i4 = c4144fj2.S;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4144fj2.S = i4 - Integer.MIN_VALUE;
                Object obj = c4144fj2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c4144fj2.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    StringBuilder sb = new StringBuilder();
                    sb.append("t=" + str + "\n");
                    sb.append("f=\"" + AbstractC6454oy.g(new StringBuilder("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-"), str, ".pid") + "\"\n");
                    sb.append("MAYA_RUN=self-$t sleep 30 > /dev/null 2>&1 &\nsp=$!\n");
                    if (c8642xi2 != null) {
                        sb.append("probe() { e=$(timeout 2 bash -c \"exec 3<>/dev/tcp/$1/$2\" 2>&1) && { echo open; return; }; case \"$e\" in *efused*) echo refused ;; *) echo unknown ;; esac; }\n");
                    }
                    sb.append("n=0; seen=no; port=none; sh=no; pids=\"\"; alive=no\nlook() {\n  sh=no; p=$(cat \"$f\" 2>/dev/null)\n  case \"$p\" in ''|*[!0-9]*) p=\"\" ;; esac\n  [ -n \"$p\" ] && kill -0 \"$p\" 2>/dev/null && sh=$p\n  pids=$(grep -lsz -x \"MAYA_RUN=$t\" /proc/[0-9]*/environ 2>/dev/null | cut -d/ -f3 | tr '\\n' ',')\n  if [ \"$sh\" != no ] || [ -n \"$pids\" ]; then seen=yes; alive=yes; else alive=no; fi\n}\nwhile :; do\n  look\n  [ \"$alive\" = no ] && [ \"$seen\" = yes ] && break\n");
                    if (c8642xi2 != null) {
                        String str4 = c8642xi2.b;
                        if (str4.length() > 0) {
                            for (int i5 = 0; i5 < str4.length(); i5++) {
                                char charAt = str4.charAt(i5);
                                if (Character.isDigit(charAt) || charAt == '.') {
                                }
                            }
                            StringBuilder g = AbstractC8232w42.g("  port=$(probe ", str4, " ");
                            g.append(c8642xi2.a);
                            g.append("); [ \"$port\" = open ] && { look; break; }\n");
                            sb.append(g.toString());
                        }
                        str4 = "127.0.0.1";
                        StringBuilder g2 = AbstractC8232w42.g("  port=$(probe ", str4, " ");
                        g2.append(c8642xi2.a);
                        g2.append("); [ \"$port\" = open ] && { look; break; }\n");
                        sb.append(g2.toString());
                    } else if (z) {
                        sb.append("  [ \"$seen\" = yes ] && break\n");
                    }
                    sb.append("  n=$((n+1)); [ \"$n\" -ge " + BU2.l(i, 1, 40) + " ] && break\n");
                    sb.append("  sleep 0.5\ndone\nscan=broken; grep -qsz -x \"MAYA_RUN=self-$t\" \"/proc/$sp/environ\" 2>/dev/null && scan=ok\nkill \"$sp\" 2>/dev/null\nfile=no; [ -s \"$f\" ] && file=yes\necho \"MAYA_WATCH shell=$sh file=$file seen=$seen pids=${pids:-none} port=$port scan=$scan\"\n");
                    if (str2 != null) {
                        sb.append("echo MAYA_LOG\n");
                        sb.append("tail -c 4000 \"" + str2 + "\" 2>/dev/null\n");
                    }
                    String sb2 = sb.toString();
                    int i6 = i / 2;
                    int i7 = c8642xi2 != null ? 4 : 0;
                    c4144fj2.S = 1;
                    str3 = " ";
                    obj = p(context, "/data/data/com.termux/files/home", i6 + i7 + 8, sb2, C3893ej2.P, new K22(sb2, i3), c4144fj2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    str3 = " ";
                }
                C0873Ij2 c0873Ij2 = null;
                c1596Pi2 = !(obj instanceof C1596Pi2) ? (C1596Pi2) obj : null;
                if (c1596Pi2 != null) {
                    return null;
                }
                List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(c1596Pi2.a, "\r", "", false), new char[]{'\n'}, 0, 6);
                Iterator it = d0.iterator();
                int i8 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i8 = -1;
                        break;
                    }
                    if (AbstractC2396Xa2.u((String) it.next(), "MAYA_WATCH ", false)) {
                        break;
                    }
                    i8++;
                }
                if (i8 >= 0) {
                    HashMap hashMap = new HashMap();
                    for (String str5 : AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("MAYA_WATCH", (String) d0.get(i8))).toString(), new char[]{' '}, 0, 6)) {
                        int K = AbstractC1564Pa2.K(str5, '=', 0, false, 6);
                        if (K > 0) {
                            hashMap.put(str5.substring(0, K), str5.substring(K + 1));
                        }
                    }
                    int indexOf = d0.indexOf("MAYA_LOG");
                    String str6 = (String) hashMap.get("shell");
                    Integer num = (str6 == null || (k = AbstractC2292Wa2.k(10, str6)) == null || k.intValue() <= 1) ? null : k;
                    boolean b2 = TX2.b(hashMap.get("file"), "yes");
                    boolean b3 = TX2.b(hashMap.get("seen"), "yes");
                    String str7 = (String) hashMap.get("pids");
                    if (str7 == null) {
                        str7 = "";
                    }
                    List d02 = AbstractC1564Pa2.d0(str7, new char[]{','}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = d02.iterator();
                    while (it2.hasNext()) {
                        Integer k2 = AbstractC2292Wa2.k(10, (String) it2.next());
                        if (k2 != null) {
                            arrayList.add(k2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (((Number) next).intValue() > 1) {
                            arrayList2.add(next);
                        }
                    }
                    String str8 = (String) hashMap.get("port");
                    if (str8 != null) {
                        int hashCode = str8.hashCode();
                        if (hashCode != -284840886) {
                            if (hashCode != 3417674) {
                                if (hashCode == 1085547216 && str8.equals("refused")) {
                                    enumC0769Hj2 = EnumC0769Hj2.P;
                                    c0873Ij2 = new C0873Ij2(num, b2, b3, arrayList2, enumC0769Hj2, TX2.b(hashMap.get("scan"), "ok"), indexOf > i8 ? AbstractC1564Pa2.t0(SK.R(SK.F(d0, indexOf + 1), "\n", null, null, null, 62), '\n') : "");
                                }
                            } else if (str8.equals("open")) {
                                enumC0769Hj2 = EnumC0769Hj2.O;
                                c0873Ij2 = new C0873Ij2(num, b2, b3, arrayList2, enumC0769Hj2, TX2.b(hashMap.get("scan"), "ok"), indexOf > i8 ? AbstractC1564Pa2.t0(SK.R(SK.F(d0, indexOf + 1), "\n", null, null, null, 62), '\n') : "");
                            }
                        } else if (str8.equals("unknown")) {
                            enumC0769Hj2 = EnumC0769Hj2.Q;
                            c0873Ij2 = new C0873Ij2(num, b2, b3, arrayList2, enumC0769Hj2, TX2.b(hashMap.get("scan"), "ok"), indexOf > i8 ? AbstractC1564Pa2.t0(SK.R(SK.F(d0, indexOf + 1), "\n", null, null, null, 62), '\n') : "");
                        }
                    }
                    enumC0769Hj2 = EnumC0769Hj2.N;
                    c0873Ij2 = new C0873Ij2(num, b2, b3, arrayList2, enumC0769Hj2, TX2.b(hashMap.get("scan"), "ok"), indexOf > i8 ? AbstractC1564Pa2.t0(SK.R(SK.F(d0, indexOf + 1), "\n", null, null, null, 62), '\n') : "");
                }
                if (c0873Ij2 == null) {
                    File file = W5.a;
                    W5.c("TERMUX watch unreadable exit=" + c1596Pi2.c + str3 + AbstractC1564Pa2.p0(80, c1596Pi2.b));
                } else if (!c0873Ij2.f) {
                    W5.c("TERMUX watch scan=broken (marked processes cannot be seen on this phone)");
                }
                return c0873Ij2;
            }
        }
        c4144fj2 = new C4144fj2(this, cs);
        Object obj2 = c4144fj2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4144fj2.S;
        if (i2 != 0) {
        }
        C0873Ij2 c0873Ij22 = null;
        if (!(obj2 instanceof C1596Pi2)) {
        }
        if (c1596Pi2 != null) {
        }
    }
}
