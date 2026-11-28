package defpackage;

import android.content.ComponentName;
import android.content.Context;

/* renamed from: up1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7919up1 {
    static {
        C7363sb1.t("PackageManagerHelper");
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        defpackage.C7363sb1.m().getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, Class cls, boolean z) {
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z2 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z2 = true;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            C7363sb1.m().getClass();
        } catch (Exception unused) {
            C7363sb1.m().getClass();
        }
    }
}
