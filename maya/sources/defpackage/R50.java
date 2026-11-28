package defpackage;

/* loaded from: classes.dex */
public final class R50 implements InterfaceC8118vc2 {
    public final /* synthetic */ int N;
    public final String O;

    public /* synthetic */ R50(String str, int i) {
        this.N = i;
        this.O = str;
    }

    @Override // defpackage.InterfaceC8118vc2
    public String c() {
        return this.O;
    }

    @Override // defpackage.InterfaceC8118vc2
    public void d(InterfaceC7868uc2 interfaceC7868uc2) {
    }

    public String toString() {
        switch (this.N) {
            case 2:
                return AT0.j(new StringBuilder("<"), this.O, '>');
            default:
                return super.toString();
        }
    }
}
