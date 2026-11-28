package defpackage;

/* renamed from: uo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7914uo0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7914uo0(int i, long j, boolean z) {
        super(2);
        this.O = j;
        this.P = z;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.Q | 1);
        AbstractC0163Bo0.a(this.O, this.P, (TO) obj, h);
        return C0589Fq2.a;
    }
}
