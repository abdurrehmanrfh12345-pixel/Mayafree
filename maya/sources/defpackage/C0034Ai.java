package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: Ai, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0034Ai implements J92 {
    public final List N;
    public final C2456Xp2 O;
    public final C4526hF2 P;
    public final InterfaceC0543Ff0 Q;
    public final C2856ab R;
    public final C3419cq1 S;
    public boolean T = true;

    public C0034Ai(List list, Object obj, C2456Xp2 c2456Xp2, C4526hF2 c4526hF2, InterfaceC0543Ff0 interfaceC0543Ff0, C2856ab c2856ab) {
        this.N = list;
        this.O = c2456Xp2;
        this.P = c4526hF2;
        this.Q = interfaceC0543Ff0;
        this.R = c2856ab;
        this.S = AbstractC6217o03.g(obj, C7562tO2.d0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068 A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0036, B:16:0x0068, B:18:0x0076, B:24:0x009b, B:26:0x00a9, B:30:0x00c3), top: B:11:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0036, B:16:0x0068, B:18:0x0076, B:24:0x009b, B:26:0x00a9, B:30:0x00c3), top: B:11:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3 A[Catch: all -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0036, B:16:0x0068, B:18:0x0076, B:24:0x009b, B:26:0x00a9, B:30:0x00c3), top: B:11:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0074 -> B:14:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d4 -> B:13:0x00d7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs) {
        C8639xi c8639xi;
        int i;
        C0034Ai c0034Ai;
        List list;
        int size;
        int i2;
        List list2;
        C7045rK1 c7045rK1;
        if (cs instanceof C8639xi) {
            c8639xi = (C8639xi) cs;
            int i3 = c8639xi.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8639xi.X = i3 - Integer.MIN_VALUE;
                Object obj = c8639xi.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8639xi.X;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                CS cs2 = null;
                int i4 = 2;
                if (i != 0) {
                    LX2.c(obj);
                    try {
                        list = this.N;
                        size = list.size();
                        c0034Ai = this;
                        i2 = 0;
                        if (i2 < size) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        c0034Ai = this;
                    }
                } else if (i == 1) {
                    size = c8639xi.U;
                    i2 = c8639xi.T;
                    C7045rK1 c7045rK12 = c8639xi.S;
                    List list3 = c8639xi.R;
                    C0034Ai c0034Ai2 = c8639xi.Q;
                    try {
                        LX2.c(obj);
                        c7045rK1 = c7045rK12;
                        list2 = list3;
                        c0034Ai = c0034Ai2;
                        if (obj == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c0034Ai = c0034Ai2;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    size = c8639xi.U;
                    i2 = c8639xi.T;
                    list2 = c8639xi.R;
                    c0034Ai = c8639xi.Q;
                    try {
                        LX2.c(obj);
                        list = list2;
                        i2++;
                        if (i2 < size) {
                            C7045rK1 c7045rK13 = (C7045rK1) list.get(i2);
                            if (AbstractC2819aR2.q(c7045rK13.e, i4)) {
                                C4526hF2 c4526hF2 = c0034Ai.P;
                                C2856ab c2856ab = c0034Ai.R;
                                Z6 z6 = new Z6(c0034Ai, c7045rK13, cs2, 3);
                                c8639xi.Q = c0034Ai;
                                c8639xi.R = list;
                                c8639xi.S = c7045rK13;
                                c8639xi.T = i2;
                                c8639xi.U = size;
                                c8639xi.X = 1;
                                Object O = c4526hF2.O(c7045rK13, c2856ab, z6, c8639xi);
                                if (O == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                list2 = list;
                                obj = O;
                                c7045rK1 = c7045rK13;
                                if (obj == null) {
                                    C2456Xp2 c2456Xp2 = c0034Ai.O;
                                    Object d = AbstractC4072fR2.d(c2456Xp2.d, obj, c7045rK1, c2456Xp2.b, c2456Xp2.c);
                                    C3419cq1 c3419cq1 = c0034Ai.S;
                                    c3419cq1.setValue(d);
                                    boolean g = AbstractC3599dY2.g(c8639xi.O);
                                    c0034Ai.T = false;
                                    c0034Ai.Q.l(new C2664Zp2(c3419cq1.getValue(), g));
                                    return c0589Fq2;
                                }
                                c8639xi.Q = c0034Ai;
                                c8639xi.R = list2;
                                c8639xi.S = null;
                                c8639xi.T = i2;
                                c8639xi.U = size;
                                i4 = 2;
                                c8639xi.X = 2;
                                if (HU2.d(c8639xi) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                list = list2;
                            }
                            i2++;
                            if (i2 < size) {
                                boolean g2 = AbstractC3599dY2.g(c8639xi.O);
                                c0034Ai.T = false;
                                c0034Ai.Q.l(new C2664Zp2(c0034Ai.S.getValue(), g2));
                                return c0589Fq2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                boolean g3 = AbstractC3599dY2.g(c8639xi.O);
                c0034Ai.T = false;
                c0034Ai.Q.l(new C2664Zp2(c0034Ai.S.getValue(), g3));
                throw th;
            }
        }
        c8639xi = new C8639xi(this, cs);
        Object obj2 = c8639xi.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8639xi.X;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        CS cs22 = null;
        int i42 = 2;
        if (i != 0) {
        }
        boolean g32 = AbstractC3599dY2.g(c8639xi.O);
        c0034Ai.T = false;
        c0034Ai.Q.l(new C2664Zp2(c0034Ai.S.getValue(), g32));
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(C7045rK1 c7045rK1, CS cs) {
        C8889yi c8889yi;
        int i;
        Object obj;
        InterfaceC5580lT interfaceC5580lT;
        try {
            if (cs instanceof C8889yi) {
                c8889yi = (C8889yi) cs;
                int i2 = c8889yi.T;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c8889yi.T = i2 - Integer.MIN_VALUE;
                    Object obj2 = c8889yi.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c8889yi.T;
                    obj = null;
                    interfaceC5580lT = c8889yi.O;
                    if (i != 0) {
                        LX2.c(obj2);
                        C9139zi c9139zi = new C9139zi(this, c7045rK1, null);
                        c8889yi.Q = c7045rK1;
                        c8889yi.T = 1;
                        obj2 = AbstractC6067nP2.e(15000L, c9139zi, c8889yi);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c7045rK1 = c8889yi.Q;
                        LX2.c(obj2);
                    }
                    obj = obj2;
                    return obj;
                }
            }
            if (i != 0) {
            }
            obj = obj2;
            return obj;
        } catch (CancellationException e) {
            if (AbstractC3599dY2.g(interfaceC5580lT)) {
                return obj;
            }
            throw e;
        } catch (Exception e2) {
            InterfaceC6080nT interfaceC6080nT = (InterfaceC6080nT) interfaceC5580lT.P(C7562tO2.Q);
            if (interfaceC6080nT == null) {
                return obj;
            }
            interfaceC6080nT.R(interfaceC5580lT, new IllegalStateException("Unable to load font " + c7045rK1, e2));
            return obj;
        }
        c8889yi = new C8889yi(this, cs);
        Object obj22 = c8889yi.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8889yi.T;
        obj = null;
        interfaceC5580lT = c8889yi.O;
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return this.S.getValue();
    }
}
