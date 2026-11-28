package defpackage;

import android.os.Trace;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* renamed from: r8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC6995r8 implements Runnable {
    public static final RunnableC6995r8 O = new RunnableC6995r8(0);
    public final /* synthetic */ int N;

    public /* synthetic */ RunnableC6995r8(int i) {
        this.N = i;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                try {
                    int i2 = AbstractC1928Sn2.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C4976j30.c()) {
                        C4976j30.a().d();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i3 = AbstractC1928Sn2.a;
                    Trace.endSection();
                    throw th;
                }
            default:
                return;
        }
    }
}
