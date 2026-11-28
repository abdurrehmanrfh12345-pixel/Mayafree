package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Iterator;

/* renamed from: qY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6853qY2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static void a(Context context, C5954my c5954my, C6204ny c6204ny) {
        Integer c;
        if (c6204ny != null) {
            try {
                c = c6204ny.c();
                if (c == null) {
                    return;
                }
            } catch (IllegalStateException unused) {
                return;
            }
        } else {
            c = null;
        }
        String str = Build.DEVICE;
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera")) {
                if (c6204ny != null) {
                    if (c.intValue() == 1) {
                    }
                }
                Iterator it = C6204ny.c.b(c5954my.a()).iterator();
                if (!it.hasNext()) {
                    throw new IllegalArgumentException("No available camera can be found");
                }
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (c6204ny == null || c.intValue() == 0) {
                    Iterator it2 = C6204ny.b.b(c5954my.a()).iterator();
                    if (!it2.hasNext()) {
                        throw new IllegalArgumentException("No available camera can be found");
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            c5954my.a().toString();
            throw new Exception("Expected camera missing from device.", e);
        }
    }
}
