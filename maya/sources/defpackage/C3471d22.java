package defpackage;

/* renamed from: d22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3471d22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6100nY S;
    public final /* synthetic */ C2723a32 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3471d22(C6100nY c6100nY, C2723a32 c2723a32, String str, CS cs) {
        super(2, cs);
        this.S = c6100nY;
        this.T = c2723a32;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3471d22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3471d22(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        J12 j12 = J12.a;
        String str2 = this.U;
        C6100nY c6100nY = this.S;
        C2723a32 c2723a32 = this.T;
        if (i == 0) {
            LX2.c(obj);
            C7164ro0 c7164ro0 = c6100nY.a;
            if (c7164ro0.g < 3) {
                return C2723a32.i(c2723a32, c6100nY, "", false);
            }
            if (str2 != null) {
                str = str2;
            } else {
                if (!c7164ro0.h) {
                    return j12;
                }
                str = "admin";
            }
            C2909ao0 c2909ao0 = c2723a32.c;
            this.R = 1;
            c2909ao0.getClass();
            obj = KX2.h(AbstractC7349sY.b, new C2446Xn0(c2909ao0, c6100nY.b, str, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC1199Ln0 interfaceC1199Ln0 = (InterfaceC1199Ln0) obj;
        if (interfaceC1199Ln0 instanceof C0991Jn0) {
            C0991Jn0 c0991Jn0 = (C0991Jn0) interfaceC1199Ln0;
            return C2723a32.i(c2723a32, c6100nY, c0991Jn0.a, c0991Jn0.b);
        }
        if (TX2.b(interfaceC1199Ln0, C1095Kn0.a)) {
            return str2 == null ? j12 : N12.a;
        }
        if (interfaceC1199Ln0 instanceof C0887In0) {
            return new G12(((C0887In0) interfaceC1199Ln0).a);
        }
        if (TX2.b(interfaceC1199Ln0, C0783Hn0.a)) {
            return M12.a;
        }
        throw new RuntimeException();
    }
}
