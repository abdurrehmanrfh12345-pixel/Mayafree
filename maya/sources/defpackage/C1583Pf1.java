package defpackage;

/* renamed from: Pf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1583Pf1 {
    public C1895Sf1 a;
    public InterfaceC0439Ef0 b = new C7450sx0(this, 17);
    public InterfaceC7329sT c;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, long j2, CS cs) {
        C1375Nf1 c1375Nf1;
        int i;
        long j3;
        if (cs instanceof C1375Nf1) {
            c1375Nf1 = (C1375Nf1) cs;
            int i2 = c1375Nf1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1375Nf1.S = i2 - Integer.MIN_VALUE;
                C1375Nf1 c1375Nf12 = c1375Nf1;
                Object obj = c1375Nf12.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1375Nf12.S;
                if (i != 0) {
                    LX2.c(obj);
                    C1895Sf1 c1895Sf1 = this.a;
                    C1895Sf1 c1895Sf12 = null;
                    if (c1895Sf1 != null && c1895Sf1.Z) {
                        c1895Sf12 = (C1895Sf1) RP2.c(c1895Sf1);
                    }
                    if (c1895Sf12 == null) {
                        j3 = 0;
                        return new C1224Lt2(j3);
                    }
                    c1375Nf12.S = 1;
                    obj = c1895Sf12.l0(j, j2, c1375Nf12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                j3 = ((C1224Lt2) obj).a;
                return new C1224Lt2(j3);
            }
        }
        c1375Nf1 = new C1375Nf1(this, cs);
        C1375Nf1 c1375Nf122 = c1375Nf1;
        Object obj2 = c1375Nf122.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1375Nf122.S;
        if (i != 0) {
        }
        j3 = ((C1224Lt2) obj2).a;
        return new C1224Lt2(j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, CS cs) {
        C1479Of1 c1479Of1;
        int i;
        long j2;
        if (cs instanceof C1479Of1) {
            c1479Of1 = (C1479Of1) cs;
            int i2 = c1479Of1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1479Of1.S = i2 - Integer.MIN_VALUE;
                Object obj = c1479Of1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1479Of1.S;
                if (i != 0) {
                    LX2.c(obj);
                    C1895Sf1 c1895Sf1 = this.a;
                    C1895Sf1 c1895Sf12 = null;
                    if (c1895Sf1 != null && c1895Sf1.Z) {
                        c1895Sf12 = (C1895Sf1) RP2.c(c1895Sf1);
                    }
                    if (c1895Sf12 == null) {
                        j2 = 0;
                        return new C1224Lt2(j2);
                    }
                    c1479Of1.S = 1;
                    obj = c1895Sf12.j0(j, c1479Of1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                j2 = ((C1224Lt2) obj).a;
                return new C1224Lt2(j2);
            }
        }
        c1479Of1 = new C1479Of1(this, cs);
        Object obj2 = c1479Of1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1479Of1.S;
        if (i != 0) {
        }
        j2 = ((C1224Lt2) obj2).a;
        return new C1224Lt2(j2);
    }

    public final InterfaceC7329sT c() {
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.b.a();
        if (interfaceC7329sT != null) {
            return interfaceC7329sT;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
