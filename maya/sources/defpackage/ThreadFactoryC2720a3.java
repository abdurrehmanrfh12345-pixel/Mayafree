package defpackage;

import java.util.concurrent.ThreadFactory;

/* renamed from: a3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC2720a3 implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ ThreadFactoryC2720a3(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, "addressee-model");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, "agentic-first-byte");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable, "agentic-unlock-keystore");
                thread3.setDaemon(true);
                return thread3;
            case 3:
                Thread thread4 = new Thread(runnable, "app-lock");
                thread4.setDaemon(true);
                return thread4;
            case 4:
                Thread thread5 = new Thread(runnable, "deepgram-keepalive");
                thread5.setDaemon(true);
                return thread5;
            case 5:
                Thread thread6 = new Thread(runnable, "gemini-budget");
                thread6.setDaemon(true);
                return thread6;
            case 6:
                return new Thread(runnable, "intimacy-store");
            case 7:
                Thread thread7 = new Thread(runnable, "intimacy-review");
                thread7.setDaemon(true);
                return thread7;
            case 8:
                Thread thread8 = new Thread(runnable, "llm-watchdog");
                thread8.setDaemon(true);
                return thread8;
            case 9:
                Thread thread9 = new Thread(runnable, "maya-a11y-screenshot");
                thread9.setDaemon(true);
                return thread9;
            case 10:
                Thread thread10 = new Thread(new RunnableC2217Vi(runnable, 1), "maya-tts");
                thread10.setDaemon(true);
                return thread10;
            case 11:
                Thread thread11 = new Thread(runnable, "guardian-shadow");
                thread11.setDaemon(true);
                thread11.setPriority(1);
                return thread11;
            case 12:
                Thread thread12 = new Thread(new RunnableC2217Vi(runnable, 2), "hasi");
                thread12.setDaemon(true);
                return thread12;
            case TYPE_UINT32_VALUE:
                return new Thread(runnable, "guardian-speaker-id");
            case TYPE_ENUM_VALUE:
                Thread thread13 = new Thread(runnable, "turn-detector");
                thread13.setDaemon(true);
                thread13.setPriority(6);
                return thread13;
            case 15:
                return new Thread(runnable, "intimacy-voice-age");
            default:
                Thread thread14 = new Thread(runnable, "barge-speaker");
                thread14.setDaemon(true);
                return thread14;
        }
    }
}
