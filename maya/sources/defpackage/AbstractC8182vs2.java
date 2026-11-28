package defpackage;

import android.content.Context;
import android.os.UserManager;

/* renamed from: vs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8182vs2 {
    public static boolean a(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
