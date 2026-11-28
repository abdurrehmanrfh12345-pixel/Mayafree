package defpackage;

import java.io.Serializable;

/* renamed from: aV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2832aV extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ C4838iV T;
    public Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2832aV(C4838iV c4838iV, InterfaceC5580lT interfaceC5580lT, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(1, cs);
        this.T = c4838iV;
        this.V = interfaceC5580lT;
        this.W = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C2832aV((UG1) this.V, this.T, (SG1) this.W, cs).u(C0589Fq2.a);
            default:
                return new C2832aV(this.T, (InterfaceC5580lT) this.V, (InterfaceC0959Jf0) this.W, cs).u(C0589Fq2.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        UG1 ug1;
        SG1 sg1;
        AU au;
        Object obj2;
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                SG1 sg12 = (SG1) this.W;
                UG1 ug12 = (UG1) this.V;
                C4838iV c4838iV = this.T;
                try {
                } catch (BT unused) {
                    Object obj3 = ug12.N;
                    this.U = sg12;
                    this.S = 3;
                    obj = c4838iV.i(obj3, true, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                if (i == 0) {
                    LX2.c(obj);
                    this.U = ug12;
                    this.S = 1;
                    obj = c4838iV.h(this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ug1 = ug12;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            sg1 = (SG1) ((Serializable) this.U);
                            LX2.c(obj);
                            sg1.N = ((Number) obj).intValue();
                            return C0589Fq2.a;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sg12 = (SG1) ((Serializable) this.U);
                        LX2.c(obj);
                        sg12.N = ((Number) obj).intValue();
                        return C0589Fq2.a;
                    }
                    ug1 = (UG1) ((Serializable) this.U);
                    LX2.c(obj);
                }
                ug1.N = obj;
                C4103fZ1 f = c4838iV.f();
                this.U = sg12;
                this.S = 2;
                obj = f.a();
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                sg1 = sg12;
                sg1.N = ((Number) obj).intValue();
                return C0589Fq2.a;
            default:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                C4838iV c4838iV2 = this.T;
                if (i2 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = C4838iV.e(c4838iV2, true, this);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj4 = this.U;
                            LX2.c(obj);
                            return obj4;
                        }
                        au = (AU) this.U;
                        LX2.c(obj);
                        obj2 = au.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == au.c) {
                            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
                        }
                        if (!TX2.b(au.b, obj)) {
                            this.U = obj;
                            this.S = 3;
                            if (c4838iV2.i(obj, true, this) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                        }
                        return obj;
                    }
                    LX2.c(obj);
                }
                au = (AU) obj;
                C3333cV c3333cV = new C3333cV((InterfaceC0959Jf0) this.W, au, null);
                this.U = au;
                this.S = 2;
                obj = KX2.h((InterfaceC5580lT) this.V, c3333cV, this);
                if (obj == enumC7579tT2) {
                    return enumC7579tT2;
                }
                obj2 = au.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == au.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2832aV(UG1 ug1, C4838iV c4838iV, SG1 sg1, CS cs) {
        super(1, cs);
        this.V = ug1;
        this.T = c4838iV;
        this.W = sg1;
    }
}
