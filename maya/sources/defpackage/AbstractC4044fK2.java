package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* renamed from: fK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4044fK2 {
    public static volatile EnumC8540xJ0 b;
    public static final EnumC8540xJ0 a = EnumC8540xJ0.R;
    public static final EnumC8540xJ0 c = EnumC8540xJ0.PATIENT;

    public static Intent a(Context context, ComponentName componentName) {
        String b2 = b(context, componentName);
        if (b2 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), b2);
        return b(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String b(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final boolean c(C9119zd c9119zd) {
        int length = c9119zd.N.length();
        List list = c9119zd.Q;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C8869yd c8869yd = (C8869yd) list.get(i);
            if ((c8869yd.a instanceof XI0) && AbstractC0014Ad.c(0, length, c8869yd.b, c8869yd.c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(Z00 z00) {
        if (((AbstractC0112Bb1) z00).N.Z) {
            AbstractC4793iJ2.e(z00, 1).f1();
        }
    }
}
