package defpackage;

/* renamed from: Bw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0197Bw2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ double P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0197Bw2(String str, double d, String str2, int i) {
        super(2);
        this.O = str;
        this.P = d;
        this.Q = str2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        double d = this.P;
        String str = this.Q;
        AbstractC1444Nw2.d(this.O, d, str, (TO) obj, h);
        return C0589Fq2.a;
    }
}
