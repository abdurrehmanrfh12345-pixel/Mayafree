package defpackage;

/* loaded from: classes.dex */
public final class WI2 implements InterfaceC6437ot2 {
    public final /* synthetic */ int a;
    public boolean b = false;
    public boolean c = false;
    public C4106fa0 d;
    public final InterfaceC2631Zh1 e;

    public /* synthetic */ WI2(InterfaceC2631Zh1 interfaceC2631Zh1, int i) {
        this.a = i;
        this.e = interfaceC2631Zh1;
    }

    @Override // defpackage.InterfaceC6437ot2
    public final InterfaceC6437ot2 b(String str) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((KI2) this.e).b(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((CN2) this.e).b(this.d, str, this.c);
                return this;
        }
    }

    @Override // defpackage.InterfaceC6437ot2
    public final InterfaceC6437ot2 c(boolean z) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((KI2) this.e).c(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new RuntimeException("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((CN2) this.e).c(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
