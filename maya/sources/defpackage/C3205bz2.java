package defpackage;

import android.os.SystemClock;
import java.util.Set;

/* renamed from: bz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3205bz2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ UG1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ TG1 R;
    public final /* synthetic */ QG1 S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3205bz2(UG1 ug1, boolean z, int i, TG1 tg1, QG1 qg1, long j) {
        super(2);
        this.O = ug1;
        this.P = z;
        this.Q = i;
        this.R = tg1;
        this.S = qg1;
        this.T = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0057, code lost:
    
        if (r2 < 10001) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        boolean z;
        int ordinal;
        C5461kz2 c5461kz2 = (C5461kz2) obj;
        long longValue = ((Number) obj2).longValue();
        Set set = C5711lz2.a;
        C3706dz2 c3706dz2 = C3706dz2.a;
        EnumC4710hz2 c = C5711lz2.c(c5461kz2, System.currentTimeMillis() - SystemClock.elapsedRealtime(), C3706dz2.i(), this.P, this.Q);
        this.O.N = c;
        long j = c5461kz2.q;
        this.R.N = longValue - j;
        if (c == EnumC4710hz2.KILLED) {
            long j2 = c5461kz2.A;
            if (j2 > 0 && j2 >= j) {
                long j3 = this.T;
                if (j3 > 0) {
                    long j4 = j3 - j2;
                    if (0 <= j4) {
                    }
                }
                z = true;
                QG1 qg1 = this.S;
                qg1.N = z;
                ordinal = c.ordinal();
                if (ordinal != 2) {
                    if (ordinal == 5) {
                        return C5461kz2.a(c5461kz2, 0L, 0L, 0, 0, 0, 0, 0, c5461kz2.h + 1, 0, 0L, 0L, 0L, 0L, 0L, longValue, 0L, 0L, 0L, 0, longValue, 0L, 0, 0L, 0L, 0L, null, 0L, qg1.N ? longValue : c5461kz2.B, 133676927);
                    }
                    if (ordinal != 6 && ordinal != 7) {
                        return c5461kz2;
                    }
                }
                return C5711lz2.d(c5461kz2, longValue);
            }
        }
        z = false;
        QG1 qg12 = this.S;
        qg12.N = z;
        ordinal = c.ordinal();
        if (ordinal != 2) {
        }
        return C5711lz2.d(c5461kz2, longValue);
    }
}
