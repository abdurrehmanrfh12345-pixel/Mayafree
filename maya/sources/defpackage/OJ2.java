package defpackage;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public abstract class OJ2 {
    public static final C2518Yf0 a = new Object();

    public static void a(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0, InterfaceC2310Wf0 interfaceC2310Wf0, Executor executor) {
        interfaceC2310Wf0.getClass();
        interfaceFutureC8790yJ0.a(new RunnableC2622Zf0(0, interfaceFutureC8790yJ0, interfaceC2310Wf0), executor);
    }

    public static C6041nJ0 b(Collection collection) {
        return new C6041nJ0(new ArrayList(collection), true, AbstractC7102rY2.k());
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2887ai2 c(Context context) {
        Object rk1;
        Object rk12;
        Boolean bool;
        Object rk13;
        Boolean bool2;
        Object rk14;
        Context context2;
        Boolean bool3;
        InstallSourceInfo installSourceInfo;
        boolean z;
        boolean z2;
        PackageManager packageManager = context.getPackageManager();
        try {
            rk1 = packageManager.getPackageInfo("com.termux", 4100);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) instanceof PackageManager.NameNotFoundException) {
            return new C2887ai2();
        }
        Boolean bool4 = null;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        PackageInfo packageInfo = (PackageInfo) rk1;
        if (packageInfo == null) {
            try {
                context.getPackageManager().getPackageInfo("com.termux", 0);
                rk12 = Boolean.TRUE;
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Object obj = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj;
            }
            if (!((Boolean) rk12).booleanValue()) {
                return new C2887ai2();
            }
        }
        if (packageInfo != null) {
            PermissionInfo[] permissionInfoArr = packageInfo.permissions;
            if (permissionInfoArr != null) {
                for (PermissionInfo permissionInfo : permissionInfoArr) {
                    if (TX2.b(permissionInfo.name, "com.termux.permission.RUN_COMMAND")) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        try {
            rk13 = packageManager.getPermissionInfo("com.termux.permission.RUN_COMMAND", 0);
        } catch (Throwable th3) {
            rk13 = new RK1(th3);
        }
        boolean z3 = !(rk13 instanceof RK1);
        if (packageInfo != null) {
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (TX2.b(serviceInfo.name, "com.termux.app.RunCommandService")) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            bool2 = Boolean.valueOf(z);
        } else {
            bool2 = null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                installSourceInfo = packageManager.getInstallSourceInfo("com.termux");
                rk14 = installSourceInfo.getInstallingPackageName();
            } else {
                rk14 = packageManager.getInstallerPackageName("com.termux");
            }
        } catch (Throwable th4) {
            rk14 = new RK1(th4);
        }
        if (rk14 instanceof RK1) {
            rk14 = null;
        }
        String str = (String) rk14;
        String str2 = str == null ? "" : str;
        String str3 = packageInfo != null ? packageInfo.versionName : null;
        String str4 = str3 == null ? "" : str3;
        if (z3 || TX2.b(bool, Boolean.TRUE)) {
            bool4 = Boolean.TRUE;
        } else {
            Boolean bool5 = Boolean.FALSE;
            if (TX2.b(bool, bool5)) {
                bool3 = bool5;
                context2 = context;
                return new C2887ai2(true, str4, str2, bool3, bool2, context2.checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0);
            }
        }
        context2 = context;
        bool3 = bool4;
        return new C2887ai2(true, str4, str2, bool3, bool2, context2.checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0);
    }

    public static Object d(Future future) {
        AbstractC9082zT2.h("Future was expected to be done, " + future, future.isDone());
        return e(future);
    }

    public static Object e(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static C5196jw0 f(Object obj) {
        return obj == null ? C5196jw0.P : new C5196jw0(obj, 0);
    }

    public static InterfaceFutureC8790yJ0 g(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        interfaceFutureC8790yJ0.getClass();
        return interfaceFutureC8790yJ0.isDone() ? interfaceFutureC8790yJ0 : AbstractC4853iY2.b(new N2(interfaceFutureC8790yJ0, 12));
    }

    public static void h(boolean z, InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0, C2165Uv c2165Uv, ExecutorC5600lY executorC5600lY) {
        interfaceFutureC8790yJ0.getClass();
        c2165Uv.getClass();
        executorC5600lY.getClass();
        a(interfaceFutureC8790yJ0, new C6527pF2(c2165Uv), executorC5600lY);
        if (z) {
            c2165Uv.a(new RunnableC3353ca(interfaceFutureC8790yJ0, 5), AbstractC7102rY2.k());
        }
    }

    public static C6041nJ0 i(List list) {
        return new C6041nJ0(new ArrayList(list), false, AbstractC7102rY2.k());
    }

    public static RunnableC3508dC j(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0, InterfaceC0138Bi interfaceC0138Bi, Executor executor) {
        RunnableC3508dC runnableC3508dC = new RunnableC3508dC(interfaceC0138Bi, interfaceFutureC8790yJ0);
        interfaceFutureC8790yJ0.a(runnableC3508dC, executor);
        return runnableC3508dC;
    }

    public static /* synthetic */ void k(InterfaceC3872ee1 interfaceC3872ee1) {
        ((C4625he1) interfaceC3872ee1).f(null);
    }
}
