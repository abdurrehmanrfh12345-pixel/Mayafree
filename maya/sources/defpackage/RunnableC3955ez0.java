package defpackage;

import android.content.Context;

/* renamed from: ez0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3955ez0 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4206fz0 O;
    public final /* synthetic */ EnumC4457gz0 P;

    public /* synthetic */ RunnableC3955ez0(C4206fz0 c4206fz0, EnumC4457gz0 enumC4457gz0, int i) {
        this.N = i;
        this.O = c4206fz0;
        this.P = enumC4457gz0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                EnumC4457gz0 enumC4457gz0 = this.P;
                Context context = this.O.a;
                try {
                    C7567tQ.f.r(context).d(enumC4457gz0, "", false, false, "forced_downgrade");
                } catch (Throwable unused) {
                }
                try {
                    context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).edit().putBoolean("flagged_for_review", true).commit();
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            default:
                C4206fz0 c4206fz0 = this.O;
                try {
                    C7567tQ.f.r(c4206fz0.a).d(this.P, "", false, false, "forced_downgrade");
                    return;
                } catch (Throwable unused3) {
                    return;
                }
        }
    }
}
