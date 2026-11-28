package defpackage;

/* renamed from: n5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5984n5 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ EnumC4655hm O;
    public final /* synthetic */ float P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5984n5(EnumC4655hm enumC4655hm, float f, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.O = enumC4655hm;
        this.P = f;
        this.Q = z;
        this.R = interfaceC0216Cb1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AbstractC8324wR2.c(this.O, this.P, this.Q, this.R, (TO) obj, LU2.h(this.S | 1));
        return C0589Fq2.a;
    }
}
