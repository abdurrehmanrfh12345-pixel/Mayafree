package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: En, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0470En {
    public static final List a = TK.m("com.miui.permcenter.permissions.PermissionsEditorActivity", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");

    public static String a(EnumC0366Dn enumC0366Dn) {
        int ordinal = enumC0366Dn.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return "";
        }
        if (ordinal == 2) {
            return " Wajah lagbhag pakki hai: is Xiaomi/Redmi/POCO phone me is app ke liye 'Display pop-up windows while running in the background' permission band hai, isliye background se doosra app screen pe nahi aa pata. User ko batao: Settings > Apps > Manage apps > ye app > Other permissions me wo permission Allow kar de (ya is app ki Settings > Advanced > Permissions me 'Open apps from the background' wala button dabaye). Uske baad dobara bolne ko kaho.";
        }
        if (ordinal == 3) {
            return " Ye Xiaomi/Redmi/POCO phone hai: aksar wajah ye hoti hai ki is app ke liye 'Display pop-up windows while running in the background' permission band hota hai. User se kaho ki Settings > Apps > Manage apps > ye app > Other permissions me ise dekh le aur Allow kar de.";
        }
        throw new RuntimeException();
    }

    public static boolean b(Context context) {
        String packageName = context.getPackageName();
        Iterator it = a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            Object obj = C0589Fq2.a;
            if (!hasNext) {
                Intent putExtra = new Intent("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", packageName);
                if (putExtra.resolveActivity(context.getPackageManager()) != null) {
                    C8356wZ2.E("system screen");
                    try {
                        context.startActivity(putExtra.addFlags(268435456));
                    } catch (Throwable th) {
                        obj = new RK1(th);
                    }
                    if (!(obj instanceof RK1)) {
                        return true;
                    }
                }
                return AbstractC4040fJ2.a(context);
            }
            Intent putExtra2 = new Intent("miui.intent.action.APP_PERM_EDITOR").setClassName("com.miui.securitycenter", (String) it.next()).putExtra("extra_pkgname", packageName);
            if (putExtra2.resolveActivity(context.getPackageManager()) != null) {
                C8356wZ2.E("system screen");
                try {
                    context.startActivity(putExtra2.addFlags(268435456));
                } catch (Throwable th2) {
                    obj = new RK1(th2);
                }
                if (!(obj instanceof RK1)) {
                    return true;
                }
            }
        }
    }

    public static EnumC0366Dn c(Context context) {
        Object rk1;
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (!AbstractC1564Pa2.x(lowerCase, "xiaomi", false) && !AbstractC1564Pa2.x(lowerCase, "redmi", false) && !AbstractC1564Pa2.x(lowerCase, "poco", false)) {
            return EnumC0366Dn.N;
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            Class cls = Integer.TYPE;
            Object invoke = AppOpsManager.class.getMethod("checkOpNoThrow", cls, cls, String.class).invoke(appOpsManager, 10021, Integer.valueOf(Process.myUid()), context.getPackageName());
            rk1 = invoke instanceof Integer ? (Integer) invoke : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Integer num = (Integer) (rk1 instanceof RK1 ? null : rk1);
        return (num != null && num.intValue() == 0) ? EnumC0366Dn.O : (num != null && num.intValue() == 1) ? EnumC0366Dn.P : EnumC0366Dn.Q;
    }
}
