package defpackage;

/* renamed from: zw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9198zw2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ double P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9198zw2(String str, double d, int i) {
        super(2);
        this.O = str;
        this.P = d;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.Q | 1);
        AbstractC1444Nw2.b(this.O, this.P, (TO) obj, h);
        return C0589Fq2.a;
    }
}
