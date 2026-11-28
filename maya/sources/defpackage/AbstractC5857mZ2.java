package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* renamed from: mZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5857mZ2 {
    public static volatile long a = 0;
    public static volatile long b = 120000;

    /* JADX WARN: Type inference failed for: r0v0, types: [zy0, xy0] */
    public static void a(int i) {
        if (new C8704xy0(2, 36, 1).e(i)) {
            return;
        }
        StringBuilder h = AbstractC1815Rl1.h("radix ", i, " was not in valid range ");
        h.append(new C8704xy0(2, 36, 1));
        throw new IllegalArgumentException(h.toString());
    }

    public static boolean b(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static boolean c(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        if (defpackage.AbstractC4040fJ2.f(r4, r5.putExtra("android.intent.extra.COMPONENT_NAME", defpackage.C3707e.c(r4).flattenToString())) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(Context context, EnumC2204Ve2 enumC2204Ve2) {
        boolean z = true;
        switch (enumC2204Ve2.ordinal()) {
            case 0:
                if (Build.VERSION.SDK_INT >= 30) {
                    Intent intent = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS");
                    C3707e c3707e = C3707e.a;
                    break;
                }
                z = AbstractC4040fJ2.f(context, new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                break;
            case 1:
                return AbstractC4040fJ2.c(context);
            case 2:
                if (!AbstractC4040fJ2.f(context, new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS")) && !AbstractC4040fJ2.a(context)) {
                    return false;
                }
                break;
            case 3:
                return AbstractC4040fJ2.g(context);
            case 4:
                return AbstractC4040fJ2.a(context);
            case 5:
                if (!AbstractC4040fJ2.f(context, new Intent("android.settings.VOICE_INPUT_SETTINGS")) && !AbstractC4040fJ2.f(context, new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"))) {
                    return false;
                }
                break;
            case 6:
                if (!AbstractC4040fJ2.f(context, new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName())) && !AbstractC4040fJ2.a(context)) {
                    return false;
                }
                break;
            default:
                throw new RuntimeException();
        }
        return z;
    }
}
