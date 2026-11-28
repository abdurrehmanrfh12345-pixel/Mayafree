package defpackage;

/* renamed from: bF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3019bF extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3019bF(int i, int i2, CS cs) {
        super(i, cs);
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C3019bF(1, 0, cs).u(C0589Fq2.a);
            case 1:
                return new C3019bF(1, 1, cs).u(C0589Fq2.a);
            case 2:
                return new C3019bF(1, 2, cs).u(C0589Fq2.a);
            case 3:
                return new C3019bF(1, 3, cs).u(C0589Fq2.a);
            case 4:
                return new C3019bF(1, 4, cs).u(C0589Fq2.a);
            case 5:
                C3019bF c3019bF = new C3019bF(1, 5, cs);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                c3019bF.u(c0589Fq2);
                return c0589Fq2;
            case 6:
                return new C3019bF(1, 6, cs).u(C0589Fq2.a);
            case 7:
                return new C3019bF(1, 7, cs).u(C0589Fq2.a);
            case 8:
                return new C3019bF(1, 8, cs).u(C0589Fq2.a);
            default:
                return new C3019bF(1, 9, cs).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE = C5520lE.a;
                    this.S = 1;
                    if (c5520lE.e(this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 1:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE2 = C5520lE.a;
                    this.S = 1;
                    if (c5520lE2.l(this) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 2:
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                int i3 = this.S;
                if (i3 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE3 = C5520lE.a;
                    this.S = 1;
                    if (c5520lE3.A(this) == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 3:
                EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                int i4 = this.S;
                if (i4 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE4 = C5520lE.a;
                    this.S = 1;
                    if (c5520lE4.F(this) == enumC7579tT4) {
                        return enumC7579tT4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 4:
                EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                int i5 = this.S;
                if (i5 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE5 = C5520lE.a;
                    this.S = 1;
                    if (c5520lE5.h(this) == enumC7579tT5) {
                        return enumC7579tT5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 5:
                int i6 = this.S;
                if (i6 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    throw null;
                }
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            case 6:
                EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
                int i7 = this.S;
                if (i7 == 0) {
                    LX2.c(obj);
                    N32 n32 = N32.a;
                    EnumC8978z32 enumC8978z32 = EnumC8978z32.N;
                    this.S = 1;
                    if (n32.k(enumC8978z32, false, this) == enumC7579tT6) {
                        return enumC7579tT6;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 7:
                EnumC7579tT enumC7579tT7 = EnumC7579tT.N;
                int i8 = this.S;
                if (i8 == 0) {
                    LX2.c(obj);
                    N32 n322 = N32.a;
                    EnumC8978z32 enumC8978z322 = EnumC8978z32.N;
                    this.S = 1;
                    if (n322.k(enumC8978z322, true, this) == enumC7579tT7) {
                        return enumC7579tT7;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 8:
                EnumC7579tT enumC7579tT8 = EnumC7579tT.N;
                int i9 = this.S;
                if (i9 == 0) {
                    LX2.c(obj);
                    N32 n323 = N32.a;
                    this.S = 1;
                    if (n323.d(this) == enumC7579tT8) {
                        return enumC7579tT8;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            default:
                EnumC7579tT enumC7579tT9 = EnumC7579tT.N;
                int i10 = this.S;
                if (i10 == 0) {
                    LX2.c(obj);
                    N32 n324 = N32.a;
                    this.S = 1;
                    if (n324.j(this) == enumC7579tT9) {
                        return enumC7579tT9;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
        }
    }
}
