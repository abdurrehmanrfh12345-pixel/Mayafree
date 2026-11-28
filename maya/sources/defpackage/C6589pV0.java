package defpackage;

/* renamed from: pV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6589pV0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6589pV0(String str, long j, C6585pU0 c6585pU0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = j;
        this.R = c6585pU0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                String str = this.P;
                C6585pU0 c6585pU0 = (C6585pU0) this.R;
                J03.d(str, this.Q, c6585pU0, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                String str2 = this.P;
                C6585pU0 c6585pU02 = (C6585pU0) this.R;
                J03.d(str2, this.Q, c6585pU02, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
