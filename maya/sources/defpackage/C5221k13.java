package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: k13, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5221k13 {
    public static RL2 k;
    public static final C3050bM2 l;
    public final String a;
    public final String b;
    public final InterfaceC4219g13 c;
    public final C9101zY1 d;
    public final C2966b13 e;
    public final C2966b13 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        l = new C3050bM2(objArr, 0);
    }

    public C5221k13(Context context, C9101zY1 c9101zY1, C4470h13 c4470h13, String str) {
        this.a = context.getPackageName();
        this.b = IL.a(context);
        this.d = c9101zY1;
        this.c = c4470h13;
        q13.P();
        this.g = str;
        CP u = CP.u();
        CallableC3152bm0 callableC3152bm0 = new CallableC3152bm0(this, 3);
        u.getClass();
        this.e = CP.D(callableC3152bm0);
        CP u2 = CP.u();
        Objects.requireNonNull(c9101zY1);
        IV2 iv2 = new IV2(c9101zY1, 2);
        u2.getClass();
        this.f = CP.D(iv2);
        C3050bM2 c3050bM2 = l;
        this.h = c3050bM2.containsKey(str) ? C4472h20.d(context, (String) c3050bM2.get(str), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(InterfaceC4970j13 interfaceC4970j13, CY2 cy2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(cy2, elapsedRealtime)) {
            this.i.put(cy2, Long.valueOf(elapsedRealtime));
            KP2.N.execute(new PB(this, interfaceC4970j13.a(), cy2, c()));
        }
    }

    public final String c() {
        C2966b13 c2966b13 = this.e;
        return c2966b13.f() ? (String) c2966b13.d() : AH0.c.a(this.g);
    }

    public final boolean d(CY2 cy2, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(cy2) == null || j - ((Long) hashMap.get(cy2)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }
}
