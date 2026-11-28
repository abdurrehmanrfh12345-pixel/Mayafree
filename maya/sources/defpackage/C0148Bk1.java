package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Bk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0148Bk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ C0460Ek1 V;
    public final /* synthetic */ J40 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0148Bk1(InterfaceC0439Ef0 interfaceC0439Ef0, C0460Ek1 c0460Ek1, J40 j40, Object obj, String str, String str2, CS cs) {
        super(2, cs);
        this.U = interfaceC0439Ef0;
        this.V = c0460Ek1;
        this.W = j40;
        this.X = obj;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0148Bk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0148Bk1 c0148Bk1 = new C0148Bk1(this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
        c0148Bk1.T = obj;
        return c0148Bk1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x025a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [Sz0] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ?? r3;
        Object obj2;
        F82 f82;
        CancellationException cancellationException;
        String str;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        String str2;
        long j;
        String str3;
        Object V;
        Object e;
        Object obj3;
        C0460Ek1 c0460Ek1;
        String str4;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        ?? r1 = this.S;
        try {
            if (r1 == 0) {
                LX2.c(obj);
                F82 d = KX2.d((InterfaceC7329sT) this.T, null, 0, new C0044Ak1(this.U, this.V, this.X, null), 3);
                try {
                    if (((Boolean) this.U.a()).booleanValue()) {
                        try {
                            C3996f82 e2 = C0460Ek1.e(this.V, "a live session has the speaker");
                            d.g(null);
                            C0460Ek1 c0460Ek12 = this.V;
                            Object obj4 = c0460Ek12.l;
                            String str5 = this.Y;
                            synchronized (obj4) {
                            }
                            return e2;
                        } catch (CancellationException e3) {
                            e = e3;
                            throw e;
                        } catch (Exception e4) {
                            e = e4;
                            interfaceC1974Sz0 = d;
                            cancellationException = null;
                            str = "threw ";
                            e = C0460Ek1.e(this.V, str.concat(e.getClass().getSimpleName()));
                            interfaceC1974Sz0.g(cancellationException);
                            C0460Ek1 c0460Ek13 = this.V;
                            obj3 = c0460Ek13.l;
                            String str6 = this.Y;
                            synchronized (obj3) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            interfaceC1974Sz0 = d;
                            r1 = 0;
                            r3 = interfaceC1974Sz0;
                            r3.g(r1);
                            C0460Ek1 c0460Ek14 = this.V;
                            obj2 = c0460Ek14.l;
                            String str7 = this.Y;
                            synchronized (obj2) {
                            }
                        }
                    } else {
                        long longValue = ((Number) this.V.i.a()).longValue();
                        UG ug = UG.Z;
                        E40 e40 = this.V.b;
                        J40 j40 = this.W;
                        Object obj5 = this.X;
                        try {
                            str2 = this.Y;
                            this.T = d;
                            this.R = longValue;
                            this.S = 1;
                            j = longValue;
                            f82 = d;
                            str = "threw ";
                            str3 = "TTS ok via hunter-ondevice in ";
                        } catch (CancellationException e5) {
                            e = e5;
                            f82 = d;
                        } catch (Exception e6) {
                            e = e6;
                            f82 = d;
                            str = "threw ";
                        } catch (Throwable th2) {
                            th = th2;
                            f82 = d;
                        }
                        try {
                            V = ug.V(e40, j40, obj5, str2, "neutral", 10000L, 20000L, this);
                            if (V == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC1974Sz0 = f82;
                        } catch (CancellationException e7) {
                            e = e7;
                            throw e;
                        } catch (Exception e8) {
                            e = e8;
                            cancellationException = null;
                            interfaceC1974Sz0 = f82;
                            e = C0460Ek1.e(this.V, str.concat(e.getClass().getSimpleName()));
                            interfaceC1974Sz0.g(cancellationException);
                            C0460Ek1 c0460Ek132 = this.V;
                            obj3 = c0460Ek132.l;
                            String str62 = this.Y;
                            synchronized (obj3) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = 0;
                            r3 = f82;
                            r3.g(r1);
                            C0460Ek1 c0460Ek142 = this.V;
                            obj2 = c0460Ek142.l;
                            String str72 = this.Y;
                            synchronized (obj2) {
                            }
                        }
                    }
                } catch (CancellationException e9) {
                    e = e9;
                    f82 = d;
                } catch (Exception e10) {
                    e = e10;
                    f82 = d;
                    cancellationException = null;
                    str = "threw ";
                } catch (Throwable th4) {
                    th = th4;
                    f82 = d;
                    r1 = 0;
                }
            } else {
                if (r1 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = this.R;
                interfaceC1974Sz0 = (InterfaceC1974Sz0) this.T;
                try {
                    LX2.c(obj);
                    j = j2;
                    str = "threw ";
                    V = obj;
                    str3 = "TTS ok via hunter-ondevice in ";
                    interfaceC1974Sz0 = interfaceC1974Sz0;
                } catch (CancellationException e11) {
                    e = e11;
                    throw e;
                } catch (Exception e12) {
                    e = e12;
                    cancellationException = null;
                    str = "threw ";
                    e = C0460Ek1.e(this.V, str.concat(e.getClass().getSimpleName()));
                    interfaceC1974Sz0.g(cancellationException);
                    C0460Ek1 c0460Ek1322 = this.V;
                    obj3 = c0460Ek1322.l;
                    String str622 = this.Y;
                    synchronized (obj3) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r1 = 0;
                    r3 = interfaceC1974Sz0;
                    r3.g(r1);
                    C0460Ek1 c0460Ek1422 = this.V;
                    obj2 = c0460Ek1422.l;
                    String str722 = this.Y;
                    synchronized (obj2) {
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            InterfaceC2015Tj1 interfaceC2015Tj1 = (InterfaceC2015Tj1) V;
            long longValue2 = ((Number) this.V.i.a()).longValue() - j;
            if (interfaceC2015Tj1 instanceof C1807Rj1) {
                byte[] bArr = ((C1807Rj1) interfaceC2015Tj1).a.a;
                int i = ((C1807Rj1) interfaceC2015Tj1).a.b;
                e = new C3495d82(bArr, i);
                this.V.f.i(this.Y, this.Z, e);
                this.V.j.l(str3 + longValue2 + "ms (" + (((bArr.length / 2) * 1000) / i) + "ms of audio)");
            } else if (TX2.b(interfaceC2015Tj1, C1495Oj1.a)) {
                e = C0460Ek1.e(this.V, "the voice was still loading after " + longValue2 + "ms");
            } else if (interfaceC2015Tj1 instanceof C1599Pj1) {
                C0460Ek1.c(this.V, ((C1599Pj1) interfaceC2015Tj1).a.b(), ((C1599Pj1) interfaceC2015Tj1).a.a().c);
                e = new C3996f82(((C1599Pj1) interfaceC2015Tj1).a.b());
            } else if (interfaceC2015Tj1 instanceof C1911Sj1) {
                e = C0460Ek1.e(this.V, "the voice would not read it (latin=" + ((C1911Sj1) interfaceC2015Tj1).a + ")");
            } else {
                if (!(interfaceC2015Tj1 instanceof C1703Qj1)) {
                    cancellationException = null;
                    try {
                        throw new RuntimeException();
                    } catch (CancellationException e13) {
                        throw e13;
                    } catch (Exception e14) {
                        e = e14;
                        e = C0460Ek1.e(this.V, str.concat(e.getClass().getSimpleName()));
                        interfaceC1974Sz0.g(cancellationException);
                        C0460Ek1 c0460Ek13222 = this.V;
                        obj3 = c0460Ek13222.l;
                        String str6222 = this.Y;
                        synchronized (obj3) {
                            return e;
                        }
                    }
                }
                e = C0460Ek1.e(this.V, "ended early (" + AbstractC1564Pa2.p0(60, ((C1703Qj1) interfaceC2015Tj1).a) + ")");
            }
            interfaceC1974Sz0.g(null);
            c0460Ek1 = this.V;
            obj3 = c0460Ek1.l;
            str4 = this.Y;
        } catch (CancellationException e15) {
            throw e15;
        } catch (Exception e16) {
            e = e16;
            cancellationException = null;
        } catch (Throwable th7) {
            th = th7;
            r1 = 0;
            r3 = interfaceC1974Sz0;
            r3.g(r1);
            C0460Ek1 c0460Ek14222 = this.V;
            obj2 = c0460Ek14222.l;
            String str7222 = this.Y;
            synchronized (obj2) {
            }
            throw th;
        }
        synchronized (obj3) {
            return e;
        }
    }
}
