package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Yt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2575Yt1 extends BroadcastReceiver {
    public final /* synthetic */ ML a;
    public final /* synthetic */ AtomicInteger b;

    public C2575Yt1(NL nl, AtomicInteger atomicInteger) {
        this.a = nl;
        this.b = atomicInteger;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int resultCode = getResultCode();
        ML ml = this.a;
        if (resultCode != -1) {
            ((NL) ml).h0(new C1535Ot1(resultCode));
        } else if (this.b.decrementAndGet() <= 0) {
            ((NL) ml).h0(C1639Pt1.a);
        }
    }
}
