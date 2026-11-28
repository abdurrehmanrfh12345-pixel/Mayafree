package defpackage;

/* renamed from: uh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7885uh extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2313Wg P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7885uh(C2313Wg c2313Wg, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(1);
        this.O = i;
        this.P = c2313Wg;
        this.Q = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                AbstractC4244g8.p(this.P.a, "voice_unlock", ((Boolean) obj).booleanValue());
                this.Q.a();
                return C0589Fq2.a;
            default:
                AbstractC4244g8.p(this.P.a, "face_unlock", ((Boolean) obj).booleanValue());
                this.Q.a();
                return C0589Fq2.a;
        }
    }
}
