package defpackage;

import android.content.Context;

/* renamed from: i80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4747i80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ InterfaceC0259Cm0 T;
    public final /* synthetic */ C7996v80 U;
    public final /* synthetic */ QL0 V;
    public final /* synthetic */ J92 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ J92 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC7329sT b0;
    public final /* synthetic */ Context c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4747i80(InterfaceC0259Cm0 interfaceC0259Cm0, C7996v80 c7996v80, QL0 ql0, InterfaceC1367Nd1 interfaceC1367Nd1, String str, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC7329sT interfaceC7329sT, Context context, CS cs) {
        super(2, cs);
        this.T = interfaceC0259Cm0;
        this.U = c7996v80;
        this.V = ql0;
        this.W = interfaceC1367Nd1;
        this.X = str;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
        this.a0 = interfaceC1367Nd14;
        this.b0 = interfaceC7329sT;
        this.c0 = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4747i80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4747i80(this.T, this.U, this.V, (InterfaceC1367Nd1) this.W, this.X, (InterfaceC1367Nd1) this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            J92 j92 = this.W;
            int i2 = AbstractC6996r80.b;
            int ordinal = ((SL0) j92.getValue()).a.ordinal();
            if (ordinal == 3) {
                ((C7447sw1) this.T).a(0);
                this.S = 1;
                if (AbstractC4040fJ2.d(450L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                AbstractC6996r80.d(this.X, this.V, (InterfaceC1367Nd1) this.Y, this.Z, this.a0, this.b0, this.c0, "face");
            } else if (ordinal == 4) {
                ((C7447sw1) this.T).a(0);
                if (((Long) this.a0.getValue()) == null && this.U.a.getBoolean("intruder_photos", true)) {
                    byte[] bArr = this.V.f;
                    QL0 ql0 = this.V;
                    synchronized (ql0.a) {
                        str = ql0.b.g;
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.a0;
                    LV lv = AbstractC7349sY.b;
                    C4496h80 c4496h80 = new C4496h80(this.c0, this.X, str, bArr, null);
                    this.R = interfaceC1367Nd12;
                    this.S = 2;
                    Object h = KX2.h(lv, c4496h80, this);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC1367Nd1 = interfaceC1367Nd12;
                    obj = h;
                    int i3 = AbstractC6996r80.b;
                    interfaceC1367Nd1.setValue((Long) obj);
                }
            }
        } else if (i == 1) {
            LX2.c(obj);
            AbstractC6996r80.d(this.X, this.V, (InterfaceC1367Nd1) this.Y, this.Z, this.a0, this.b0, this.c0, "face");
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
            int i32 = AbstractC6996r80.b;
            interfaceC1367Nd1.setValue((Long) obj);
        }
        return C0589Fq2.a;
    }
}
