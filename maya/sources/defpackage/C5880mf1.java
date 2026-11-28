package defpackage;

import java.util.Iterator;

/* renamed from: mf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5880mf1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AO P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5880mf1(AO ao, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, int i) {
        super(1);
        this.O = i;
        this.P = ao;
        this.Q = interfaceC0543Ff0;
        this.R = interfaceC0543Ff02;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[LOOP:0: B:6:0x0032->B:22:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[LOOP:1: B:30:0x0072->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[LOOP:2: B:55:0x00ce->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[LOOP:3: B:78:0x010e->B:93:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        W40 w40;
        W40 w402;
        C6489p60 c6489p60;
        C6489p60 c6489p602;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.Q;
        Object obj2 = null;
        AO ao = this.P;
        switch (this.O) {
            case 0:
                C3115bd c3115bd = (C3115bd) obj;
                C9059zO c9059zO = (C9059zO) ((C1995Te1) c3115bd.c()).O;
                boolean booleanValue = ((Boolean) ao.c.getValue()).booleanValue();
                C0644Ge1 c0644Ge1 = C0644Ge1.U;
                if (booleanValue) {
                    int i = AbstractC3876ef1.V;
                    Iterator it = XT1.h(c9059zO, c0644Ge1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) it.next();
                            if (abstractC3876ef1 instanceof C9059zO) {
                                InterfaceC0543Ff0 interfaceC0543Ff03 = ((C9059zO) abstractC3876ef1).Z;
                                if (interfaceC0543Ff03 != null) {
                                    w402 = (W40) interfaceC0543Ff03.l(c3115bd);
                                    if (w402 == null) {
                                        obj2 = w402;
                                    }
                                }
                            } else if (abstractC3876ef1 instanceof C8559xO) {
                                ((C8559xO) abstractC3876ef1).getClass();
                            }
                            w402 = null;
                            if (w402 == null) {
                            }
                        }
                    }
                    return obj2 == null ? (W40) interfaceC0543Ff02.l(c3115bd) : obj2;
                }
                int i2 = AbstractC3876ef1.V;
                Iterator it2 = XT1.h(c9059zO, c0644Ge1).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        AbstractC3876ef1 abstractC3876ef12 = (AbstractC3876ef1) it2.next();
                        if (abstractC3876ef12 instanceof C9059zO) {
                            InterfaceC0543Ff0 interfaceC0543Ff04 = ((C9059zO) abstractC3876ef12).X;
                            if (interfaceC0543Ff04 != null) {
                                w40 = (W40) interfaceC0543Ff04.l(c3115bd);
                                if (w40 == null) {
                                    obj2 = w40;
                                }
                            }
                        } else if (abstractC3876ef12 instanceof C8559xO) {
                            ((C8559xO) abstractC3876ef12).getClass();
                        }
                        w40 = null;
                        if (w40 == null) {
                        }
                    }
                }
                return obj2 == null ? (W40) interfaceC0543Ff0.l(c3115bd) : obj2;
            default:
                C3115bd c3115bd2 = (C3115bd) obj;
                C9059zO c9059zO2 = (C9059zO) ((C1995Te1) c3115bd2.a()).O;
                boolean booleanValue2 = ((Boolean) ao.c.getValue()).booleanValue();
                C0644Ge1 c0644Ge12 = C0644Ge1.U;
                if (booleanValue2) {
                    int i3 = AbstractC3876ef1.V;
                    Iterator it3 = XT1.h(c9059zO2, c0644Ge12).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            AbstractC3876ef1 abstractC3876ef13 = (AbstractC3876ef1) it3.next();
                            if (abstractC3876ef13 instanceof C9059zO) {
                                InterfaceC0543Ff0 interfaceC0543Ff05 = ((C9059zO) abstractC3876ef13).a0;
                                if (interfaceC0543Ff05 != null) {
                                    c6489p602 = (C6489p60) interfaceC0543Ff05.l(c3115bd2);
                                    if (c6489p602 == null) {
                                        obj2 = c6489p602;
                                    }
                                }
                            } else if (abstractC3876ef13 instanceof C8559xO) {
                                ((C8559xO) abstractC3876ef13).getClass();
                            }
                            c6489p602 = null;
                            if (c6489p602 == null) {
                            }
                        }
                    }
                    return obj2 == null ? (C6489p60) interfaceC0543Ff02.l(c3115bd2) : obj2;
                }
                int i4 = AbstractC3876ef1.V;
                Iterator it4 = XT1.h(c9059zO2, c0644Ge12).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        AbstractC3876ef1 abstractC3876ef14 = (AbstractC3876ef1) it4.next();
                        if (abstractC3876ef14 instanceof C9059zO) {
                            InterfaceC0543Ff0 interfaceC0543Ff06 = ((C9059zO) abstractC3876ef14).Y;
                            if (interfaceC0543Ff06 != null) {
                                c6489p60 = (C6489p60) interfaceC0543Ff06.l(c3115bd2);
                                if (c6489p60 == null) {
                                    obj2 = c6489p60;
                                }
                            }
                        } else if (abstractC3876ef14 instanceof C8559xO) {
                            ((C8559xO) abstractC3876ef14).getClass();
                        }
                        c6489p60 = null;
                        if (c6489p60 == null) {
                        }
                    }
                }
                return obj2 == null ? (C6489p60) interfaceC0543Ff0.l(c3115bd2) : obj2;
        }
    }
}
