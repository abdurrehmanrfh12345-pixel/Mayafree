package defpackage;

/* renamed from: xV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8587xV extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ EnumC2859ab2 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8587xV(EnumC2859ab2 enumC2859ab2, YT0 yt0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = enumC2859ab2;
        this.Q = yt0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC2787aJ2.a(this.P, (YT0) this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                AbstractC2787aJ2.a(this.P, (YT0) this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
        }
    }
}
