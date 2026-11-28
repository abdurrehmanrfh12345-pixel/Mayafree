package defpackage;

/* renamed from: fP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4061fP extends PD1 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public C4061fP(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC4486h52 interfaceC4486h52) {
        super(interfaceC0439Ef0);
        this.c = interfaceC4486h52;
    }

    @Override // defpackage.PD1
    public final SD1 a(Object obj) {
        switch (this.b) {
            case 0:
                return new SD1(this, obj, obj == null, null, true);
            default:
                return new SD1(this, obj, obj == null, (InterfaceC4486h52) this.c, true);
        }
    }

    @Override // defpackage.PD1
    public InterfaceC6687pt2 b() {
        switch (this.b) {
            case 0:
                return (C4312gP) this.c;
            default:
                return super.b();
        }
    }

    public C4061fP() {
        super(C3309cP.a0);
        this.c = new C4312gP();
    }
}
