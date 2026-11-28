package defpackage;

import android.content.Context;

/* renamed from: no, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6164no {
    public final WY1 a;
    public volatile boolean b;
    public final float[] c;
    public final float[] d;
    public volatile float e;
    public final float[] f;
    public int g;

    public C6164no(Context context) {
        WY1 wy1;
        try {
            wy1 = new WY1(context.getApplicationContext());
        } catch (Throwable unused) {
            wy1 = null;
        }
        this.a = wy1;
        C8363wb1 c8363wb1 = C8363wb1.a;
        if (wy1 != null && C8363wb1.b == 1) {
            W5.c("BARGE speech detector on the careful rung");
        } else if (wy1 == null && C8363wb1.b == 1) {
            W5.c("BARGE speech detector not started (a core is parked) — interrupts open on level");
        } else if (wy1 == null && C8363wb1.c()) {
            W5.c("BARGE speech detector off on this phone — interrupts open on level");
        }
        this.c = new float[9600];
        this.d = new float[18];
        this.f = new float[512];
    }
}
