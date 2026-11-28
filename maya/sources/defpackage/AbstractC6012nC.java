package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;

/* renamed from: nC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6012nC implements InterfaceC2206Vf0 {
    public final InterfaceC5580lT N;
    public final int O;
    public final int P;

    public AbstractC6012nC(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        this.N = interfaceC5580lT;
        this.O = i;
        this.P = i2;
    }

    @Override // defpackage.InterfaceC1047Kb0
    public Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        Object c = AbstractC5815mP0.c(new C5512lC(interfaceC1151Lb0, this, null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC2206Vf0
    public final InterfaceC1047Kb0 b(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        InterfaceC5580lT interfaceC5580lT2 = this.N;
        InterfaceC5580lT I = interfaceC5580lT.I(interfaceC5580lT2);
        int i3 = this.P;
        int i4 = this.O;
        if (i2 == 1) {
            if (i4 != -3) {
                if (i != -3) {
                    if (i4 != -2) {
                        if (i != -2) {
                            i += i4;
                            if (i < 0) {
                                i = Reader.READ_DONE;
                            }
                        }
                    }
                }
                i = i4;
            }
            i2 = i3;
        }
        return (TX2.b(I, interfaceC5580lT2) && i == i4 && i2 == i3) ? this : d(I, i, i2);
    }

    public abstract Object c(TC1 tc1, CS cs);

    public abstract AbstractC6012nC d(InterfaceC5580lT interfaceC5580lT, int i, int i2);

    public InterfaceC1047Kb0 e() {
        return null;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        F30 f30 = F30.N;
        InterfaceC5580lT interfaceC5580lT = this.N;
        if (interfaceC5580lT != f30) {
            arrayList.add("context=" + interfaceC5580lT);
        }
        int i = this.O;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        int i2 = this.P;
        if (i2 != 1) {
            arrayList.add("onBufferOverflow=".concat(AbstractC5894mj.w(i2)));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return AT0.j(sb, SK.R(arrayList, ", ", null, null, null, 62), ']');
    }
}
