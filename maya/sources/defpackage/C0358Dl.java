package defpackage;

import android.content.Context;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Dl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0358Dl implements AutoCloseable {
    public final C4804iM1 N;
    public final AtomicBoolean O;
    public final AtomicReference P;
    public final AtomicReference Q;
    public final AtomicReference R;
    public final AtomicBoolean S;
    public final CP2 T;
    public final Executor U;
    public final PQ V;
    public final boolean W;
    public final boolean X;
    public final long Y;

    public C0358Dl(CP2 cp2, Executor executor, PQ pq, long j) {
        this.N = Build.VERSION.SDK_INT >= 30 ? new C4804iM1(new WG(), 18) : new C4804iM1(new C7363sb1(23, (byte) 0), 18);
        this.O = new AtomicBoolean(false);
        this.P = new AtomicReference(null);
        this.Q = new AtomicReference(null);
        this.R = new AtomicReference(new Object());
        this.S = new AtomicBoolean(false);
        if (cp2 == null) {
            throw new NullPointerException("Null getOutputOptions");
        }
        this.T = cp2;
        this.U = executor;
        this.V = pq;
        this.W = false;
        this.X = false;
        this.Y = j;
    }

    public final void c(Uri uri) {
        if (this.O.get()) {
            d((PQ) this.R.getAndSet(null), uri);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c(Uri.EMPTY);
    }

    public final void d(PQ pq, Uri uri) {
        if (pq != null) {
            ((XG) this.N.O).close();
            pq.a(uri);
        } else {
            throw new AssertionError("Recording " + this + " has already been finalized");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0358Dl)) {
            return false;
        }
        C0358Dl c0358Dl = (C0358Dl) obj;
        if (this.T.equals(c0358Dl.T)) {
            Executor executor = c0358Dl.U;
            Executor executor2 = this.U;
            if (executor2 != null ? executor2.equals(executor) : executor == null) {
                PQ pq = c0358Dl.V;
                PQ pq2 = this.V;
                if (pq2 != null ? pq2.equals(pq) : pq == null) {
                    if (this.W == c0358Dl.W && this.X == c0358Dl.X && this.Y == c0358Dl.Y) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void finalize() {
        try {
            ((XG) this.N.O).a();
            PQ pq = (PQ) this.R.getAndSet(null);
            if (pq != null) {
                d(pq, Uri.EMPTY);
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [yy] */
    public final void g(Context context) {
        C1653Px c1653Px;
        if (this.O.getAndSet(true)) {
            throw new AssertionError("Recording " + this + " has already been initialized");
        }
        ((XG) this.N.O).c("finalizeRecording");
        CP2 cp2 = this.T;
        this.P.set(new C8525xF1(cp2));
        if (this.W) {
            int i = Build.VERSION.SDK_INT;
            AtomicReference atomicReference = this.Q;
            if (i >= 31) {
                atomicReference.set(new AF1(this, context));
            } else {
                atomicReference.set(new BF1(this));
            }
        }
        if (cp2 instanceof C4744i71) {
            C4744i71 c4744i71 = (C4744i71) cp2;
            c1653Px = Build.VERSION.SDK_INT >= 29 ? new C1653Px(c4744i71, 3) : new C8953yy(4, c4744i71, context);
        } else {
            c1653Px = null;
        }
        if (c1653Px != null) {
            this.R.set(c1653Px);
        }
    }

    public final int hashCode() {
        int hashCode = (((C4744i71) this.T).O.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.U;
        int hashCode2 = (hashCode ^ (executor == null ? 0 : executor.hashCode())) * 1000003;
        PQ pq = this.V;
        int hashCode3 = (((hashCode2 ^ (pq != null ? pq.hashCode() : 0)) * 1000003) ^ (this.W ? 1231 : 1237)) * 1000003;
        int i = this.X ? 1231 : 1237;
        long j = this.Y;
        return ((hashCode3 ^ i) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final MediaMuxer m(int i, C1653Px c1653Px) {
        if (!this.O.get()) {
            throw new AssertionError("Recording " + this + " has not been initialized");
        }
        C8525xF1 c8525xF1 = (C8525xF1) this.P.getAndSet(null);
        if (c8525xF1 == null) {
            throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
        }
        try {
            return c8525xF1.a(i, c1653Px);
        } catch (RuntimeException e) {
            throw new IOException("Failed to create MediaMuxer by " + e, e);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingRecord{getOutputOptions=");
        sb.append(this.T);
        sb.append(", getCallbackExecutor=");
        sb.append(this.U);
        sb.append(", getEventListener=");
        sb.append(this.V);
        sb.append(", hasAudioEnabled=");
        sb.append(this.W);
        sb.append(", isPersistent=");
        sb.append(this.X);
        sb.append(", getRecordingId=");
        return AbstractC5894mj.h(this.Y, "}", sb);
    }

    public final void w(AbstractC1956Su2 abstractC1956Su2) {
        int i;
        CP2 cp2 = abstractC1956Su2.a;
        CP2 cp22 = this.T;
        if (!Objects.equals(cp2, cp22)) {
            throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + cp2 + ", Expected: " + cp22 + "]");
        }
        "Sending VideoRecordEvent ".concat(abstractC1956Su2.getClass().getSimpleName());
        if ((abstractC1956Su2 instanceof C1748Qu2) && (i = ((C1748Qu2) abstractC1956Su2).c) != 0) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Unknown(");
                    sb.append(i);
                    sb.append(")");
                    break;
            }
        }
        Executor executor = this.U;
        if (executor == null || this.V == null) {
            return;
        }
        try {
            executor.execute(new RunnableC4731i40(22, this, abstractC1956Su2));
        } catch (RejectedExecutionException unused) {
        }
    }
}
