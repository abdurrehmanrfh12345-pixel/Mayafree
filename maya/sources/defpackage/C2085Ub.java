package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: Ub, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2085Ub extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C2085Ub P = new C2085Ub(1, 0);
    public static final C2085Ub Q = new C2085Ub(1, 1);
    public static final C2085Ub R = new C2085Ub(1, 2);
    public static final C2085Ub S = new C2085Ub(1, 3);
    public static final C2085Ub T = new C2085Ub(1, 4);
    public static final C2085Ub U = new C2085Ub(1, 5);
    public static final C2085Ub V = new C2085Ub(1, 6);
    public static final C2085Ub W = new C2085Ub(1, 7);
    public static final C2085Ub X = new C2085Ub(1, 8);
    public static final C2085Ub Y = new C2085Ub(1, 9);
    public static final C2085Ub Z = new C2085Ub(1, 10);
    public static final C2085Ub a0 = new C2085Ub(1, 11);
    public static final C2085Ub b0 = new C2085Ub(1, 12);
    public static final C2085Ub c0 = new C2085Ub(1, 13);
    public static final C2085Ub d0 = new C2085Ub(1, 14);
    public static final C2085Ub e0 = new C2085Ub(1, 15);
    public static final C2085Ub f0 = new C2085Ub(1, 16);
    public static final C2085Ub g0 = new C2085Ub(1, 17);
    public static final C2085Ub h0 = new C2085Ub(1, 18);
    public static final C2085Ub i0 = new C2085Ub(1, 19);
    public static final C2085Ub j0 = new C2085Ub(1, 20);
    public static final C2085Ub k0 = new C2085Ub(1, 21);
    public static final C2085Ub l0 = new C2085Ub(1, 22);
    public static final C2085Ub m0 = new C2085Ub(1, 23);
    public static final C2085Ub n0 = new C2085Ub(1, 24);
    public static final C2085Ub o0 = new C2085Ub(1, 25);
    public static final C2085Ub p0 = new C2085Ub(1, 26);
    public static final C2085Ub q0 = new C2085Ub(1, 27);
    public static final C2085Ub r0 = new C2085Ub(1, 28);
    public static final C2085Ub s0 = new C2085Ub(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2085Ub(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return c0589Fq2;
            case 1:
                AbstractC0530Fc abstractC0530Fc = (AbstractC0530Fc) obj;
                abstractC0530Fc.getHandler().post(new RunnableC3604da(abstractC0530Fc.d0, 2));
                return c0589Fq2;
            case 2:
                return c0589Fq2;
            case 3:
                return c0589Fq2;
            case 4:
                return c0589Fq2;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 7:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 8:
                return ((C9127zf) obj).b;
            case 9:
                C9127zf c9127zf = (C9127zf) obj;
                StringBuilder sb = new StringBuilder("- ");
                sb.append(c9127zf.b);
                sb.append(" (");
                return AbstractC6454oy.g(sb, c9127zf.a, ")");
            case 10:
                C1685Qf c1685Qf = (C1685Qf) obj;
                return "'" + c1685Qf.a + "' = " + c1685Qf.c;
            case 11:
                return ((C9127zf) obj).b;
            case 12:
                return ((C9127zf) obj).b;
            case TYPE_UINT32_VALUE:
                return ((C9127zf) obj).b;
            case TYPE_ENUM_VALUE:
                return Boolean.TRUE;
            case 15:
                return AbstractC1564Pa2.s0((String) obj).toString();
            case 16:
                return AbstractC1564Pa2.s0((String) obj).toString();
            case TYPE_SINT32_VALUE:
                String str = ((O71) obj).f;
                return Boolean.valueOf(TX2.b(str, "identity") || TX2.b(str, "project") || TX2.b(str, "schedule"));
            case TYPE_SINT64_VALUE:
                W5.c((String) obj);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.TRUE;
            case 20:
                return Integer.valueOf(((C6906qm) obj).l);
            case 21:
                return ((C6906qm) obj).c;
            case 22:
                return Integer.valueOf(((C6906qm) obj).l);
            case 23:
                return ((C6906qm) obj).c;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Integer.valueOf(((C6906qm) obj).l);
            case 25:
                return ((C6906qm) obj).c;
            case 26:
                C4905im c4905im = C4905im.a;
                return Boolean.valueOf(C4905im.f((String) obj) != null);
            case 27:
                return c0589Fq2;
            case 28:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        }
    }
}
