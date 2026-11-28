package defpackage;

import java.util.HashSet;

/* renamed from: Eb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0424Eb1 {
    public final InterfaceC1723Qo1 a;
    public final C2199Vd1 b = new C2199Vd1(new C2653Zn[16]);
    public final C2199Vd1 c = new C2199Vd1(new QD1[16]);
    public final C2199Vd1 d = new C2199Vd1(new UD0[16]);
    public final C2199Vd1 e = new C2199Vd1(new QD1[16]);
    public boolean f;

    public C0424Eb1(InterfaceC1723Qo1 interfaceC1723Qo1) {
        this.a = interfaceC1723Qo1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void b(AbstractC0112Bb1 abstractC0112Bb1, QD1 qd1, HashSet hashSet) {
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.N;
        if (!abstractC0112Bb12.Z) {
            EX2.e("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
        if (abstractC0112Bb13 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb12);
        } else {
            c2199Vd1.c(abstractC0112Bb13);
        }
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb14 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb14.Q & 32) != 0) {
                for (AbstractC0112Bb1 abstractC0112Bb15 = abstractC0112Bb14; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                    if ((abstractC0112Bb15.P & 32) != 0) {
                        ?? r6 = 0;
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb15;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC0528Fb1) {
                                InterfaceC0528Fb1 interfaceC0528Fb1 = (InterfaceC0528Fb1) abstractC9091zW;
                                if (interfaceC0528Fb1 instanceof C2653Zn) {
                                    C2653Zn c2653Zn = (C2653Zn) interfaceC0528Fb1;
                                    if ((c2653Zn.a0 instanceof InterfaceC0320Db1) && c2653Zn.c0.contains(qd1)) {
                                        hashSet.add(interfaceC0528Fb1);
                                    }
                                }
                                if (!(!interfaceC0528Fb1.k().j(qd1))) {
                                    break;
                                }
                            } else if ((abstractC9091zW.P & 32) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb16 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r6 = r6;
                                while (abstractC0112Bb16 != null) {
                                    if ((abstractC0112Bb16.P & 32) != 0) {
                                        i++;
                                        r6 = r6;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb16;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r6.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r6.c(abstractC0112Bb16);
                                        }
                                    }
                                    abstractC0112Bb16 = abstractC0112Bb16.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r6 = r6;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r6);
                        }
                    }
                }
            }
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb14);
        }
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        C7450sx0 c7450sx0 = new C7450sx0(this, 15);
        C2199Vd1 c2199Vd1 = ((C4105fa) this.a).d1;
        if (c2199Vd1.i(c7450sx0)) {
            return;
        }
        c2199Vd1.c(c7450sx0);
    }
}
