package defpackage;

import android.os.Build;
import android.view.View;
import com.getmaya.android.MayaApplication;
import java.util.Iterator;

/* renamed from: mb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5862mb implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public C5862mb(C5129jf1 c5129jf1, InterfaceC7329sT interfaceC7329sT) {
        this.N = 4;
        this.O = c5129jf1;
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        Object d;
        String str;
        Object rk1;
        Object obj2 = null;
        switch (this.N) {
            case 0:
                C7700tx0 c7700tx0 = (C7700tx0) this.O;
                if (Build.VERSION.SDK_INT >= 34) {
                    C4372ge.a.a(c7700tx0.D(), (View) c7700tx0.O);
                } else {
                    c7700tx0.getClass();
                }
                return C0589Fq2.a;
            case 1:
                Object a = ((SC1) ((TC1) this.O)).Q.a(cs, obj);
                return a == EnumC7579tT.N ? a : C0589Fq2.a;
            case 2:
                C4838iV c4838iV = (C4838iV) this.O;
                boolean z = c4838iV.T.s() instanceof C2602Za0;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                return (z || (d = C4838iV.d(c4838iV, true, cs)) != EnumC7579tT.N) ? c0589Fq2 : d;
            case 3:
                ((UG1) this.O).N = obj;
                throw new C6712q(this);
            case 4:
                C5129jf1 c5129jf1 = (C5129jf1) this.O;
                AbstractC3876ef1 f = c5129jf1.f();
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                if (f != null && (str = f.U) != null && !str.equals("play_room")) {
                    try {
                        c5129jf1.i(ZR0.X, "play_room");
                        rk1 = c0589Fq22;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    SK1.a(rk1);
                }
                return c0589Fq22;
            case 5:
                EnumC4787iI0 enumC4787iI0 = (EnumC4787iI0) obj;
                MayaApplication mayaApplication = (MayaApplication) this.O;
                C5435kt0 c5435kt0 = EnumC6573pR0.O;
                String string = mayaApplication.getApplicationContext().getSharedPreferences("maya_marketing", 0).getString("entitlement", null);
                c5435kt0.getClass();
                Iterator it = EnumC6573pR0.T.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (TX2.b(((EnumC6573pR0) next).N, string)) {
                            obj2 = next;
                        }
                    }
                }
                EnumC6573pR0 enumC6573pR0 = (EnumC6573pR0) obj2;
                if (enumC6573pR0 == null) {
                    enumC6573pR0 = EnumC6573pR0.P;
                }
                int[] iArr = C0723Gy0.a;
                EnumC6573pR0 enumC6573pR02 = C0723Gy0.c ? EnumC6573pR0.R : enumC4787iI0 == EnumC4787iI0.P ? EnumC6573pR0.Q : (enumC4787iI0 == EnumC4787iI0.N || enumC4787iI0 == EnumC4787iI0.R) ? enumC6573pR0 : EnumC6573pR0.R;
                C0589Fq2 c0589Fq23 = C0589Fq2.a;
                if (enumC6573pR02 == enumC6573pR0) {
                    return c0589Fq23;
                }
                ((MayaApplication) this.O).getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putString("entitlement", enumC6573pR02.N).apply();
                AS as = AbstractC9072zR0.a;
                Object c = AbstractC9072zR0.c((MayaApplication) this.O, cs);
                return c == EnumC7579tT.N ? c : c0589Fq23;
            case 6:
                Object d2 = C1631Pr1.d((C1631Pr1) this.O, ((Boolean) obj).booleanValue(), cs);
                return d2 == EnumC7579tT.N ? d2 : C0589Fq2.a;
            case 7:
                ((Boolean) obj).getClass();
                C0204By1 c0204By1 = (C0204By1) this.O;
                KX2.d(c0204By1.v, null, 0, new C8955yy1(c0204By1, null), 3);
                return C0589Fq2.a;
            default:
                ((C2087Ub1) this.O).N.i(((Number) obj).floatValue());
                return C0589Fq2.a;
        }
    }

    public /* synthetic */ C5862mb(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }
}
