package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class EG extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final EG P = new EG(1, 0);
    public static final EG Q = new EG(1, 1);
    public static final EG R = new EG(1, 2);
    public static final EG S = new EG(1, 3);
    public static final EG T = new EG(1, 4);
    public static final EG U = new EG(1, 5);
    public static final EG V = new EG(1, 6);
    public static final EG W = new EG(1, 7);
    public static final EG X = new EG(1, 8);
    public static final EG Y = new EG(1, 9);
    public static final EG Z = new EG(1, 10);
    public static final EG a0 = new EG(1, 11);
    public static final EG b0 = new EG(1, 12);
    public static final EG c0 = new EG(1, 13);
    public static final EG d0 = new EG(1, 14);
    public static final EG e0 = new EG(1, 15);
    public static final EG f0 = new EG(1, 16);
    public static final EG g0 = new EG(1, 17);
    public static final EG h0 = new EG(1, 18);
    public static final EG i0 = new EG(1, 19);
    public static final EG j0 = new EG(1, 20);
    public static final EG k0 = new EG(1, 21);
    public static final EG l0 = new EG(1, 22);
    public static final EG m0 = new EG(1, 23);
    public static final EG n0 = new EG(1, 24);
    public static final EG o0 = new EG(1, 25);
    public static final EG p0 = new EG(1, 26);
    public static final EG q0 = new EG(1, 27);
    public static final EG r0 = new EG(1, 28);
    public static final EG s0 = new EG(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EG(int i, int i2) {
        super(i);
        this.O = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (r4.equals("live") == false) goto L72;
     */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        String str;
        String str2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        str = "";
        switch (this.O) {
            case 0:
                TK1 tk1 = (TK1) obj;
                tk1.b(0.5f);
                tk1.f(2);
                return c0589Fq2;
            case 1:
                return ((C4029fH) obj).c;
            case 2:
                return ((C4029fH) obj).c;
            case 3:
                String str3 = (String) obj;
                return AbstractC1564Pa2.l0(str3, ':', str3);
            case 4:
                return "- ".concat((String) obj);
            case 5:
                return ((EH) obj).a;
            case 6:
                C3031bI c3031bI = C3031bI.a;
                return C3031bI.c((String) obj);
            case 7:
                return ZH.N;
            case 8:
                return "- ".concat((String) obj);
            case 9:
                C4446gw1 c4446gw1 = (C4446gw1) obj;
                List list = CI.e;
                int ordinal = c4446gw1.d.ordinal();
                if (ordinal == 0) {
                    str2 = "[ ]";
                } else if (ordinal == 1) {
                    str2 = "[>]";
                } else if (ordinal == 2) {
                    str2 = "[x]";
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    str2 = "[!]";
                }
                String str4 = c4446gw1.e;
                str = AbstractC2396Xa2.p(str4) ^ true ? AbstractC1815Rl1.g("  (", AbstractC1564Pa2.p0(90, str4), ")") : "";
                StringBuilder i = AbstractC1815Rl1.i(str2, " ");
                i.append(c4446gw1.a);
                i.append(". ");
                return AbstractC6454oy.g(i, c4446gw1.b, str);
            case 10:
                return ((FI) obj).b;
            case 11:
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("url");
                String optString2 = jSONObject.optString("status");
                if (optString2 != null) {
                    int hashCode = optString2.hashCode();
                    if (hashCode != -1661628965) {
                        if (hashCode != -1309235419) {
                            if (hashCode == 3322092) {
                                break;
                            }
                        } else if (optString2.equals("expired")) {
                            str = " (ruki hui — plan khatam)";
                        }
                    } else if (optString2.equals("suspended")) {
                        String optString3 = jSONObject.optString("status_reason");
                        if (!(!AbstractC2396Xa2.p(optString3))) {
                            optString3 = null;
                        }
                        String concat = optString3 != null ? ": ".concat(optString3) : null;
                        str = AbstractC1815Rl1.g(" (host ne band ki", concat != null ? concat : "", ")");
                    }
                    return AbstractC1815Rl1.g("- ", optString, str);
                }
                str = AbstractC1815Rl1.g(" (", jSONObject.optString("status"), ")");
                return AbstractC1815Rl1.g("- ", optString, str);
            case 12:
                return ((FI) obj).b;
            case TYPE_UINT32_VALUE:
                return ((IK) obj).a.b;
            case TYPE_ENUM_VALUE:
                JSONObject jSONObject2 = (JSONObject) obj;
                String optString4 = jSONObject2.optString("name");
                int optInt = jSONObject2.optInt("docs");
                str = jSONObject2.optBoolean("private") ? " (private — sirf tum padh sakte ho)" : "";
                StringBuilder q = AbstractC5894mj.q("- ", optInt, optString4, ": ", " entries");
                q.append(str);
                return q.toString();
            case 15:
                return ((String) obj).concat("\n");
            case 16:
                return ((String) obj).concat("\n");
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(!TX2.b(((File) obj).getName(), ".maya"));
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(((File) obj).isFile());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                long a = ZK.a(((ZK) obj).a, C6048nL.t);
                return new C7619td(ZK.d(a), ZK.h(a), ZK.g(a), ZK.e(a));
            case 20:
                ((Number) obj).longValue();
                return c0589Fq2;
            case 21:
                return Boolean.valueOf(!(((InterfaceC0008Ab1) obj) instanceof NO));
            case 22:
                return (OJ1) obj;
            case 23:
                OJ1 oj1 = (OJ1) obj;
                oj1.c.p("Notion-Version", "2022-06-28");
                return oj1;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 25:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 26:
                return Long.valueOf(((C7817uQ) obj).e);
            case 27:
                return Long.valueOf(((C7817uQ) obj).a);
            case 28:
                return ((C3067bR) obj).a;
            default:
                return Long.valueOf(((C7571tR) obj).o);
        }
    }
}
