package defpackage;

import java.util.regex.Pattern;

/* renamed from: t7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7491t7 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7491t7(Object obj, Object obj2, int i, int i2) {
        super(0);
        this.O = i2;
        this.Q = obj;
        this.R = obj2;
        this.P = i;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        switch (this.O) {
            case 0:
                C8741y7 c8741y7 = (C8741y7) this.Q;
                C8237w6 c8237w6 = (C8237w6) this.R;
                int i = this.P;
                c8741y7.getClass();
                try {
                    C5009jB1 c5009jB1 = c8237w6.G;
                    synchronized (c5009jB1) {
                        try {
                            if (c5009jB1.a && !c5009jB1.b && !c5009jB1.c) {
                                c5009jB1.b = true;
                                if (Boolean.valueOf(C8741y7.L(c8741y7, c8237w6, i, "start")).booleanValue()) {
                                    c5009jB1.c = true;
                                    c5009jB1.d.setLength(0);
                                    c5009jB1.e = C8741y7.J(c8741y7, c8237w6, i, "start");
                                }
                            }
                        } finally {
                        }
                    }
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Throwable a = SK1.a(rk1);
                if (a != null) {
                    YK1.e("AGENTIC pre-tool text check failed (", a.getClass().getSimpleName(), ") - left as it was", c8741y7.r);
                }
                return C0589Fq2.a;
            default:
                Pattern pattern = ((C6534pH1) this.Q).N;
                CharSequence charSequence = (CharSequence) this.R;
                return YV2.a(pattern.matcher(charSequence), this.P, charSequence);
        }
    }
}
