package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: fJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4040fJ2 {
    public static final C8356wZ2 a = new C8356wZ2(25);
    public static C1854Rv0 b;

    public static boolean a(Context context) {
        return f(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(CS cs) {
        C7091rW c7091rW;
        int i;
        if (cs instanceof C7091rW) {
            C7091rW c7091rW2 = (C7091rW) cs;
            int i2 = c7091rW2.R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7091rW2.R = i2 - Integer.MIN_VALUE;
                c7091rW = c7091rW2;
                Object obj = c7091rW.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7091rW.R;
                if (i != 0) {
                    LX2.c(obj);
                    c7091rW.R = 1;
                    C1865Ry c1865Ry = new C1865Ry(1, UX2.b(c7091rW));
                    c1865Ry.w();
                    if (c1865Ry.u() == enumC7579tT) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                throw new RuntimeException();
            }
        }
        c7091rW = new DS(cs);
        Object obj2 = c7091rW.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7091rW.R;
        if (i != 0) {
        }
        throw new RuntimeException();
    }

    public static boolean c(Context context) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        return f(context, intent.setData(Uri.parse(sb.toString()))) || f(context, new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
    }

    public static final Object d(long j, CS cs) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (j <= 0) {
            return c0589Fq2;
        }
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        if (j < Long.MAX_VALUE) {
            e(c1865Ry.R).w(j, c1865Ry);
        }
        Object u = c1865Ry.u();
        return u == EnumC7579tT.N ? u : c0589Fq2;
    }

    public static final InterfaceC6842qW e(InterfaceC5580lT interfaceC5580lT) {
        InterfaceC5079jT P = interfaceC5580lT.P(C7363sb1.f0);
        InterfaceC6842qW interfaceC6842qW = P instanceof InterfaceC6842qW ? (InterfaceC6842qW) P : null;
        return interfaceC6842qW == null ? EV.a : interfaceC6842qW;
    }

    public static boolean f(Context context, Intent intent) {
        Object rk1;
        C8356wZ2.E("system screen");
        try {
            context.startActivity(intent.addFlags(268435456));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    public static boolean g(Context context) {
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        return f(context, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(sb.toString()))) || f(context, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
    }
}
