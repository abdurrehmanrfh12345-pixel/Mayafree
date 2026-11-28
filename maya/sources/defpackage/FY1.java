package defpackage;

/* loaded from: classes.dex */
public final class FY1 implements InterfaceC1271Mf1 {
    public final /* synthetic */ IY1 N;
    public final /* synthetic */ InterfaceC0543Ff0 O;
    public final /* synthetic */ EnumC2135Un1 P;

    public FY1(IY1 iy1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.N;
        this.N = iy1;
        this.O = interfaceC0543Ff0;
        this.P = enumC2135Un1;
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final long Q(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        C6027nF2 c6027nF2 = this.N.c;
        EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
        EnumC2135Un1 enumC2135Un12 = this.P;
        float r = c6027nF2.r(enumC2135Un12 == enumC2135Un1 ? C7891ui1.e(j2) : C7891ui1.f(j2));
        C2559Yp1 c2559Yp1 = (C2559Yp1) c6027nF2.j;
        float h = Float.isNaN(c2559Yp1.h()) ? 0.0f : c2559Yp1.h();
        c2559Yp1.i(r);
        float f = r - h;
        return HO2.a(enumC2135Un12 == enumC2135Un1 ? f : 0.0f, enumC2135Un12 == EnumC2135Un1.N ? f : 0.0f);
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final Object j0(long j, CS cs) {
        float b = this.P == EnumC2135Un1.O ? C1224Lt2.b(j) : C1224Lt2.c(j);
        IY1 iy1 = this.N;
        float s = iy1.c.s();
        float c = iy1.c.f().c();
        if (b >= 0.0f || s <= c) {
            j = 0;
        } else {
            this.O.l(new Float(b));
        }
        return new C1224Lt2(j);
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final Object l0(long j, long j2, CS cs) {
        this.O.l(new Float(this.P == EnumC2135Un1.O ? C1224Lt2.b(j2) : C1224Lt2.c(j2)));
        return new C1224Lt2(j2);
    }

    @Override // defpackage.InterfaceC1271Mf1
    public final long s0(int i, long j) {
        EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
        EnumC2135Un1 enumC2135Un12 = this.P;
        float e = enumC2135Un12 == enumC2135Un1 ? C7891ui1.e(j) : C7891ui1.f(j);
        if (e >= 0.0f || i != 1) {
            return 0L;
        }
        C6027nF2 c6027nF2 = this.N.c;
        float r = c6027nF2.r(e);
        C2559Yp1 c2559Yp1 = (C2559Yp1) c6027nF2.j;
        float h = Float.isNaN(c2559Yp1.h()) ? 0.0f : c2559Yp1.h();
        c2559Yp1.i(r);
        float f = r - h;
        return HO2.a(enumC2135Un12 == enumC2135Un1 ? f : 0.0f, enumC2135Un12 == EnumC2135Un1.N ? f : 0.0f);
    }
}
