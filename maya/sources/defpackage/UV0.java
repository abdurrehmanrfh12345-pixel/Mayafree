package defpackage;

/* loaded from: classes.dex */
public final class UV0 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public /* synthetic */ EnumC5732m41 S;
    public /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UV0(int i, int i2, CS cs) {
        super(i, cs);
        this.R = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i = this.R;
        EnumC5732m41 enumC5732m41 = (EnumC5732m41) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        CS cs = (CS) obj3;
        switch (i) {
            case 0:
                UV0 uv0 = new UV0(3, 0, cs);
                uv0.S = enumC5732m41;
                uv0.T = booleanValue;
                return uv0.u(C0589Fq2.a);
            default:
                UV0 uv02 = new UV0(3, 1, cs);
                uv02.S = enumC5732m41;
                uv02.T = booleanValue;
                return uv02.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                EnumC5732m41 enumC5732m41 = this.S;
                return (this.T && enumC5732m41 == EnumC5732m41.P) ? EnumC5732m41.Q : enumC5732m41;
            default:
                LX2.c(obj);
                EnumC5732m41 enumC5732m412 = this.S;
                return this.T ? (enumC5732m412 == EnumC5732m41.N || enumC5732m412 == EnumC5732m41.O) ? EnumC5732m41.P : enumC5732m412 : enumC5732m412;
        }
    }
}
