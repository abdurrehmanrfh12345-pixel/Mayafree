package defpackage;

/* loaded from: classes.dex */
public final class VV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ EnumC4457gz0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VV1(EnumC4457gz0 enumC4457gz0, CS cs) {
        super(2, cs);
        this.S = enumC4457gz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        VV1 vv1 = (VV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        vv1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        VV1 vv1 = new VV1(this.S, cs);
        vv1.R = obj;
        return vv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        UU1 uu1 = IW1.g;
        Boolean bool = (Boolean) c0224Cd1.c(IW1.v);
        boolean z = false;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Long l = (Long) c0224Cd1.c(IW1.x);
        long longValue = l != null ? l.longValue() : 0L;
        Integer num = (Integer) c0224Cd1.c(IW1.u);
        int intValue = num != null ? num.intValue() : 0;
        uu1.getClass();
        boolean z2 = (booleanValue || intValue > 0) && longValue > 0;
        C7259sB1 c7259sB1 = IW1.t;
        EnumC4457gz0 enumC4457gz0 = this.S;
        enumC4457gz0.getClass();
        c0224Cd1.e(c7259sB1, Boolean.valueOf(enumC4457gz0 != EnumC4457gz0.N));
        C7259sB1 c7259sB12 = IW1.z;
        if (enumC4457gz0 == EnumC4457gz0.P && z2) {
            z = true;
        }
        c0224Cd1.e(c7259sB12, Boolean.valueOf(z));
        return C0589Fq2.a;
    }
}
