package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;

/* renamed from: qc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6866qc extends ThreadLocal {
    public final /* synthetic */ int a;

    public /* synthetic */ C6866qc(int i) {
        this.a = i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper myLooper = Looper.myLooper();
                if (myLooper == null) {
                    throw new IllegalStateException("no Looper on this thread".toString());
                }
                C7365sc c7365sc = new C7365sc(choreographer, DT2.b(myLooper));
                return AbstractC6588pV.c(c7365sc, c7365sc.X);
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(AbstractC1013Js2.e);
                return simpleDateFormat;
            case 2:
                return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
            case 3:
                return new SimpleDateFormat("HH:mm:ss", Locale.US);
            case 4:
                return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
            case 5:
                return new Random();
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return AbstractC7102rY2.n();
                }
                if (Looper.myLooper() != null) {
                    return new ScheduledExecutorServiceC3653dm0(new Handler(Looper.myLooper()));
                }
                return null;
            default:
                return 0L;
        }
    }
}
