package defpackage;

/* renamed from: s92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7252s92 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8655xm P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7252s92(C8655xm c8655xm, int i) {
        super(0);
        this.O = i;
        this.P = c8655xm;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        boolean z = true;
        C8655xm c8655xm = this.P;
        switch (this.O) {
            case 0:
                C7752u92 c7752u92 = C7752u92.a;
                boolean i = C7752u92.i();
                if (C7752u92.d()) {
                    c8655xm.getClass();
                } else if (!c8655xm.a || i) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                C7752u92 c7752u922 = C7752u92.a;
                boolean i2 = C7752u92.i();
                if (C7752u92.d()) {
                    c8655xm.getClass();
                } else if (!c8655xm.a || i2) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
