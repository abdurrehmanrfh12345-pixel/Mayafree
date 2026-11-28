package defpackage;

/* renamed from: dv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3689dv1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ char O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3689dv1(char c) {
        super(2);
        this.O = c;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            AbstractC3940ev1.j(0, to, String.valueOf(this.O));
        }
        return C0589Fq2.a;
    }
}
