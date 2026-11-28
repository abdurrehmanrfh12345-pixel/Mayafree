package defpackage;

/* renamed from: Kw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1130Kw extends AbstractC3195bx {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2165Uv b;

    public C1130Kw() {
        this.a = 1;
        this.b = null;
    }

    @Override // defpackage.AbstractC3195bx
    public final void a() {
        switch (this.a) {
            case 0:
                this.b.c(new C4182ft0(3, "Capture request is cancelled because camera is closed", null));
                return;
            case 1:
                C2165Uv c2165Uv = this.b;
                if (c2165Uv != null) {
                    c2165Uv.c(new Exception("Camera is closed"));
                    return;
                }
                return;
            default:
                C2165Uv c2165Uv2 = this.b;
                if (c2165Uv2 != null) {
                    c2165Uv2.c(new Exception("Camera is closed"));
                    return;
                }
                return;
        }
    }

    @Override // defpackage.AbstractC3195bx
    public final void b(InterfaceC4197fx interfaceC4197fx) {
        switch (this.a) {
            case 0:
                this.b.b(null);
                return;
            case 1:
                C2165Uv c2165Uv = this.b;
                if (c2165Uv != null) {
                    c2165Uv.b(interfaceC4197fx);
                    return;
                }
                return;
            default:
                C2165Uv c2165Uv2 = this.b;
                if (c2165Uv2 != null) {
                    c2165Uv2.b(null);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.AbstractC3195bx
    public final void c(q13 q13Var) {
        switch (this.a) {
            case 0:
                this.b.c(new C4182ft0(2, "Capture request failed with reason ".concat("ERROR"), null));
                return;
            case 1:
                C2165Uv c2165Uv = this.b;
                if (c2165Uv != null) {
                    c2165Uv.c(new Exception());
                    return;
                }
                return;
            default:
                C2165Uv c2165Uv2 = this.b;
                if (c2165Uv2 != null) {
                    c2165Uv2.c(new Exception());
                    return;
                }
                return;
        }
    }

    public /* synthetic */ C1130Kw(C2165Uv c2165Uv, int i) {
        this.a = i;
        this.b = c2165Uv;
    }
}
