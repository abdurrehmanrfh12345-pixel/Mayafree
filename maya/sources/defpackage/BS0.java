package defpackage;

/* loaded from: classes.dex */
public final class BS0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BS0(String str, C8584xU0 c8584xU0, IU0 iu0, GU0 gu0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = c8584xU0;
        this.R = iu0;
        this.S = gu0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                C8584xU0 c8584xU0 = (C8584xU0) this.Q;
                IU0 iu0 = (IU0) this.R;
                GU0 gu0 = (GU0) this.S;
                TS0.b(this.P, c8584xU0, iu0, gu0, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                C8584xU0 c8584xU02 = (C8584xU0) this.Q;
                IU0 iu02 = (IU0) this.R;
                GU0 gu02 = (GU0) this.S;
                TS0.b(this.P, c8584xU02, iu02, gu02, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
