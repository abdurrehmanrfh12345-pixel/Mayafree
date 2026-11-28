package defpackage;

/* renamed from: uF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7774uF0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8274wF0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7774uF0(C8274wF0 c8274wF0, int i) {
        super(1);
        this.O = i;
        this.P = c8274wF0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC4022fF0 interfaceC4022fF0 = (InterfaceC4022fF0) this.P.a0.a();
                int b = interfaceC4022fF0.b();
                int i = 0;
                while (true) {
                    if (i >= b) {
                        i = -1;
                    } else if (!interfaceC4022fF0.getKey(i).equals(obj)) {
                        i++;
                    }
                }
                return Integer.valueOf(i);
            default:
                int intValue = ((Number) obj).intValue();
                C8274wF0 c8274wF0 = this.P;
                InterfaceC4022fF0 interfaceC4022fF02 = (InterfaceC4022fF0) c8274wF0.a0.a();
                if (intValue >= 0 && intValue < interfaceC4022fF02.b()) {
                    KX2.d(c8274wF0.E0(), null, 0, new C8024vF0(c8274wF0, intValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder h = AbstractC1815Rl1.h("Can't scroll to index ", intValue, ", it is out of bounds [0, ");
                h.append(interfaceC4022fF02.b());
                h.append(')');
                throw new IllegalArgumentException(h.toString().toString());
        }
    }
}
