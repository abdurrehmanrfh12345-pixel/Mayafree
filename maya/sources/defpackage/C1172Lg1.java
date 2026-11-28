package defpackage;

import android.content.Context;
import java.util.Collections;

/* renamed from: Lg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1172Lg1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1172Lg1(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, Context context, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, CS cs) {
        super(2, cs);
        this.T = iw1;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = context;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC1367Nd16;
        this.b0 = interfaceC1367Nd17;
        this.c0 = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1172Lg1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1172Lg1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00fa, code lost:
    
        if (defpackage.AbstractC6177nr0.g((java.util.List) r7.getValue()) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r1) != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.a0;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.Z;
        IW1 iw1 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd15 = this.X;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            this.S = 1;
            obj = AbstractC7070rQ2.i(iw1.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd12 = this.R;
                    LX2.c(obj);
                    Boolean bool = (Boolean) obj;
                    bool.getClass();
                    interfaceC1367Nd12.setValue(bool);
                    if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue() && !((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                        byte[] bArr = AbstractC6177nr0.a;
                    }
                    z = false;
                    this.b0.setValue(Boolean.valueOf(z));
                    this.c0.setValue(Boolean.TRUE);
                    return C0589Fq2.a;
                }
                interfaceC1367Nd1 = this.R;
                LX2.c(obj);
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                interfaceC1367Nd1.setValue(bool2);
                this.R = interfaceC1367Nd13;
                this.S = 3;
                obj = iw1.V(this);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd12 = interfaceC1367Nd13;
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                interfaceC1367Nd12.setValue(bool3);
                if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                    byte[] bArr2 = AbstractC6177nr0.a;
                }
                z = false;
                this.b0.setValue(Boolean.valueOf(z));
                this.c0.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        this.U.setValue(Boolean.valueOf(v41.q0));
        this.V.setValue(Boolean.valueOf(v41.r0));
        this.W.setValue(v41.s0);
        UU1 uu1 = IW1.g;
        String str = v41.b0;
        if (str == null) {
            str = "hinglish";
        }
        uu1.getClass();
        C7266sD0 g = UU1.g(str);
        String str2 = g.c;
        String str3 = g.g;
        if (str3 == null || AbstractC2396Xa2.p(str3)) {
            str3 = "hi-IN";
            if (!g.e) {
                if (str2 != null) {
                }
            }
        }
        str2 = str3;
        interfaceC1367Nd15.setValue(str2.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str2, "en-IN"));
        LV lv = AbstractC7349sY.b;
        C1068Kg1 c1068Kg1 = new C1068Kg1(null, interfaceC1367Nd15, this.Y);
        this.R = interfaceC1367Nd14;
        this.S = 2;
        obj = KX2.h(lv, c1068Kg1, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1 = interfaceC1367Nd14;
        Boolean bool22 = (Boolean) obj;
        bool22.getClass();
        interfaceC1367Nd1.setValue(bool22);
        this.R = interfaceC1367Nd13;
        this.S = 3;
        obj = iw1.V(this);
        if (obj != enumC7579tT) {
        }
    }
}
