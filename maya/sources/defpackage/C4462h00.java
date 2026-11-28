package defpackage;

import android.view.DragEvent;

/* renamed from: h00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4462h00 extends AbstractC0112Bb1 implements InterfaceC2915ap2, InterfaceC8341wW {
    public C4462h00 a0;
    public C4462h00 b0;

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        this.b0 = null;
        this.a0 = null;
    }

    public final boolean Q0(C4804iM1 c4804iM1) {
        C4462h00 c4462h00 = this.a0;
        if (c4462h00 != null) {
            return c4462h00.Q0(c4804iM1);
        }
        C4462h00 c4462h002 = this.b0;
        if (c4462h002 != null) {
            return c4462h002.Q0(c4804iM1);
        }
        return false;
    }

    public final void R0(C4804iM1 c4804iM1) {
        C4462h00 c4462h00 = this.b0;
        if (c4462h00 != null) {
            c4462h00.R0(c4804iM1);
            return;
        }
        C4462h00 c4462h002 = this.a0;
        if (c4462h002 != null) {
            c4462h002.R0(c4804iM1);
        }
    }

    public final void S0(C4804iM1 c4804iM1) {
        C4462h00 c4462h00 = this.b0;
        if (c4462h00 != null) {
            c4462h00.S0(c4804iM1);
        }
        C4462h00 c4462h002 = this.a0;
        if (c4462h002 != null) {
            c4462h002.S0(c4804iM1);
        }
        this.a0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(C4804iM1 c4804iM1) {
        InterfaceC2915ap2 interfaceC2915ap2;
        C4462h00 c4462h00;
        C4462h00 c4462h002 = this.a0;
        if (c4462h002 != null) {
            DragEvent dragEvent = (DragEvent) c4804iM1.O;
            if (AbstractC3292cK2.a(c4462h002, HO2.a(dragEvent.getX(), dragEvent.getY()))) {
                c4462h00 = c4462h002;
                if (c4462h00 == null && c4462h002 == null) {
                    c4462h00.R0(c4804iM1);
                    c4462h00.T0(c4804iM1);
                    C4462h00 c4462h003 = this.b0;
                    if (c4462h003 != null) {
                        c4462h003.S0(c4804iM1);
                    }
                } else if (c4462h00 != null && c4462h002 != null) {
                    C4462h00 c4462h004 = this.b0;
                    if (c4462h004 != null) {
                        c4462h004.R0(c4804iM1);
                        c4462h004.T0(c4804iM1);
                    }
                    c4462h002.S0(c4804iM1);
                } else if (TX2.b(c4462h00, c4462h002)) {
                    if (c4462h00 != null) {
                        c4462h00.R0(c4804iM1);
                        c4462h00.T0(c4804iM1);
                    }
                    if (c4462h002 != null) {
                        c4462h002.S0(c4804iM1);
                    }
                } else if (c4462h00 != null) {
                    c4462h00.T0(c4804iM1);
                } else {
                    C4462h00 c4462h005 = this.b0;
                    if (c4462h005 != null) {
                        c4462h005.T0(c4804iM1);
                    }
                }
                this.a0 = c4462h00;
            }
        }
        if (this.N.Z) {
            ?? obj = new Object();
            RP2.f(this, new A1((Object) obj, this, c4804iM1, 17));
            interfaceC2915ap2 = (InterfaceC2915ap2) obj.N;
        } else {
            interfaceC2915ap2 = null;
        }
        c4462h00 = (C4462h00) interfaceC2915ap2;
        if (c4462h00 == null) {
        }
        if (c4462h00 != null) {
        }
        if (TX2.b(c4462h00, c4462h002)) {
        }
        this.a0 = c4462h00;
    }

    public final void U0(C4804iM1 c4804iM1) {
        C4462h00 c4462h00 = this.b0;
        if (c4462h00 != null) {
            c4462h00.U0(c4804iM1);
            return;
        }
        C4462h00 c4462h002 = this.a0;
        if (c4462h002 != null) {
            c4462h002.U0(c4804iM1);
        }
    }

    @Override // defpackage.InterfaceC2915ap2
    public final Object q() {
        return q13.P;
    }
}
