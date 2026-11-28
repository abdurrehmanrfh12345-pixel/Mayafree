package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class YT1 {
    public static final void a(InterfaceC4022fF0 interfaceC4022fF0, Object obj, int i, Object obj2, TO to, int i2) {
        int i3;
        to.d0(1439843069);
        if ((i2 & 6) == 0) {
            i3 = (to.g(interfaceC4022fF0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= to.g(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= to.e(i) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= to.g(obj2) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            ((InterfaceC3053bN1) obj).e(obj2, AbstractC1416Np2.o(980966366, to, new C8217w1(i, interfaceC4022fF0, obj2)), to, 48);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1249Ma(interfaceC4022fF0, obj, i, obj2, i2);
        }
    }

    public static final String b(I i, Set set, C7158rm2 c7158rm2) {
        return i.l(c7158rm2) + (set.contains(c7158rm2.a) ? "  [PEHLE SE HAI: seedha call karo, run_tool nahi]" : "");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, WT1, java.lang.Object] */
    public static WT1 c(InterfaceC0959Jf0 interfaceC0959Jf0) {
        ?? obj = new Object();
        obj.Q = UX2.a(obj, interfaceC0959Jf0, obj);
        return obj;
    }
}
