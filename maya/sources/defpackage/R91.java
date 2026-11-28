package defpackage;

import android.media.AudioRecord;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class R91 {
    public static volatile int b = 8000;
    public static int d;
    public static AudioRecord e;
    public static Thread f;
    public static volatile boolean g;
    public static long h;
    public static volatile int i;
    public static volatile int j;
    public static final R91 a = new Object();
    public static final C3886ei c = new C3886ei();

    public final synchronized void a(short[] sArr, int i2, int i3) {
        try {
            if (i != i3) {
                return;
            }
            c.h(Arrays.copyOf(sArr, i2));
            d += i2;
            int i4 = (b * 16000) / 1000;
            while (d > i4) {
                C3886ei c3886ei = c;
                if (!(!c3886ei.isEmpty())) {
                    break;
                }
                short[] sArr2 = (short[]) c3886ei.first();
                int i5 = d - i4;
                if (sArr2.length <= i5) {
                    c3886ei.o();
                    d -= sArr2.length;
                } else {
                    int length = sArr2.length;
                    PT2.a(length, sArr2.length);
                    c3886ei.set(0, Arrays.copyOfRange(sArr2, i5, length));
                    d -= i5;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(AudioRecord audioRecord, short[] sArr, int i2) {
        int i3;
        g = false;
        Thread thread = f;
        f = null;
        if (thread != null) {
            try {
                thread.join(400L);
            } catch (Throwable unused) {
            }
        }
        synchronized (this) {
            try {
                R91 r91 = a;
                C3886ei c3886ei = c;
                c3886ei.clear();
                d = 0;
                r91.d();
                e = audioRecord;
                b = BU2.l(i2, 500, 8000);
                h = System.currentTimeMillis();
                if (sArr != null) {
                    if (!(sArr.length == 0)) {
                        c3886ei.h(sArr);
                        d += sArr.length;
                    }
                }
                i++;
                i3 = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        g = true;
        Thread thread2 = new Thread(new L91(audioRecord, i3, 1), "mic-handoff");
        thread2.setPriority(5);
        thread2.start();
        f = thread2;
    }

    public final void c() {
        g = false;
        Thread thread = f;
        if (thread != null) {
            try {
                thread.join(400L);
            } catch (Throwable unused) {
            }
        }
        f = null;
        d();
        synchronized (this) {
            R91 r91 = a;
            c.clear();
            d = 0;
            r91.d();
        }
    }

    public final synchronized void d() {
        AudioRecord audioRecord = e;
        if (audioRecord == null) {
            return;
        }
        e = null;
        try {
            if (audioRecord.getRecordingState() == 3) {
                audioRecord.stop();
            }
        } catch (Throwable unused) {
        }
        try {
            audioRecord.release();
        } catch (Throwable unused2) {
        }
    }
}
