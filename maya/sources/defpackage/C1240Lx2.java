package defpackage;

import android.media.AudioTrack;
import android.media.audiofx.EnvironmentalReverb;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;

/* renamed from: Lx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1240Lx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public int T;
    public long U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C1552Ox2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1240Lx2(C1552Ox2 c1552Ox2, CS cs) {
        super(2, cs);
        this.Y = c1552Ox2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1240Lx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1240Lx2 c1240Lx2 = new C1240Lx2(this.Y, cs);
        c1240Lx2.X = obj;
        return c1240Lx2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:172|(5:174|175|176|178|179)|183|(2:214|215)|185|186|187|(6:189|(1:191)|192|(3:198|199|200)|204|(1:206))(1:210)|207|208|209) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:140|(1:142)(1:231)|143|144|145|146|147|(1:149)|150|(1:152)|153|(1:155)(1:227)|156) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:174|175|176|178|179) */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0583, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0584, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x04d4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x04d5, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03c8 A[Catch: all -> 0x03ce, TryCatch #8 {all -> 0x03ce, blocks: (B:95:0x03c4, B:97:0x03c8, B:98:0x03d1), top: B:94:0x03c4 }] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:246:0x066d -> B:9:0x066e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        int i;
        int i2;
        int i3;
        long j;
        long j2;
        EnumC7579tT enumC7579tT;
        int i4;
        final byte[] bArr;
        int i5;
        InterfaceC7329sT interfaceC7329sT2;
        boolean z;
        long j3;
        long j4;
        int i6;
        InterfaceC7329sT interfaceC7329sT3;
        int i7;
        int i8;
        int i9;
        long j5;
        C1552Ox2 c1552Ox2;
        Object obj2;
        boolean z2;
        int intValue;
        Object rk1;
        boolean z3;
        boolean z4;
        long j6;
        long j7;
        EnumC7579tT enumC7579tT2;
        long j8;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        int i10 = this.W;
        ?? r3 = 1;
        r3 = 1;
        boolean z5 = false;
        float f = 0.0f;
        if (i10 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            i = 1;
            i2 = 0;
            i3 = 0;
            j = 0;
            j2 = 0;
        } else if (i10 == 1) {
            i2 = this.T;
            i3 = this.S;
            long j9 = this.V;
            long j10 = this.U;
            i = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            LX2.c(obj);
            j = j10;
            j2 = j9;
            z5 = false;
        } else if (i10 == 2) {
            i2 = this.T;
            i3 = this.S;
            long j11 = this.V;
            long j12 = this.U;
            i = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            LX2.c(obj);
            j = j12;
            j2 = j11;
            enumC7579tT3 = enumC7579tT3;
            r3 = 1;
            z5 = false;
            f = 0.0f;
        } else if (i10 == 3) {
            i2 = this.T;
            i3 = this.S;
            j7 = this.V;
            j6 = this.U;
            i = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            LX2.c(obj);
            enumC7579tT = enumC7579tT3;
            i8 = i2;
            long j13 = j7;
            j = j6;
            j2 = j13;
            if (this.Y.Y.get() < 9600 || System.currentTimeMillis() - j >= 350) {
                int i11 = i8;
                AtomicInteger atomicInteger = AbstractC8766yD0.a;
                AbstractC8766yD0.c("t5", "playback-start prebuffer_ms=" + (j == 0 ? 0L : System.currentTimeMillis() - j));
                if (this.Y.f0) {
                    C1552Ox2 c1552Ox22 = this.Y;
                    AudioTrack audioTrack = c1552Ox22.V;
                    if (audioTrack == null) {
                        i9 = i11;
                        j5 = j2;
                    } else {
                        c1552Ox22.e0(true);
                        long nanoTime = System.nanoTime();
                        try {
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        rk1 = Integer.valueOf(audioTrack.getUnderrunCount());
                        Integer valueOf = Integer.valueOf(c1552Ox22.l2);
                        boolean z6 = rk1 instanceof RK1;
                        Object obj3 = rk1;
                        if (z6) {
                            obj3 = valueOf;
                        }
                        int intValue2 = ((Number) obj3).intValue();
                        i9 = i11;
                        long j14 = ((c1552Ox22.u2 * 1000000000) / c1552Ox22.W) + 500000000;
                        if (intValue2 == c1552Ox22.l2) {
                            long j15 = c1552Ox22.v2;
                            if (j15 == 0 || nanoTime - j15 <= j14) {
                                YG1 yg1 = c1552Ox22.g2;
                                long N = C1552Ox2.N(audioTrack);
                                VG1 vg1 = yg1.c;
                                vg1.f = nanoTime;
                                if (N != Long.MIN_VALUE) {
                                    vg1.g = N;
                                }
                                yg1.a(vg1.b, nanoTime);
                                j5 = j2;
                                c1552Ox22.Y();
                                c1552Ox22.O1 = true;
                            }
                        }
                        c1552Ox22.l2 = intValue2;
                        YG1 yg12 = c1552Ox22.g2;
                        long N2 = C1552Ox2.N(audioTrack);
                        VG1 vg12 = yg12.c;
                        j5 = j2;
                        if (N2 != vg12.k || vg12.l <= 0 || (vg12.n && nanoTime - vg12.m < 750000000)) {
                            if (Math.abs((N2 - vg12.c) - vg12.b) <= 6000) {
                                vg12.b = BU2.f(N2 - vg12.c, 0L);
                            } else {
                                vg12.c = N2 - vg12.b;
                                vg12.e++;
                            }
                            vg12.f = nanoTime;
                            vg12.g = N2;
                            z3 = false;
                        } else {
                            vg12.o++;
                            vg12.f = nanoTime;
                            vg12.g = N2;
                            z3 = true;
                        }
                        yg12.a(z3 ? BU2.m(N2 - vg12.c, 0L, vg12.b) : vg12.b, nanoTime);
                        if (z3) {
                            yg12.m = N2;
                            yg12.n = true;
                        }
                        if (z3) {
                            C1552Ox2.q0("BARGE ref stalled unplayed_ms=" + ((BU2.f(c1552Ox22.g2.c.b - (C1552Ox2.N(audioTrack) - c1552Ox22.g2.c.c), 0L) * 1000) / c1552Ox22.W) + " - placed again with this reply");
                        }
                        c1552Ox22.Y();
                        c1552Ox22.O1 = true;
                    }
                    C1552Ox2 c1552Ox23 = this.Y;
                    synchronized (c1552Ox23.z0) {
                        C5414ko c5414ko = c1552Ox23.z0;
                        long currentTimeMillis = System.currentTimeMillis();
                        z4 = currentTimeMillis - c5414ko.e >= c5414ko.b;
                        c5414ko.e = currentTimeMillis;
                        if (z4) {
                            c5414ko.c = c5414ko.a + currentTimeMillis;
                            c5414ko.d = currentTimeMillis;
                            c5414ko.f = true;
                        }
                    }
                    if (z4) {
                        C1552Ox2 c1552Ox24 = this.Y;
                        synchronized (c1552Ox24.A0) {
                            c1552Ox24.A0.b = 0;
                        }
                    }
                } else {
                    i9 = i11;
                    j5 = j2;
                }
                if (this.Y.k && this.Y.u) {
                    c1552Ox2 = this.Y;
                    if (c1552Ox2.x != c1552Ox2.v && System.currentTimeMillis() - this.Y.v < 1500) {
                        C1552Ox2 c1552Ox25 = this.Y;
                        c1552Ox25.x = c1552Ox25.v;
                        byte[] bArr2 = new byte[14400];
                        try {
                        } catch (Throwable th2) {
                            obj2 = new RK1(th2);
                        }
                        AudioTrack audioTrack2 = this.Y.V;
                        obj2 = new Integer(audioTrack2 == null ? audioTrack2.write(bArr2, 0, 14400) : 0);
                        Integer num = new Integer(0);
                        z2 = obj2 instanceof RK1;
                        Object obj4 = obj2;
                        if (z2) {
                            obj4 = num;
                        }
                        intValue = ((Number) obj4).intValue();
                        if (intValue > 0) {
                            if (this.Y.f1) {
                                this.Y.l1 += intValue;
                            } else {
                                this.Y.k1 += intValue;
                            }
                        }
                    }
                }
                i4 = i9;
                j2 = j5;
                j = 0;
                i = 0;
                bArr = (byte[]) this.Y.X.poll();
                if (bArr == null) {
                    C1552Ox2 c1552Ox26 = this.Y;
                    int length = bArr.length;
                    if (c1552Ox26.b1) {
                        c1552Ox26.b1 = false;
                        c1552Ox26.c1 = c1552Ox26.a1.get() - length;
                        c1552Ox26.d1 = false;
                    }
                    long j16 = c1552Ox26.c1;
                    c1552Ox26.c1 = length + j16;
                    while (true) {
                        C8702xx2 c8702xx2 = (C8702xx2) c1552Ox26.Z0.peek();
                        if (c8702xx2 != null && c8702xx2.a <= j16) {
                            c1552Ox26.Z0.poll();
                            if (c8702xx2.b && !c1552Ox26.d1) {
                                c1552Ox26.n1 = Long.MAX_VALUE;
                            }
                            c1552Ox26.d1 = c8702xx2.b;
                        }
                    }
                    this.Y.r = true;
                    this.Y.D = System.currentTimeMillis();
                    this.Y.Y.updateAndGet(new IntUnaryOperator() { // from class: Kx2
                        @Override // java.util.function.IntUnaryOperator
                        public final int applyAsInt(int i12) {
                            int length2 = i12 - bArr.length;
                            if (length2 < 0) {
                                return 0;
                            }
                            return length2;
                        }
                    });
                    C1640Pt2 c1640Pt2 = this.Y.c;
                    if (c1640Pt2 != null) {
                        c1640Pt2.a(bArr.length, bArr);
                    }
                    C1552Ox2 c1552Ox27 = this.Y;
                    AudioTrack audioTrack3 = c1552Ox27.V;
                    int length2 = bArr.length;
                    if (!c1552Ox27.f1 || audioTrack3 == null) {
                        j4 = j;
                        i6 = i;
                        interfaceC7329sT3 = interfaceC7329sT;
                    } else {
                        c1552Ox27.f1 = false;
                        long j17 = c1552Ox27.g1;
                        j4 = j;
                        if (j17 >= 0) {
                            i6 = i;
                            interfaceC7329sT3 = interfaceC7329sT;
                        } else {
                            i6 = i;
                            interfaceC7329sT3 = interfaceC7329sT;
                            j17 = BU2.f(c1552Ox27.c1 - length2, 0L);
                        }
                        c1552Ox27.h1 = j17;
                        c1552Ox27.i1 = C1552Ox2.N(audioTrack3);
                        c1552Ox27.j1 = 0L;
                        c1552Ox27.k1 = c1552Ox27.l1;
                        c1552Ox27.l1 = 0L;
                        Object rk12 = Long.valueOf(audioTrack3.getBufferSizeInFrames() * 2);
                        boolean z7 = rk12 instanceof RK1;
                        Object obj5 = rk12;
                        if (z7) {
                            obj5 = 0L;
                        }
                        long longValue = ((Number) obj5).longValue();
                        Object obj6 = obj5;
                        if (longValue <= 0) {
                            obj6 = null;
                        }
                        Long l = (Long) obj6;
                        c1552Ox27.m1 = l != null ? l.longValue() : 2 * c1552Ox27.W;
                        c1552Ox27.e1 = c1552Ox27.h1;
                    }
                    long nanoTime2 = System.nanoTime();
                    AudioTrack audioTrack4 = this.Y.V;
                    int write = audioTrack4 != null ? audioTrack4.write(bArr, 0, bArr.length) : -6;
                    if (write > 0) {
                        this.Y.j1 += write;
                    }
                    C1552Ox2 c1552Ox28 = this.Y;
                    C1552Ox2.f(c1552Ox28, c1552Ox28.V);
                    boolean z8 = System.nanoTime() - nanoTime2 > 3000000;
                    if (this.Y.f0) {
                        C1552Ox2 c1552Ox29 = this.Y;
                        C1552Ox2.e(c1552Ox29, bArr, write, c1552Ox29.V, z8);
                    }
                    if (write < 0) {
                        if (i4 == 0) {
                            File file = W5.a;
                            W5.c("AUDIO track write rc=" + write);
                            i4 = 1;
                        }
                        if (write == -6 && i3 == 0) {
                            C1552Ox2 c1552Ox210 = this.Y;
                            AudioTrack audioTrack5 = c1552Ox210.V;
                            C9126ze2 c9126ze2 = c1552Ox210.b0;
                            if (c9126ze2 != null) {
                                EnvironmentalReverb environmentalReverb = (EnvironmentalReverb) c9126ze2.O;
                                environmentalReverb.setEnabled(false);
                                environmentalReverb.release();
                            }
                            c1552Ox210.b0 = null;
                            if (audioTrack5 != null) {
                                audioTrack5.release();
                            }
                            Object rk13 = c1552Ox210.u();
                            if (SK1.a(rk13) == null) {
                                AudioTrack audioTrack6 = (AudioTrack) rk13;
                                c1552Ox210.V = audioTrack6;
                                i7 = 1;
                                c1552Ox210.o2 = true;
                                if (c1552Ox210.z != 0) {
                                    c1552Ox210.z = 0;
                                    c1552Ox210.g("track rebuilt");
                                }
                                c1552Ox210.g1 = -1L;
                                c1552Ox210.f1 = true;
                                if (c1552Ox210.f0 && !c1552Ox210.i0 && !c1552Ox210.y2) {
                                    try {
                                    } catch (Throwable th3) {
                                        c1552Ox210.l("detector", th3);
                                    }
                                    c1552Ox210.s0.b(System.nanoTime());
                                }
                                if (c1552Ox210.c != null) {
                                    c1552Ox210.b0 = JR2.a(audioTrack6.getAudioSessionId());
                                }
                            } else {
                                i7 = 1;
                                c1552Ox210.V = null;
                            }
                            i2 = i4;
                            i3 = i7;
                            this.Y.f.l(new Float(C1552Ox2.i0(bArr.length, bArr)));
                            enumC7579tT3 = enumC7579tT;
                            r3 = i7;
                            i = i6;
                            interfaceC7329sT = interfaceC7329sT3;
                            j = j4;
                            z5 = false;
                            f = 0.0f;
                            j2 = 0;
                        }
                    }
                    i7 = 1;
                    i2 = i4;
                    this.Y.f.l(new Float(C1552Ox2.i0(bArr.length, bArr)));
                    enumC7579tT3 = enumC7579tT;
                    r3 = i7;
                    i = i6;
                    interfaceC7329sT = interfaceC7329sT3;
                    j = j4;
                    z5 = false;
                    f = 0.0f;
                    j2 = 0;
                } else {
                    long j18 = j;
                    i5 = i;
                    interfaceC7329sT2 = interfaceC7329sT;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (j2 == 0) {
                        j2 = currentTimeMillis2;
                    }
                    C1552Ox2 c1552Ox211 = this.Y;
                    C1552Ox2.f(c1552Ox211, c1552Ox211.V);
                    if (currentTimeMillis2 - j2 >= 250) {
                        this.Y.r = false;
                        this.Y.f.l(new Float(0.0f));
                        if (this.Y.X.isEmpty()) {
                            this.Y.Y.set(0);
                            i2 = i4;
                            enumC7579tT3 = enumC7579tT;
                            f = 0.0f;
                            j2 = 0;
                            interfaceC7329sT = interfaceC7329sT2;
                            z5 = false;
                            r3 = 1;
                            i = 1;
                            j = j18;
                        } else {
                            i2 = i4;
                            enumC7579tT3 = enumC7579tT;
                            f = 0.0f;
                            j2 = 0;
                            interfaceC7329sT = interfaceC7329sT2;
                            z5 = false;
                            r3 = 1;
                            i = 1;
                            j = j18;
                        }
                    } else {
                        z = false;
                        this.X = interfaceC7329sT2;
                        this.R = i5;
                        j3 = j18;
                        this.U = j3;
                        this.V = j2;
                        this.S = i3;
                        this.T = i4;
                        this.W = 5;
                        if (AbstractC4040fJ2.d(5L, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i2 = i4;
                        enumC7579tT3 = enumC7579tT;
                        j = j3;
                        i = i5;
                        interfaceC7329sT = interfaceC7329sT2;
                        f = 0.0f;
                        z5 = z;
                        r3 = 1;
                    }
                }
            } else {
                this.X = interfaceC7329sT;
                this.R = i;
                this.U = j;
                this.V = j2;
                this.S = i3;
                this.T = i8;
                this.W = 4;
                int i12 = i8;
                if (AbstractC4040fJ2.d(15L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                i2 = i12;
                enumC7579tT3 = enumC7579tT;
                r3 = 1;
                z5 = false;
                f = 0.0f;
            }
        } else if (i10 == 4) {
            i2 = this.T;
            i3 = this.S;
            long j19 = this.V;
            long j20 = this.U;
            i = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            LX2.c(obj);
            enumC7579tT = enumC7579tT3;
            j = j20;
            j2 = j19;
            enumC7579tT3 = enumC7579tT;
            r3 = 1;
            z5 = false;
            f = 0.0f;
        } else {
            if (i10 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.T;
            int i13 = this.S;
            long j21 = this.V;
            long j22 = this.U;
            int i14 = this.R;
            InterfaceC7329sT interfaceC7329sT4 = (InterfaceC7329sT) this.X;
            LX2.c(obj);
            z = false;
            interfaceC7329sT2 = interfaceC7329sT4;
            j3 = j22;
            i5 = i14;
            enumC7579tT = enumC7579tT3;
            j2 = j21;
            i3 = i13;
            enumC7579tT3 = enumC7579tT;
            j = j3;
            i = i5;
            interfaceC7329sT = interfaceC7329sT2;
            f = 0.0f;
            z5 = z;
            r3 = 1;
        }
        while (AbstractC5815mP0.d(interfaceC7329sT)) {
            if (this.Y.f0) {
                this.Y.e0(z5);
            }
            if (this.Y.y2) {
                this.Y.r = r3;
                this.Y.D = System.currentTimeMillis();
                C1552Ox2 c1552Ox212 = this.Y;
                if (!c1552Ox212.m2) {
                    c1552Ox212.m2 = r3;
                    c1552Ox212.f.l(new Float(f));
                }
                this.X = interfaceC7329sT;
                this.R = i;
                this.U = j;
                this.V = j2;
                this.S = i3;
                this.T = i2;
                this.W = r3 == true ? 1 : 0;
                r3 = r3;
                if (AbstractC4040fJ2.d(5L, this) == enumC7579tT3) {
                    return enumC7579tT3;
                }
                z5 = false;
                while (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
            } else {
                C1552Ox2 c1552Ox213 = this.Y;
                c1552Ox213.m2 = false;
                if (i == 0) {
                    enumC7579tT = enumC7579tT3;
                    i4 = i2;
                    bArr = (byte[]) this.Y.X.poll();
                    if (bArr == null) {
                    }
                    while (AbstractC5815mP0.d(interfaceC7329sT)) {
                    }
                } else if (c1552Ox213.Y.get() == 0) {
                    this.Y.r = false;
                    this.Y.f.l(new Float(f));
                    C1552Ox2 c1552Ox214 = this.Y;
                    if (!c1552Ox214.u || c1552Ox214.E2) {
                        enumC7579tT2 = enumC7579tT3;
                        j8 = j2;
                    } else {
                        long currentTimeMillis3 = System.currentTimeMillis();
                        enumC7579tT2 = enumC7579tT3;
                        j8 = j2;
                        if (currentTimeMillis3 - Math.max(Math.max(c1552Ox214.D, c1552Ox214.C), Math.max(c1552Ox214.F, c1552Ox214.v)) >= 5000 && (!c1552Ox214.H2 || currentTimeMillis3 - c1552Ox214.K2 >= 2000)) {
                            c1552Ox214.S("quiet", false);
                        }
                    }
                    C1552Ox2 c1552Ox215 = this.Y;
                    C1552Ox2.f(c1552Ox215, c1552Ox215.V);
                    this.X = interfaceC7329sT;
                    this.R = i;
                    this.U = j;
                    j2 = j8;
                    this.V = j2;
                    this.S = i3;
                    this.T = i2;
                    this.W = 2;
                    EnumC7579tT enumC7579tT4 = enumC7579tT2;
                    if (AbstractC4040fJ2.d(10L, this) == enumC7579tT4) {
                        return enumC7579tT4;
                    }
                    enumC7579tT3 = enumC7579tT4;
                    r3 = 1;
                    z5 = false;
                    f = 0.0f;
                } else {
                    enumC7579tT = enumC7579tT3;
                    if (j == 0) {
                        long currentTimeMillis4 = System.currentTimeMillis();
                        C1552Ox2 c1552Ox216 = this.Y;
                        this.X = interfaceC7329sT;
                        this.R = i;
                        this.U = currentTimeMillis4;
                        this.V = j2;
                        this.S = i3;
                        this.T = i2;
                        this.W = 3;
                        if (C1552Ox2.d(c1552Ox216, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        j7 = j2;
                        j6 = currentTimeMillis4;
                        i8 = i2;
                        long j132 = j7;
                        j = j6;
                        j2 = j132;
                        if (this.Y.Y.get() < 9600) {
                        }
                        int i112 = i8;
                        AtomicInteger atomicInteger2 = AbstractC8766yD0.a;
                        if (j == 0) {
                        }
                        AbstractC8766yD0.c("t5", "playback-start prebuffer_ms=" + (j == 0 ? 0L : System.currentTimeMillis() - j));
                        if (this.Y.f0) {
                        }
                        if (this.Y.k) {
                            c1552Ox2 = this.Y;
                            if (c1552Ox2.x != c1552Ox2.v) {
                                C1552Ox2 c1552Ox252 = this.Y;
                                c1552Ox252.x = c1552Ox252.v;
                                byte[] bArr22 = new byte[14400];
                                AudioTrack audioTrack22 = this.Y.V;
                                obj2 = new Integer(audioTrack22 == null ? audioTrack22.write(bArr22, 0, 14400) : 0);
                                Integer num2 = new Integer(0);
                                z2 = obj2 instanceof RK1;
                                Object obj42 = obj2;
                                if (z2) {
                                }
                                intValue = ((Number) obj42).intValue();
                                if (intValue > 0) {
                                }
                            }
                        }
                        i4 = i9;
                        j2 = j5;
                        j = 0;
                        i = 0;
                        bArr = (byte[]) this.Y.X.poll();
                        if (bArr == null) {
                        }
                        while (AbstractC5815mP0.d(interfaceC7329sT)) {
                        }
                    } else {
                        i8 = i2;
                        if (this.Y.Y.get() < 9600) {
                        }
                        int i1122 = i8;
                        AtomicInteger atomicInteger22 = AbstractC8766yD0.a;
                        if (j == 0) {
                        }
                        AbstractC8766yD0.c("t5", "playback-start prebuffer_ms=" + (j == 0 ? 0L : System.currentTimeMillis() - j));
                        if (this.Y.f0) {
                        }
                        if (this.Y.k) {
                        }
                        i4 = i9;
                        j2 = j5;
                        j = 0;
                        i = 0;
                        bArr = (byte[]) this.Y.X.poll();
                        if (bArr == null) {
                        }
                        while (AbstractC5815mP0.d(interfaceC7329sT)) {
                        }
                    }
                }
            }
        }
        return C0589Fq2.a;
    }
}
