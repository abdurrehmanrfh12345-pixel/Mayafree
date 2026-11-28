package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Range;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final /* synthetic */ class Z30 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C5731m40 O;
    public final /* synthetic */ long P;

    public /* synthetic */ Z30(C5731m40 c5731m40, long j, int i) {
        this.N = i;
        this.O = c5731m40;
        this.P = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C5731m40 c5731m40 = this.O;
                switch (AbstractC8195vw.C(c5731m40.C)) {
                    case 0:
                    case 2:
                    case 3:
                    case 5:
                    case 7:
                        return;
                    case 1:
                        long j = this.P;
                        AbstractC5285kH2.i(j);
                        c5731m40.o.addLast(Range.create(Long.valueOf(j), Long.MAX_VALUE));
                        c5731m40.i(3);
                        return;
                    case 4:
                        c5731m40.i(6);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m40.C)));
                }
            default:
                C5731m40 c5731m402 = this.O;
                int C = AbstractC8195vw.C(c5731m402.C);
                MediaCodec mediaCodec = c5731m402.e;
                long j2 = this.P;
                S30 s30 = c5731m402.f;
                switch (C) {
                    case 0:
                        c5731m402.v = null;
                        AbstractC5285kH2.i(j2);
                        try {
                            if (c5731m402.y) {
                                c5731m402.h();
                            }
                            c5731m402.s = Range.create(Long.valueOf(j2), Long.MAX_VALUE);
                            mediaCodec.start();
                            if (s30 instanceof C4480h40) {
                                ((C4480h40) s30).a(true);
                            }
                            c5731m402.i(2);
                            return;
                        } catch (MediaCodec.CodecException e) {
                            c5731m402.b(1, e.getMessage(), e);
                            return;
                        }
                    case 1:
                    case 4:
                    case 7:
                        return;
                    case 2:
                        c5731m402.v = null;
                        ArrayDeque arrayDeque = c5731m402.o;
                        Range range = (Range) arrayDeque.removeLast();
                        AbstractC9082zT2.h("There should be a \"pause\" before \"resume\"", range != null && ((Long) range.getUpper()).longValue() == Long.MAX_VALUE);
                        Long l = (Long) range.getLower();
                        long longValue = l.longValue();
                        arrayDeque.addLast(Range.create(l, Long.valueOf(j2)));
                        AbstractC5285kH2.i(j2);
                        AbstractC5285kH2.i(j2 - longValue);
                        boolean z = c5731m402.c;
                        if ((z || KX.a.b(C2009Ti.class) == null) && (!z || KX.a.b(C1436Nu2.class) == null)) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("drop-input-frames", 0);
                            mediaCodec.setParameters(bundle);
                            if (s30 instanceof C4480h40) {
                                ((C4480h40) s30).a(true);
                            }
                        }
                        if (z) {
                            c5731m402.g();
                        }
                        c5731m402.i(2);
                        return;
                    case 3:
                    case 5:
                        c5731m402.i(5);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(AbstractC3830eU.s(c5731m402.C)));
                }
        }
    }
}
