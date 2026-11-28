package defpackage;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class LV2 {
    public static C3963f03 j;
    public static final C3050bM2 k;
    public final String a;
    public final String b;
    public final BV2 c;
    public final C9101zY1 d;
    public final C2966b13 e;
    public final C2966b13 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new C3050bM2(objArr, 1);
    }

    public LV2(Context context, C9101zY1 c9101zY1, FV2 fv2) {
        new HashMap();
        this.a = context.getPackageName();
        this.b = IL.a(context);
        this.d = c9101zY1;
        this.c = fv2;
        C3841eW2.M();
        this.g = "vision-common";
        CP u = CP.u();
        CallableC3152bm0 callableC3152bm0 = new CallableC3152bm0(this, 1);
        u.getClass();
        this.e = CP.D(callableC3152bm0);
        CP u2 = CP.u();
        c9101zY1.getClass();
        IV2 iv2 = new IV2(c9101zY1, 0);
        u2.getClass();
        this.f = CP.D(iv2);
        C3050bM2 c3050bM2 = k;
        this.h = c3050bM2.containsKey("vision-common") ? C4472h20.d(context, (String) c3050bM2.get("vision-common"), false) : -1;
    }
}
