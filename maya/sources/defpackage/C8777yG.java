package defpackage;

/* renamed from: yG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8777yG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1854Rv0 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8777yG(C1854Rv0 c1854Rv0, String str, float f, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = c1854Rv0;
        this.P = str;
        this.Q = f;
        this.R = interfaceC0439Ef0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        FG.d(this.O, this.P, this.Q, this.R, (TO) obj, LU2.h(this.S | 1));
        return C0589Fq2.a;
    }
}
