package defpackage;

import java.util.concurrent.ThreadFactory;

/* renamed from: hP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC4563hP implements ThreadFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ThreadFactoryC4563hP(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, (String) this.b);
                thread.setPriority(10);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, (String) this.b);
                thread2.setDaemon(true);
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable, (String) this.b);
                thread3.setDaemon(true);
                return thread3;
            default:
                return new Thread(new RunnableC2217Vi((C1552Ox2) this.b, runnable), "maya-playback");
        }
    }
}
