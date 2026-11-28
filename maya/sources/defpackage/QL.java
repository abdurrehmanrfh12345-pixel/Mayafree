package defpackage;

/* loaded from: classes2.dex */
public final class QL implements CS {
    public static final QL O = new QL(0);
    public static final QL P = new QL(1);
    public final /* synthetic */ int N;

    public /* synthetic */ QL(int i) {
        this.N = i;
    }

    private final void a(Object obj) {
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        switch (this.N) {
            case 0:
                throw new IllegalStateException("This continuation is already complete".toString());
            default:
                return F30.N;
        }
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        switch (this.N) {
            case 0:
                throw new IllegalStateException("This continuation is already complete".toString());
            default:
                return;
        }
    }

    public String toString() {
        switch (this.N) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
