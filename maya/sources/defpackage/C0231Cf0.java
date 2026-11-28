package defpackage;

/* renamed from: Cf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231Cf0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0231Cf0(String str, String str2, String str3, long j, long j2, int i) {
        super(2);
        this.O = str;
        this.P = str2;
        this.Q = str3;
        this.R = j;
        this.S = j2;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.T | 1);
        String str = this.P;
        String str2 = this.Q;
        AbstractC7574tR2.g(this.O, str, str2, this.R, this.S, (TO) obj, h);
        return C0589Fq2.a;
    }
}
