package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* renamed from: ap, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2912ap {
    public static final C4275gF2 c = new C4275gF2("StreamingFormatChecker", "");
    public final LinkedList a = new LinkedList();
    public long b = -1;

    public final void a(C6701px0 c6701px0) {
        if (c6701px0.f != -1) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        LinkedList linkedList = this.a;
        linkedList.add(Long.valueOf(elapsedRealtime));
        if (linkedList.size() > 5) {
            linkedList.removeFirst();
        }
        if (linkedList.size() == 5) {
            Long l = (Long) linkedList.peekFirst();
            AbstractC8082vT2.k(l);
            if (elapsedRealtime - l.longValue() < 5000) {
                long j = this.b;
                if (j == -1 || elapsedRealtime - j >= TimeUnit.SECONDS.toMillis(5L)) {
                    this.b = elapsedRealtime;
                    C4275gF2 c4275gF2 = c;
                    if (Log.isLoggable((String) c4275gF2.O, 5)) {
                        c4275gF2.q("ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
                    }
                }
            }
        }
    }
}
