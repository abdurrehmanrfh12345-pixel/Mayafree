package defpackage;

/* renamed from: bf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3126bf2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3126bf2(long j, long j2, boolean z, C5802mM c5802mM, int i) {
        super(2);
        this.O = j;
        this.P = j2;
        this.Q = z;
        this.R = c5802mM;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        long j = this.P;
        C5802mM c5802mM = (C5802mM) this.R;
        AbstractC3376cf2.c(this.O, j, this.Q, c5802mM, (TO) obj, h);
        return C0589Fq2.a;
    }
}
