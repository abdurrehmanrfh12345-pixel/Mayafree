package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class HF1 implements AutoCloseable {
    public final AtomicBoolean N;
    public final EF1 O;
    public final long P;
    public final CP2 Q;
    public final C4804iM1 R;

    public HF1(EF1 ef1, long j, CP2 cp2, boolean z) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.N = atomicBoolean;
        C4804iM1 c4804iM1 = Build.VERSION.SDK_INT >= 30 ? new C4804iM1(new WG(), 18) : new C4804iM1(new C7363sb1(23, (byte) 0), 18);
        this.R = c4804iM1;
        this.O = ef1;
        this.P = j;
        this.Q = cp2;
        if (z) {
            atomicBoolean.set(true);
        } else {
            ((XG) c4804iM1.O).c("stop");
        }
    }

    public final void c(final int i, final RuntimeException runtimeException) {
        ((XG) this.R.O).close();
        if (this.N.getAndSet(true)) {
            return;
        }
        final EF1 ef1 = this.O;
        synchronized (ef1.f) {
            try {
                if (!EF1.o(this, ef1.l) && !EF1.o(this, ef1.k)) {
                    Objects.toString(this.Q);
                    return;
                }
                C0358Dl c0358Dl = null;
                switch (ef1.h.ordinal()) {
                    case 0:
                    case 3:
                        throw new IllegalStateException("Calling stop() while idling or initializing is invalid.");
                    case 1:
                    case 2:
                        AbstractC9082zT2.h(null, EF1.o(this, ef1.l));
                        C0358Dl c0358Dl2 = ef1.l;
                        ef1.l = null;
                        ef1.w();
                        c0358Dl = c0358Dl2;
                        break;
                    case 4:
                    case 5:
                        ef1.z(DF1.T);
                        final long micros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
                        final C0358Dl c0358Dl3 = ef1.k;
                        ef1.c.execute(new Runnable() { // from class: vF1
                            @Override // java.lang.Runnable
                            public final void run() {
                                EF1.this.D(c0358Dl3, micros, i, (Exception) runtimeException);
                            }
                        });
                        break;
                    case 6:
                    case 7:
                        AbstractC9082zT2.h(null, EF1.o(this, ef1.k));
                        break;
                }
                if (c0358Dl != null) {
                    new RuntimeException("Recording was stopped before any data could be produced.", runtimeException);
                    ef1.i(c0358Dl, 8);
                }
            } finally {
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c(0, null);
    }

    public final void finalize() {
        try {
            ((XG) this.R.O).a();
            c(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }
}
