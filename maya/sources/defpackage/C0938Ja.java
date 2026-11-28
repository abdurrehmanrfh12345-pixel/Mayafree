package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import java.util.Map;

/* renamed from: Ja, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0938Ja extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0938Ja(int i, long j) {
        super(1);
        this.O = i;
        this.P = j;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C3934eu c3934eu = (C3934eu) obj;
                float d = C5716m02.d(c3934eu.N.d()) / 2.0f;
                C4109fb m = VS2.m(c3934eu, d);
                int i = Build.VERSION.SDK_INT;
                long j = this.P;
                return c3934eu.b(new C5734m5(d, m, new C1725Qp(j, 5, i >= 29 ? C1829Rp.a.a(j, 5) : new PorterDuffColorFilter(AbstractC5216k03.j(j), AbstractC8078vS2.d(5))), 1));
            case 1:
                ((C6332oT1) obj).f(AbstractC6328oS1.c, new C6078nS1(EnumC2230Vl0.N, this.P, 2, true));
                return C0589Fq2.a;
            case 2:
                return Boolean.valueOf(((V90) obj).a == this.P);
            case 3:
                return Boolean.valueOf(this.P - ((C1922Sm0) obj).c > 30000);
            case 4:
                return Boolean.valueOf(this.P - ((C1818Rm0) obj).b > 60000);
            case 5:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                VF0 vf0 = (VF0) c1727Qp1.N;
                YF0 yf0 = (YF0) c1727Qp1.O;
                String str = vf0.c;
                String str2 = vf0.k.O;
                String a = IB0.a(yf0.b);
                StringBuilder o = AbstractC8195vw.o("- ", str, " [", str2, ", ");
                o.append(a);
                o.append("] ");
                o.append(vf0.g);
                String obj2 = AbstractC1564Pa2.u0(o.toString()).toString();
                long j2 = vf0.p;
                return AbstractC5894mj.j(obj2, (1 > j2 || j2 > this.P) ? "" : " - follow-up DUE");
            case 6:
                return Boolean.valueOf(((QO0) obj).a == this.P);
            case 7:
                return C8811yO1.a((C8811yO1) obj, 0L, 0L, 0L, 0, null, 0L, this.P, 0L, false, false, 31743);
            case 8:
                return Boolean.valueOf(this.P - ((Number) ((C1727Qp1) obj).O).longValue() > 180000);
            case 9:
                return Boolean.valueOf(((O71) obj).a == this.P);
            case 10:
                return Boolean.valueOf(((O71) obj).a == this.P);
            case 11:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, this.P, null, null, null, null, null, null, 0L, false, false, false, false, 8388351);
            case 12:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, this.P, null, null, null, null, null, null, 0L, false, false, false, false, 8388351);
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(this.P - ((Number) ((C1727Qp1) ((Map.Entry) obj).getValue()).O).longValue() > 1800000);
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(((R31) obj).a == this.P);
            case 15:
                return Boolean.valueOf(this.P - ((C4132fg2) obj).c > 2500);
            case 16:
                C1612Pm2 c1612Pm2 = (C1612Pm2) obj;
                return Boolean.valueOf(c1612Pm2.b >= 2 && this.P - c1612Pm2.c <= 5184000000L);
            case TYPE_SINT32_VALUE:
                C1612Pm2 c1612Pm22 = (C1612Pm2) obj;
                double l = (((r4 - r2) * 0.4d) + (BU2.l(c1612Pm22.d, 0, c1612Pm22.b) * 1.0d)) - (c1612Pm22.e * 1.5d);
                double d2 = 0.0d;
                if (l > 0.0d) {
                    double d3 = (this.P - c1612Pm22.c) / 86400000;
                    d2 = l * (d3 > 0.0d ? Math.pow(0.5d, d3 / 21.0d) : 1.0d);
                }
                return new C1727Qp1(c1612Pm22, Double.valueOf(d2));
            case TYPE_SINT64_VALUE:
                C0065Ap2 c0065Ap2 = (C0065Ap2) obj;
                return Boolean.valueOf(this.P - c0065Ap2.a <= 30000 && c0065Ap2.d != 0);
            default:
                return Boolean.valueOf(this.P >= ((C2392Wz2) obj).h);
        }
    }
}
