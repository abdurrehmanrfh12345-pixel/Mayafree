package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* renamed from: Pe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1580Pe2 {
    public final ComponentName a;
    public final C0555Fi0 b;

    static {
        C7363sb1.t("SystemJobInfoConverter");
    }

    public C1580Pe2(Context context, C0555Fi0 c0555Fi0) {
        this.b = c0555Fi0;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
