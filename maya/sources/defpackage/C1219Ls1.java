package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import java.util.ArrayList;

/* renamed from: Ls1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1219Ls1 implements InterfaceC6146nj1 {
    public static final short[] S = new short[0];
    public Object N;
    public long O;
    public long P;
    public int Q;
    public final Object R;

    public C1219Ls1(C0559Fj0 c0559Fj0, int i, C6374oe c6374oe, long j, long j2) {
        this.R = c0559Fj0;
        this.Q = i;
        this.N = c6374oe;
        this.O = j;
        this.P = j2;
    }

    public static int a(C6792qJ1 c6792qJ1, long j, int i, long j2) {
        if (j <= 0) {
            return 0;
        }
        if (!c6792qJ1.d) {
            return (int) Math.min(j / j2, i);
        }
        long j3 = c6792qJ1.c;
        return j >= j3 ? i : (int) ((i * j) / j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BP g(C7284sH2 c7284sH2, a aVar, int i) {
        C6583pT2 c6583pT2 = aVar.u;
        BP bp = c6583pT2 == null ? null : c6583pT2.Q;
        if (bp != null && bp.O) {
            int[] iArr = bp.Q;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = bp.S;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                }
                if (c7284sH2.l >= bp.R) {
                    return bp;
                }
                return null;
            }
            while (i2 < iArr.length) {
                if (iArr[i2] != i) {
                    i2++;
                } else if (c7284sH2.l >= bp.R) {
                }
            }
        }
        return null;
    }

    public synchronized void b(long j) {
        this.O = j * 1000;
        this.N = null;
        ((ArrayList) this.R).clear();
    }

    public long c() {
        long j;
        synchronized (this.N) {
            j = (this.O * 1000) / 16000;
        }
        return j;
    }

    public synchronized void d(C8237w6 c8237w6) {
        if (c8237w6 != this.N) {
            return;
        }
        C6792qJ1 c6792qJ1 = (C6792qJ1) SK.T((ArrayList) this.R);
        if (c6792qJ1 == null) {
            return;
        }
        if (c6792qJ1.d) {
            return;
        }
        c6792qJ1.d = true;
        if (c6792qJ1.c > 0 && c6792qJ1.a.length() > 0) {
            this.P += c6792qJ1.c;
            this.Q += c6792qJ1.a.length();
        }
    }

    public short[] e(long j, long j2) {
        synchronized (this.N) {
            long j3 = 16000;
            long m = BU2.m((j * j3) / 1000, Math.max(this.P, this.O - this.Q), this.O);
            int m2 = (int) (BU2.m((j3 * j2) / 1000, m, this.O) - m);
            if (m2 <= 0) {
                return S;
            }
            short[] sArr = new short[m2];
            int i = this.Q;
            int i2 = (int) (m % i);
            int min = Math.min(m2, i - i2);
            System.arraycopy((short[]) this.R, i2, sArr, 0, min);
            if (m2 > min) {
                System.arraycopy((short[]) this.R, 0, sArr, min, m2 - min);
            }
            return sArr;
        }
    }

    public void f(int i, byte[] bArr) {
        int i2 = i / 2;
        if (i2 <= 0) {
            return;
        }
        short[] sArr = new short[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 2;
            sArr[i3] = (short) ((bArr[i4 + 1] << 8) | (bArr[i4] & 255));
        }
        if (i2 <= 0) {
            return;
        }
        synchronized (this.N) {
            try {
                int i5 = this.Q;
                int i6 = i2 > i5 ? i2 - i5 : 0;
                int i7 = i2 - i6;
                int i8 = (int) ((this.O + i6) % i5);
                int min = Math.min(i7, i5 - i8);
                System.arraycopy(sArr, i6, (short[]) this.R, i8, min);
                if (i7 > min) {
                    System.arraycopy(sArr, i6 + min, (short[]) this.R, 0, i7 - min);
                }
                this.O += i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC6146nj1
    public void i(C2966b13 c2966b13) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j;
        int i7;
        if (((C0559Fj0) this.R).a()) {
            C5053jM1 c5053jM1 = (C5053jM1) C4804iM1.y().O;
            if (c5053jM1 == null || c5053jM1.O) {
                C7284sH2 c7284sH2 = (C7284sH2) ((C0559Fj0) this.R).j.get((C6374oe) this.N);
                if (c7284sH2 != null) {
                    InterfaceC1469Od interfaceC1469Od = c7284sH2.b;
                    if (interfaceC1469Od instanceof a) {
                        a aVar = (a) interfaceC1469Od;
                        long j2 = 0;
                        boolean z = this.O > 0;
                        int i8 = aVar.p;
                        if (c5053jM1 != null) {
                            z &= c5053jM1.P;
                            int i9 = c5053jM1.Q;
                            int i10 = c5053jM1.R;
                            i = c5053jM1.N;
                            if (aVar.u != null && !aVar.f()) {
                                BP g = g(c7284sH2, aVar, this.Q);
                                if (g == null) {
                                    return;
                                }
                                boolean z2 = g.P && this.O > 0;
                                i10 = g.R;
                                z = z2;
                            }
                            i3 = i9;
                            i2 = i10;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        C0559Fj0 c0559Fj0 = (C0559Fj0) this.R;
                        if (c2966b13.f()) {
                            i5 = 0;
                            i6 = 0;
                        } else {
                            if (c2966b13.d) {
                                i5 = 100;
                            } else {
                                Exception c = c2966b13.c();
                                if (c instanceof C5874me) {
                                    Status status = ((C5874me) c).N;
                                    i4 = status.N;
                                    C8313wP c8313wP = status.Q;
                                    if (c8313wP != null) {
                                        i6 = c8313wP.O;
                                        i5 = i4;
                                    }
                                } else {
                                    i4 = 101;
                                }
                                i5 = i4;
                            }
                            i6 = -1;
                        }
                        if (z) {
                            long j3 = this.O;
                            long j4 = this.P;
                            long currentTimeMillis = System.currentTimeMillis();
                            i7 = (int) (SystemClock.elapsedRealtime() - j4);
                            j = j3;
                            j2 = currentTimeMillis;
                        } else {
                            j = 0;
                            i7 = -1;
                        }
                        c0559Fj0.getClass();
                        AH2 ah2 = new AH2(new K91(this.Q, i5, i6, j, j2, null, null, i8, i7), i, i3, i2);
                        ZH2 zh2 = c0559Fj0.m;
                        zh2.sendMessage(zh2.obtainMessage(18, ah2));
                    }
                }
            }
        }
    }

    public C1219Ls1(int i) {
        switch (i) {
            case 1:
                this.R = new ArrayList();
                return;
            default:
                this.Q = 240000;
                this.R = new short[240000];
                this.N = new Object();
                return;
        }
    }
}
