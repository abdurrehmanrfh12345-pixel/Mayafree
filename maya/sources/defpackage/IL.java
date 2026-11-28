package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes2.dex */
public abstract class IL {
    public static final C4275gF2 a = new C4275gF2("CommonUtils", "");

    public static String a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            String concat = "Exception thrown when trying to get app version ".concat(e.toString());
            C4275gF2 c4275gF2 = a;
            if (Log.isLoggable((String) c4275gF2.O, 6)) {
                c4275gF2.q(concat);
            }
            return "";
        }
    }
}
