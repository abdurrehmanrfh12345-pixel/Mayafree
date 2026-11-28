package defpackage;

/* loaded from: classes.dex */
public final class WJ1 {
    public final C2021Tl a;
    public final C9130zf2 b;
    public final C2477Xv c;
    public final C2477Xv d;
    public C2165Uv e;
    public C2165Uv f;
    public boolean g = false;
    public InterfaceFutureC8790yJ0 h;

    public WJ1(C2021Tl c2021Tl, C9130zf2 c9130zf2) {
        this.a = c2021Tl;
        this.b = c9130zf2;
        final int i = 0;
        this.c = AbstractC4853iY2.b(new InterfaceC2269Vv(this) { // from class: VJ1
            public final /* synthetic */ WJ1 O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv) {
                switch (i) {
                    case 0:
                        this.O.e = c2165Uv;
                        return "CaptureCompleteFuture";
                    default:
                        this.O.f = c2165Uv;
                        return "RequestCompleteFuture";
                }
            }
        });
        final int i2 = 1;
        this.d = AbstractC4853iY2.b(new InterfaceC2269Vv(this) { // from class: VJ1
            public final /* synthetic */ WJ1 O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv) {
                switch (i2) {
                    case 0:
                        this.O.e = c2165Uv;
                        return "CaptureCompleteFuture";
                    default:
                        this.O.f = c2165Uv;
                        return "RequestCompleteFuture";
                }
            }
        });
    }

    public final void a() {
        AbstractC9082zT2.h("The callback can only complete once.", !this.d.O.isDone());
        this.f.b(null);
    }
}
