package defpackage;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: qV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C6841qV2 implements Closeable {
    public static final HashMap S = new HashMap();
    public int N;
    public long O;
    public long P;
    public long Q = 2147483647L;
    public long R = -2147483648L;

    public C6841qV2(String str) {
    }

    public void c() {
        this.O = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.O;
        if (j == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        g(j);
    }

    public void d(long j) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.P;
        if (j2 != 0 && elapsedRealtimeNanos - j2 >= 1000000) {
            this.N = 0;
            this.O = 0L;
            this.Q = 2147483647L;
            this.R = -2147483648L;
        }
        this.P = elapsedRealtimeNanos;
        this.N++;
        this.Q = Math.min(this.Q, j);
        this.R = Math.max(this.R, j);
        if (this.N % 50 == 0) {
            Locale locale = Locale.US;
            C3841eW2.M();
        }
        if (this.N % 500 == 0) {
            this.N = 0;
            this.O = 0L;
            this.Q = 2147483647L;
            this.R = -2147483648L;
        }
    }

    public void g(long j) {
        d((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
