package defpackage;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Wi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC2321Wi implements ThreadFactory {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ThreadFactoryC2321Wi(ThreadFactory threadFactory) {
        this.a = 4;
        this.b = threadFactory;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(new RunnableC2217Vi(runnable, 0));
                Locale locale = Locale.US;
                thread.setName("CameraX-camerax_audio_" + ((AtomicInteger) this.b).getAndIncrement());
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable);
                Locale locale2 = Locale.US;
                thread2.setName("CameraX-core_camera_" + ((AtomicInteger) this.b).getAndIncrement());
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable);
                thread3.setName("arch_disk_io_" + ((AtomicInteger) this.b).getAndIncrement());
                return thread3;
            case 3:
                Thread thread4 = new Thread(runnable);
                Locale locale3 = Locale.US;
                thread4.setName("CameraX-camerax_io_" + ((AtomicInteger) this.b).getAndIncrement());
                return thread4;
            default:
                return ((ThreadFactory) this.b).newThread(new YM1(runnable, 3));
        }
    }

    public ThreadFactoryC2321Wi(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new AtomicInteger(0);
                return;
            case 2:
                this.b = new AtomicInteger(0);
                return;
            case 3:
                this.b = new AtomicInteger(0);
                return;
            default:
                this.b = new AtomicInteger(0);
                return;
        }
    }
}
