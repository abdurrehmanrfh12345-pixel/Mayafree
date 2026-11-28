package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: cc0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3362cc0 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3362cc0(Object obj, CS cs, int i) {
        super(3, cs);
        this.R = i;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.R) {
            case 0:
                C3362cc0 c3362cc0 = new C3362cc0((InterfaceC0959Jf0) this.V, (CS) obj3, 0);
                c3362cc0.T = (InterfaceC1151Lb0) obj;
                c3362cc0.U = obj2;
                return c3362cc0.u(C0589Fq2.a);
            case 1:
                C3362cc0 c3362cc02 = new C3362cc0((InterfaceC1063Kf0) this.V, (CS) obj3, 1);
                c3362cc02.T = (InterfaceC1151Lb0) obj;
                c3362cc02.U = (Object[]) obj2;
                return c3362cc02.u(C0589Fq2.a);
            case 2:
                C3362cc0 c3362cc03 = new C3362cc0((MayaForegroundService) this.V, (CS) obj3, 2);
                c3362cc03.T = (String) obj;
                c3362cc03.U = (String) obj2;
                return c3362cc03.u(C0589Fq2.a);
            case 3:
                C3362cc0 c3362cc04 = new C3362cc0((MayaForegroundService) this.V, (CS) obj3, 3);
                c3362cc04.T = (C6965r02) obj;
                c3362cc04.U = (String) obj2;
                return c3362cc04.u(C0589Fq2.a);
            default:
                C3362cc0 c3362cc05 = new C3362cc0((MayaForegroundService) this.V, (CS) obj3, 4);
                c3362cc05.T = (C2392Wz2) obj;
                c3362cc05.U = (String) obj2;
                return c3362cc05.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1151Lb0 interfaceC1151Lb0;
        InterfaceC1151Lb0 interfaceC1151Lb02;
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    interfaceC1151Lb0 = (InterfaceC1151Lb0) this.T;
                    Object obj2 = this.U;
                    this.T = interfaceC1151Lb0;
                    this.S = 1;
                    obj = ((InterfaceC0959Jf0) this.V).j(obj2, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return C0589Fq2.a;
                    }
                    interfaceC1151Lb0 = (InterfaceC1151Lb0) this.T;
                    LX2.c(obj);
                }
                this.T = null;
                this.S = 2;
                if (interfaceC1151Lb0.n(obj, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            case 1:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    interfaceC1151Lb02 = (InterfaceC1151Lb0) this.T;
                    Object[] objArr = (Object[]) this.U;
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    this.T = interfaceC1151Lb02;
                    this.S = 1;
                    obj = ((InterfaceC1063Kf0) this.V).i(obj3, obj4, this);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return C0589Fq2.a;
                    }
                    interfaceC1151Lb02 = (InterfaceC1151Lb0) this.T;
                    LX2.c(obj);
                }
                this.T = null;
                this.S = 2;
                if (interfaceC1151Lb02.n(obj, this) == enumC7579tT2) {
                    return enumC7579tT2;
                }
                return C0589Fq2.a;
            case 2:
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                int i3 = this.S;
                if (i3 == 0) {
                    LX2.c(obj);
                    String str = (String) this.T;
                    String str2 = (String) this.U;
                    this.T = null;
                    this.S = 1;
                    obj = MayaForegroundService.n1((MayaForegroundService) this.V, str, str2, this);
                    if (obj == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 3:
                EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                int i4 = this.S;
                if (i4 == 0) {
                    LX2.c(obj);
                    C6965r02 c6965r02 = (C6965r02) this.T;
                    String str3 = (String) this.U;
                    this.T = null;
                    this.S = 1;
                    obj = MayaForegroundService.U((MayaForegroundService) this.V, c6965r02, str3, this);
                    if (obj == enumC7579tT4) {
                        return enumC7579tT4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            default:
                EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                int i5 = this.S;
                if (i5 == 0) {
                    LX2.c(obj);
                    C2392Wz2 c2392Wz2 = (C2392Wz2) this.T;
                    String str4 = (String) this.U;
                    this.T = null;
                    this.S = 1;
                    if (MayaForegroundService.d((MayaForegroundService) this.V, c2392Wz2, str4, this) == enumC7579tT5) {
                        return enumC7579tT5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
        }
    }
}
