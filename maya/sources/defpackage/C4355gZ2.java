package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: gZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4355gZ2 {
    public static final C3789eJ2 b = C3789eJ2.a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public C4355gZ2(Context context, C9101zY1 c9101zY1) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        IL.a(context);
        synchronized (C8356wZ2.class) {
            if (C8356wZ2.O == null) {
                C8356wZ2.O = new C8356wZ2(0);
            }
        }
        this.a = "common";
        CP u = CP.u();
        CallableC3152bm0 callableC3152bm0 = new CallableC3152bm0(this, 2);
        u.getClass();
        CP.D(callableC3152bm0);
        CP u2 = CP.u();
        Objects.requireNonNull(c9101zY1);
        IV2 iv2 = new IV2(c9101zY1, 1);
        u2.getClass();
        CP.D(iv2);
        C3789eJ2 c3789eJ2 = b;
        if (c3789eJ2.containsKey("common")) {
            C4472h20.d(context, (String) c3789eJ2.get("common"), false);
        }
    }
}
