package defpackage;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: or1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6428or1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6428or1(Object obj, int i) {
        super(1);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C1727Qp1 c1727Qp1;
        int i = 0;
        int i2 = 0;
        switch (this.O) {
            case 0:
                C6432os1 c6432os1 = (C6432os1) obj;
                C3924er1 c3924er1 = (C3924er1) this.P;
                return C6432os1.a(c6432os1, 0L, null, null, 8, c6432os1.d, null, "", c3924er1.a, c3924er1.b, c3924er1.c, null, 0L, false, false, false, false, 8372351);
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C1631Pr1 c1631Pr1 = (C1631Pr1) this.P;
                if (booleanValue) {
                    c1631Pr1.getClass();
                    return C4971j2.f.t(c1631Pr1.a).o();
                }
                c1631Pr1.getClass();
                return C4971j2.f.t(c1631Pr1.a).h().getString("access", null);
            case 2:
                C8190vu2 c8190vu2 = (C8190vu2) this.P;
                ViewParent parent = c8190vu2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(c8190vu2);
                }
                return c8190vu2;
            case 3:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                UL1 ul1 = (UL1) ((PX2) this.P);
                return C2954az1.p("room.dispute", intValue, new C1727Qp1("room", ul1.a), new C1727Qp1("seq", Integer.valueOf(ul1.b)));
            case 4:
                int intValue2 = ((Number) obj).intValue();
                List list2 = C2954az1.a;
                LY ly = (LY) this.P;
                return C2954az1.p("dm.read", intValue2, new C1727Qp1("from", ly.a), new C1727Qp1("seq", Long.valueOf(ly.e)));
            case 5:
                int intValue3 = ((Number) obj).intValue();
                List list3 = C2954az1.a;
                return C2954az1.p("profile.set", intValue3, new C1727Qp1("name", ((C3956ez1) ((RS2) this.P)).N));
            case 6:
                MotionEvent motionEvent = (MotionEvent) obj;
                InterfaceC0543Ff0 interfaceC0543Ff0 = ((SA1) this.P).b;
                (interfaceC0543Ff0 != null ? interfaceC0543Ff0 : null).l(motionEvent);
                return C0589Fq2.a;
            case 7:
                String str = (String) obj;
                C1727Qp1[] c1727Qp1Arr = (C1727Qp1[]) this.P;
                int length = c1727Qp1Arr.length;
                while (true) {
                    if (i < length) {
                        c1727Qp1 = c1727Qp1Arr[i];
                        if (!TX2.b(c1727Qp1.N, str)) {
                            i++;
                        }
                    } else {
                        c1727Qp1 = null;
                    }
                }
                if (c1727Qp1 != null) {
                    return (String) c1727Qp1.O;
                }
                return null;
            case 8:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                C7025rF1 c7025rF1 = (C7025rF1) this.P;
                synchronized (c7025rF1.b) {
                    try {
                        InterfaceC1974Sz0 interfaceC1974Sz0 = c7025rF1.c;
                        if (interfaceC1974Sz0 != null) {
                            M92 m92 = c7025rF1.r;
                            EnumC5526lF1 enumC5526lF1 = EnumC5526lF1.O;
                            m92.getClass();
                            m92.j(null, enumC5526lF1);
                            M92 m922 = C7025rF1.v;
                            interfaceC1974Sz0.g(cancellationException);
                            c7025rF1.o = null;
                            interfaceC1974Sz0.V(new C6916qo1(8, c7025rF1, th));
                        } else {
                            c7025rF1.d = cancellationException;
                            M92 m923 = c7025rF1.r;
                            EnumC5526lF1 enumC5526lF12 = EnumC5526lF1.N;
                            m923.getClass();
                            m923.j(null, enumC5526lF12);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C0589Fq2.a;
            case 9:
                ((YO) this.P).z(obj);
                return C0589Fq2.a;
            case 10:
                ((JF1) this.P).a((InterfaceC8222w20) obj);
                return C0589Fq2.a;
            case 11:
                return Boolean.valueOf(((C3534dI1) this.P).s.containsKey((String) obj));
            case 12:
                return Boolean.valueOf(TX2.b(((DJ1) obj).a, ((DJ1) this.P).a));
            case TYPE_UINT32_VALUE:
                ((GK1) this.P).getClass();
                return Boolean.valueOf(GK1.c((String) obj) != null);
            case TYPE_ENUM_VALUE:
                InterfaceC4055fN1 interfaceC4055fN1 = ((C3554dN1) this.P).c;
                return Boolean.valueOf(interfaceC4055fN1 != null ? interfaceC4055fN1.b(obj) : true);
            case 15:
                float floatValue = ((Number) obj).floatValue();
                C3816eQ1 c3816eQ1 = (C3816eQ1) this.P;
                float h = c3816eQ1.a.h() + floatValue + c3816eQ1.e;
                float k = BU2.k(h, 0.0f, c3816eQ1.d.h());
                boolean z = (h == k ? (char) 1 : (char) 0) ^ 1;
                C2663Zp1 c2663Zp1 = c3816eQ1.a;
                float h2 = k - c2663Zp1.h();
                int round = Math.round(h2);
                c2663Zp1.i(c2663Zp1.h() + round);
                c3816eQ1.e = h2 - round;
                if (z != 0) {
                    floatValue = h2;
                }
                return Float.valueOf(floatValue);
            case 16:
                ((C7819uQ1) this.P).r0.f0 = (GD0) obj;
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                long j = ((C7891ui1) obj).a;
                FQ1 fq1 = (FQ1) this.P;
                return new C7891ui1(FQ1.a(fq1, fq1.h, j, fq1.g));
            case TYPE_SINT64_VALUE:
                String str2 = (String) obj;
                List<C6074nR1> b = JY2.b(str2, (C8655xm) this.P);
                if (b.isEmpty()) {
                    return str2;
                }
                StringBuilder sb = new StringBuilder(str2.length());
                for (C6074nR1 c6074nR1 : b) {
                    sb.append((CharSequence) str2, i2, c6074nR1.a);
                    sb.append(c6074nR1.c);
                    i2 = c6074nR1.b;
                }
                sb.append((CharSequence) str2, i2, str2.length());
                return sb.toString();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC9081zT1.f((C6332oT1) obj, ((JL1) this.P).a);
                return C0589Fq2.a;
            case 20:
                ((ET1) this.P).c();
                return C0589Fq2.a;
            case 21:
                long j2 = ((C0411Dy0) obj).a;
                int[] iArr = (int[]) this.P;
                iArr[0] = (int) (j2 >> 32);
                iArr[1] = (int) (j2 & 4294967295L);
                return C0589Fq2.a;
            case 22:
                TK1 tk1 = (TK1) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.P;
                tk1.k(tk1.a() * shadowGraphicsLayerElement.b);
                tk1.l(shadowGraphicsLayerElement.c);
                tk1.e(shadowGraphicsLayerElement.d);
                tk1.c(shadowGraphicsLayerElement.e);
                tk1.m(shadowGraphicsLayerElement.f);
                return C0589Fq2.a;
            case 23:
                ((Number) obj).floatValue();
                return Float.valueOf(((PW) this.P).B(56));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TK1 tk12 = (TK1) obj;
                C2850aZ1 c2850aZ1 = (C2850aZ1) this.P;
                tk12.h(c2850aZ1.a0);
                tk12.i(c2850aZ1.b0);
                tk12.b(c2850aZ1.c0);
                tk12.q(c2850aZ1.d0);
                tk12.t(c2850aZ1.e0);
                tk12.k(c2850aZ1.f0);
                float f = c2850aZ1.g0;
                if (tk12.W != f) {
                    tk12.N |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    tk12.W = f;
                }
                float f2 = c2850aZ1.h0;
                if (tk12.X != f2) {
                    tk12.N |= 512;
                    tk12.X = f2;
                }
                tk12.g(c2850aZ1.i0);
                float f3 = c2850aZ1.j0;
                if (tk12.Z != f3) {
                    tk12.N |= 2048;
                    tk12.Z = f3;
                }
                tk12.p(c2850aZ1.k0);
                tk12.l(c2850aZ1.l0);
                tk12.e(c2850aZ1.m0);
                if (!TX2.b(null, null)) {
                    tk12.N |= 131072;
                }
                tk12.c(c2850aZ1.n0);
                tk12.m(c2850aZ1.o0);
                tk12.f(c2850aZ1.p0);
                return C0589Fq2.a;
            case 25:
                return Boolean.valueOf(AbstractC2396Xa2.o(((C8970z12) obj).a, ((C8970z12) this.P).a));
            case 26:
                if (obj instanceof T92) {
                    ((T92) obj).g(4);
                }
                ((C1056Kd1) this.P).a(obj);
                return C0589Fq2.a;
            case 27:
                C7986v52 c7986v52 = (C7986v52) this.P;
                if (!c7986v52.h) {
                    synchronized (c7986v52.f) {
                        C7736u52 c7736u52 = c7986v52.i;
                        Object obj2 = c7736u52.b;
                        int i3 = c7736u52.d;
                        C8871yd1 c8871yd1 = c7736u52.c;
                        if (c8871yd1 == null) {
                            c8871yd1 = new C8871yd1();
                            c7736u52.c = c8871yd1;
                            c7736u52.f.i(obj2, c8871yd1);
                        }
                        c7736u52.c(obj, i3, obj2, c8871yd1);
                    }
                }
                return C0589Fq2.a;
            case 28:
                InterfaceC5721m12 interfaceC5721m12 = (InterfaceC5721m12) ((C1955Su1) this.P).b.get((String) obj);
                if (interfaceC5721m12 != null) {
                    return interfaceC5721m12.a();
                }
                return null;
            default:
                C9204zy0 c9204zy0 = (C9204zy0) obj;
                return ((CharSequence) this.P).subSequence(c9204zy0.N, c9204zy0.O + 1).toString();
        }
    }
}
