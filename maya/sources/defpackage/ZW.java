package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class ZW extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZW(C9161zn1 c9161zn1, int i, C2559Yp1 c2559Yp1, EnumC0576Fn1 enumC0576Fn1) {
        super(1);
        this.O = 3;
        this.Q = c9161zn1;
        this.P = i;
        this.R = c2559Yp1;
        this.S = enumC0576Fn1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                if (obj == ((C2840aX) this.Q)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                }
                if (obj instanceof S92) {
                    int i = ((C0203By0) this.R).a - this.P;
                    C8871yd1 c8871yd1 = (C8871yd1) this.S;
                    int c = c8871yd1.c(obj);
                    c8871yd1.f(Math.min(i, c >= 0 ? c8871yd1.c[c] : Reader.READ_DONE), obj);
                }
                return C0589Fq2.a;
            case 1:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                C0891Io0 c0891Io0 = (C0891Io0) this.R;
                int i2 = c0891Io0.c;
                C2436Xk2 c2436Xk2 = (C2436Xk2) c0891Io0.e.a();
                C2332Wk2 c2332Wk2 = c2436Xk2 != null ? c2436Xk2.a : null;
                boolean z = ((K61) this.Q).getLayoutDirection() == HD0.O;
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) this.S;
                WF1 c2 = AbstractC5313kO2.c((K61) this.Q, i2, c0891Io0.d, c2332Wk2, z, abstractC8693xv1.N);
                EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
                int i3 = abstractC8693xv1.N;
                C8400wk2 c8400wk2 = c0891Io0.b;
                c8400wk2.b(enumC2135Un1, c2, this.P, i3);
                AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, Math.round(-c8400wk2.a.h()), 0);
                return C0589Fq2.a;
            case 2:
                InterfaceC2033To interfaceC2033To = (InterfaceC2033To) obj;
                boolean j = WO2.j((C1882Sc0) this.Q, (C1882Sc0) this.R, this.P, (A1) ((InterfaceC0543Ff0) this.S));
                Boolean valueOf = Boolean.valueOf(j);
                if (j || !interfaceC2033To.a()) {
                    return valueOf;
                }
                return null;
            case 3:
                long longValue = ((Number) obj).longValue();
                C9161zn1 c9161zn1 = (C9161zn1) this.Q;
                if (c9161zn1.a < 0) {
                    c9161zn1.a = longValue;
                }
                long j2 = c9161zn1.b;
                if (j2 < 0 || longValue - j2 >= (this.P * 1000000) - 500000) {
                    c9161zn1.b = longValue;
                    long j3 = c9161zn1.a;
                    int i4 = ((EnumC0576Fn1) this.S).O;
                    ((C2559Yp1) this.R).i(i4 <= 0 ? 0.0f : ((float) (((longValue - j3) / 1000000) % i4)) / i4);
                }
                return C0589Fq2.a;
            case 4:
                AbstractC8443wv1 abstractC8443wv12 = (AbstractC8443wv1) obj;
                AbstractC8693xv1[] abstractC8693xv1Arr = (AbstractC8693xv1[]) this.Q;
                int length = abstractC8693xv1Arr.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    AbstractC8693xv1 abstractC8693xv12 = abstractC8693xv1Arr[i5];
                    int i7 = i6 + 1;
                    Object i8 = abstractC8693xv12.i();
                    C8303wM1 c8303wM1 = i8 instanceof C8303wM1 ? (C8303wM1) i8 : null;
                    C8803yM1 c8803yM1 = (C8803yM1) this.R;
                    c8803yM1.getClass();
                    AbstractC2127Ul1 abstractC2127Ul1 = c8303wM1 != null ? c8303wM1.c : null;
                    int i9 = this.P;
                    AbstractC8443wv1.d(abstractC8443wv12, abstractC8693xv12, ((int[]) this.S)[i6], abstractC2127Ul1 != null ? abstractC2127Ul1.h(i9 - abstractC8693xv12.O, HD0.N) : c8803yM1.b.a(0, i9 - abstractC8693xv12.O));
                    i5++;
                    i6 = i7;
                }
                return C0589Fq2.a;
            case 5:
                InterfaceC2033To interfaceC2033To2 = (InterfaceC2033To) obj;
                boolean j4 = AbstractC5321kQ2.j(this.P, (A1) ((InterfaceC0543Ff0) this.S), (C1882Sc0) this.Q, (WF1) this.R);
                Boolean valueOf2 = Boolean.valueOf(j4);
                if (j4 || !interfaceC2033To2.a()) {
                    return valueOf2;
                }
                return null;
            default:
                AbstractC8443wv1 abstractC8443wv13 = (AbstractC8443wv1) obj;
                C5941mu2 c5941mu2 = (C5941mu2) this.R;
                int i10 = c5941mu2.c;
                C2436Xk2 c2436Xk22 = (C2436Xk2) c5941mu2.e.a();
                C2332Wk2 c2332Wk22 = c2436Xk22 != null ? c2436Xk22.a : null;
                AbstractC8693xv1 abstractC8693xv13 = (AbstractC8693xv1) this.S;
                WF1 c3 = AbstractC5313kO2.c((K61) this.Q, i10, c5941mu2.d, c2332Wk22, false, abstractC8693xv13.N);
                EnumC2135Un1 enumC2135Un12 = EnumC2135Un1.N;
                int i11 = abstractC8693xv13.O;
                C8400wk2 c8400wk22 = c5941mu2.b;
                c8400wk22.b(enumC2135Un12, c3, this.P, i11);
                AbstractC8443wv1.f(abstractC8443wv13, abstractC8693xv13, 0, Math.round(-c8400wk22.a.h()));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZW(Object obj, Object obj2, int i, Serializable serializable, int i2) {
        super(1);
        this.O = i2;
        this.Q = obj;
        this.R = obj2;
        this.P = i;
        this.S = serializable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZW(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(1);
        this.O = i2;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.P = i;
    }
}
