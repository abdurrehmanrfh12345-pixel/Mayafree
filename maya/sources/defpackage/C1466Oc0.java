package defpackage;

/* renamed from: Oc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1466Oc0 {
    public static final C1466Oc0 b = new C1466Oc0();
    public static final C1466Oc0 c = new C1466Oc0();
    public final C2199Vd1 a = new C2199Vd1(new InterfaceC1570Pc0[16]);

    /* JADX WARN: Code restructure failed: missing block: B:82:0x003b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (this == b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        if (this == c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
        }
        C2199Vd1 c2199Vd1 = this.a;
        if (!c2199Vd1.m()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
        }
        int i = c2199Vd1.P;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = c2199Vd1.N;
        int i2 = 0;
        boolean z = false;
        do {
            AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) ((InterfaceC1570Pc0) objArr[i2])).N;
            if (!abstractC0112Bb1.Z) {
                throw new IllegalStateException("visitChildren called on an unattached node".toString());
            }
            C2199Vd1 c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
            AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
            if (abstractC0112Bb12 == null) {
                AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb1);
            } else {
                c2199Vd12.c(abstractC0112Bb12);
            }
            while (true) {
                if (!c2199Vd12.m()) {
                    break;
                }
                AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd12.o(c2199Vd12.P - 1);
                if ((abstractC0112Bb13.Q & 1024) == 0) {
                    AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb13);
                } else {
                    while (true) {
                        if (abstractC0112Bb13 == null) {
                            break;
                        }
                        if ((abstractC0112Bb13.P & 1024) != 0) {
                            C2199Vd1 c2199Vd13 = null;
                            while (abstractC0112Bb13 != null) {
                                if (abstractC0112Bb13 instanceof C1882Sc0) {
                                    C1882Sc0 c1882Sc0 = (C1882Sc0) abstractC0112Bb13;
                                    if (c1882Sc0.Q0().a ? ((Boolean) interfaceC0543Ff0.l(c1882Sc0)).booleanValue() : AbstractC5321kQ2.e(c1882Sc0, 7, interfaceC0543Ff0)) {
                                        z = true;
                                        break;
                                    }
                                } else if (((abstractC0112Bb13.P & 1024) != 0) && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                    int i3 = 0;
                                    for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                        if ((abstractC0112Bb14.P & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                abstractC0112Bb13 = abstractC0112Bb14;
                                            } else {
                                                if (c2199Vd13 == null) {
                                                    c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC0112Bb13 != null) {
                                                    c2199Vd13.c(abstractC0112Bb13);
                                                    abstractC0112Bb13 = null;
                                                }
                                                c2199Vd13.c(abstractC0112Bb14);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd13);
                            }
                        } else {
                            abstractC0112Bb13 = abstractC0112Bb13.S;
                        }
                    }
                }
            }
            i2++;
        } while (i2 < i);
        return z;
    }

    public final void b() {
        a(C5501l90.g0);
    }
}
