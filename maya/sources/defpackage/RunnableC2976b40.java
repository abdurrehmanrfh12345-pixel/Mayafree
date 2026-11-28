package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: b40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2976b40 implements Runnable {
    public final /* synthetic */ int N = 1;
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ RunnableC2976b40(C5231k40 c5231k40, MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i) {
        this.P = c5231k40;
        this.Q = bufferInfo;
        this.R = mediaCodec;
        this.O = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x021c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        W30 w30;
        Executor executor;
        Executor executor2;
        W30 w302;
        boolean z;
        boolean z2;
        C5731m40 c5731m40;
        boolean z3;
        boolean z4;
        MediaCodec.BufferInfo bufferInfo;
        Executor executor3;
        boolean z5;
        Executor executor4;
        W30 w303;
        C0779Hm0 c0779Hm0;
        long j;
        long j2;
        long j3;
        switch (this.N) {
            case 0:
                ((C5731m40) this.P).d(this.O, (String) this.Q, (Throwable) this.R);
                return;
            default:
                C5231k40 c5231k40 = (C5231k40) this.P;
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.Q;
                MediaCodec mediaCodec = (MediaCodec) this.R;
                int i = this.O;
                if (c5231k40.i) {
                    String str = c5231k40.j.a;
                    return;
                }
                switch (AbstractC8195vw.C(c5231k40.j.C)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        synchronized (c5231k40.j.b) {
                            C5731m40 c5731m402 = c5231k40.j;
                            w30 = c5731m402.q;
                            executor = c5731m402.r;
                        }
                        if (!c5231k40.b) {
                            c5231k40.b = true;
                            try {
                                Objects.requireNonNull(w30);
                                executor.execute(new RunnableC4980j40(w30, 0));
                            } catch (RejectedExecutionException unused) {
                                String str2 = c5231k40.j.a;
                            }
                        }
                        if (c5231k40.d) {
                            String str3 = c5231k40.j.a;
                        } else if (bufferInfo2.size <= 0) {
                            String str4 = c5231k40.j.a;
                        } else if ((bufferInfo2.flags & 2) != 0) {
                            String str5 = c5231k40.j.a;
                        } else {
                            XB xb = c5231k40.a;
                            if (xb != null) {
                                long j4 = bufferInfo2.presentationTimeUs;
                                int i2 = xb.a;
                                C0779Hm0 c0779Hm02 = (C0779Hm0) xb.c;
                                if (i2 == 0) {
                                    c0779Hm02.getClass();
                                    c0779Hm0 = c0779Hm02;
                                    if (Math.abs(j4 - TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos())) < Math.abs(j4 - C0779Hm0.p())) {
                                        xb.a = 2;
                                    } else {
                                        xb.a = 1;
                                    }
                                } else {
                                    c0779Hm0 = c0779Hm02;
                                }
                                int C = AbstractC8195vw.C(xb.a);
                                if (C == 0) {
                                    executor2 = executor;
                                    w302 = w30;
                                    j = j4;
                                } else {
                                    if (C != 1) {
                                        throw new AssertionError("Unknown timebase: ".concat(AbstractC2628Zg2.B(xb.a)));
                                    }
                                    if (xb.b == -1) {
                                        long j5 = Long.MAX_VALUE;
                                        int i3 = 3;
                                        int i4 = 0;
                                        long j6 = 0;
                                        while (i4 < i3) {
                                            long j7 = j4;
                                            long j8 = j6;
                                            c0779Hm0.getClass();
                                            long p = C0779Hm0.p();
                                            Executor executor5 = executor;
                                            W30 w304 = w30;
                                            long micros = TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
                                            long p2 = C0779Hm0.p();
                                            long j9 = p2 - p;
                                            if (i4 == 0 || j9 < j5) {
                                                j3 = micros - ((p + p2) >> 1);
                                                j5 = j9;
                                            } else {
                                                j3 = j8;
                                            }
                                            i4++;
                                            j4 = j7;
                                            i3 = 3;
                                            w30 = w304;
                                            j6 = j3;
                                            executor = executor5;
                                        }
                                        executor2 = executor;
                                        j2 = j4;
                                        long j10 = j6;
                                        w302 = w30;
                                        xb.b = Math.max(0L, j10);
                                    } else {
                                        executor2 = executor;
                                        w302 = w30;
                                        j2 = j4;
                                    }
                                    j = j2 - xb.b;
                                }
                                bufferInfo2.presentationTimeUs = j;
                            } else {
                                executor2 = executor;
                                w302 = w30;
                            }
                            long j11 = bufferInfo2.presentationTimeUs;
                            if (j11 <= c5231k40.e) {
                                String str6 = c5231k40.j.a;
                            } else {
                                c5231k40.e = j11;
                                if (c5231k40.j.s.contains((Range) Long.valueOf(j11))) {
                                    C5731m40 c5731m403 = c5231k40.j;
                                    long j12 = bufferInfo2.presentationTimeUs;
                                    while (true) {
                                        ArrayDeque arrayDeque = c5731m403.o;
                                        if (!arrayDeque.isEmpty()) {
                                            Range range = (Range) arrayDeque.getFirst();
                                            if (j12 > ((Long) range.getUpper()).longValue()) {
                                                arrayDeque.removeFirst();
                                                long longValue = (((Long) range.getUpper()).longValue() - ((Long) range.getLower()).longValue()) + c5731m403.t;
                                                c5731m403.t = longValue;
                                                AbstractC5285kH2.i(longValue);
                                            }
                                        }
                                    }
                                    C5731m40 c5731m404 = c5231k40.j;
                                    long j13 = bufferInfo2.presentationTimeUs;
                                    Iterator it = c5731m404.o.iterator();
                                    while (it.hasNext()) {
                                        Range range2 = (Range) it.next();
                                        if (range2.contains((Range) Long.valueOf(j13))) {
                                            z = true;
                                            z2 = c5231k40.g;
                                            if (z2 && z) {
                                                C5731m40 c5731m405 = c5231k40.j;
                                                String str7 = c5731m405.a;
                                                c5231k40.g = true;
                                                synchronized (c5731m405.b) {
                                                    C5731m40 c5731m406 = c5231k40.j;
                                                    executor4 = c5731m406.r;
                                                    w303 = c5731m406.q;
                                                }
                                                Objects.requireNonNull(w303);
                                                executor4.execute(new RunnableC4980j40(w303, 0));
                                                C5731m40 c5731m407 = c5231k40.j;
                                                if (c5731m407.C == 3 && ((c5731m407.c || KX.a.b(C2009Ti.class) == null) && (!c5231k40.j.c || KX.a.b(C1436Nu2.class) == null))) {
                                                    S30 s30 = c5231k40.j.f;
                                                    if (s30 instanceof C4480h40) {
                                                        ((C4480h40) s30).a(false);
                                                    }
                                                    C5731m40 c5731m408 = c5231k40.j;
                                                    c5731m408.getClass();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putInt("drop-input-frames", 1);
                                                    c5731m408.e.setParameters(bundle);
                                                }
                                                c5231k40.j.v = Long.valueOf(bufferInfo2.presentationTimeUs);
                                                C5731m40 c5731m409 = c5231k40.j;
                                                if (c5731m409.u) {
                                                    ScheduledFuture scheduledFuture = c5731m409.w;
                                                    if (scheduledFuture != null) {
                                                        scheduledFuture.cancel(true);
                                                    }
                                                    c5231k40.j.j();
                                                    c5231k40.j.u = false;
                                                }
                                            } else if (z2 && !z) {
                                                c5731m40 = c5231k40.j;
                                                String str8 = c5731m40.a;
                                                c5231k40.g = false;
                                                if (c5731m40.c && (bufferInfo2.flags & 1) == 0) {
                                                    c5231k40.h = true;
                                                }
                                            }
                                            if (c5231k40.g) {
                                                String str9 = c5231k40.j.a;
                                            } else {
                                                C5731m40 c5731m4010 = c5231k40.j;
                                                long j14 = c5731m4010.t;
                                                if ((j14 > 0 ? bufferInfo2.presentationTimeUs - j14 : bufferInfo2.presentationTimeUs) <= c5231k40.f) {
                                                    String str10 = c5731m4010.a;
                                                    if (c5731m4010.c && (bufferInfo2.flags & 1) != 0) {
                                                        c5231k40.h = true;
                                                    }
                                                } else {
                                                    boolean z6 = c5231k40.c;
                                                    if (!z6 && !c5231k40.h && c5731m4010.c) {
                                                        c5231k40.h = true;
                                                    }
                                                    try {
                                                        if (!c5231k40.h) {
                                                            z3 = true;
                                                            z4 = false;
                                                        } else {
                                                            if ((bufferInfo2.flags & 1) == 0) {
                                                                z5 = false;
                                                                String str11 = c5731m4010.a;
                                                                c5731m4010.g();
                                                                if (i != -9999) {
                                                                    try {
                                                                        c5231k40.j.e.releaseOutputBuffer(i, z5);
                                                                    } catch (MediaCodec.CodecException e) {
                                                                        C5731m40 c5731m4011 = c5231k40.j;
                                                                        c5731m4011.getClass();
                                                                        c5731m4011.b(1, e.getMessage(), e);
                                                                        return;
                                                                    }
                                                                }
                                                                executor3 = executor2;
                                                                if (c5231k40.d) {
                                                                    if ((bufferInfo2.flags & 4) == 0) {
                                                                        C5731m40 c5731m4012 = c5231k40.j;
                                                                        if (!c5731m4012.A || bufferInfo2.presentationTimeUs <= ((Long) c5731m4012.s.getUpper()).longValue()) {
                                                                            return;
                                                                        }
                                                                    }
                                                                    c5231k40.d = true;
                                                                    c5231k40.j.l(new RunnableC3221c3(c5231k40, executor3, w302, 12));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            z4 = false;
                                                            c5231k40.h = false;
                                                            z3 = true;
                                                        }
                                                        P30 p30 = new P30(mediaCodec, i, bufferInfo);
                                                        executor3 = executor2;
                                                        c5231k40.a(p30, w302, executor3);
                                                        if (c5231k40.d) {
                                                        }
                                                    } catch (MediaCodec.CodecException e2) {
                                                        C5731m40 c5731m4013 = c5231k40.j;
                                                        c5731m4013.getClass();
                                                        c5731m4013.b(1, e2.getMessage(), e2);
                                                        return;
                                                    }
                                                    if (!z6) {
                                                        c5231k40.c = z3;
                                                        String str12 = c5731m4010.a;
                                                        SystemClock.uptimeMillis();
                                                        SystemClock.elapsedRealtime();
                                                    }
                                                    long j15 = c5231k40.j.t;
                                                    long j16 = j15 > 0 ? bufferInfo2.presentationTimeUs - j15 : bufferInfo2.presentationTimeUs;
                                                    if (bufferInfo2.presentationTimeUs == j16) {
                                                        bufferInfo = bufferInfo2;
                                                    } else {
                                                        AbstractC9082zT2.h(null, j16 > c5231k40.f ? true : z4);
                                                        bufferInfo = new MediaCodec.BufferInfo();
                                                        bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, j16, bufferInfo2.flags);
                                                    }
                                                    c5231k40.f = bufferInfo.presentationTimeUs;
                                                }
                                            }
                                        } else if (j13 < ((Long) range2.getLower()).longValue()) {
                                            z = false;
                                            z2 = c5231k40.g;
                                            if (z2) {
                                            }
                                            if (z2) {
                                                c5731m40 = c5231k40.j;
                                                String str82 = c5731m40.a;
                                                c5231k40.g = false;
                                                if (c5731m40.c) {
                                                    c5231k40.h = true;
                                                }
                                            }
                                            if (c5231k40.g) {
                                            }
                                        }
                                    }
                                    z = false;
                                    z2 = c5231k40.g;
                                    if (z2) {
                                    }
                                    if (z2) {
                                    }
                                    if (c5231k40.g) {
                                    }
                                } else {
                                    C5731m40 c5731m4014 = c5231k40.j;
                                    String str13 = c5731m4014.a;
                                    if (c5731m4014.u && bufferInfo2.presentationTimeUs >= ((Long) c5731m4014.s.getUpper()).longValue()) {
                                        ScheduledFuture scheduledFuture2 = c5231k40.j.w;
                                        if (scheduledFuture2 != null) {
                                            scheduledFuture2.cancel(true);
                                        }
                                        c5231k40.j.v = Long.valueOf(bufferInfo2.presentationTimeUs);
                                        c5231k40.j.j();
                                        c5231k40.j.u = false;
                                    }
                                }
                            }
                            z5 = false;
                            if (i != -9999) {
                            }
                            executor3 = executor2;
                            if (c5231k40.d) {
                            }
                        }
                        executor2 = executor;
                        w302 = w30;
                        z5 = false;
                        if (i != -9999) {
                        }
                        executor3 = executor2;
                        if (c5231k40.d) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5231k40.j.C)));
                }
        }
    }

    public /* synthetic */ RunnableC2976b40(C5731m40 c5731m40, int i, String str, Throwable th) {
        this.P = c5731m40;
        this.O = i;
        this.Q = str;
        this.R = th;
    }
}
