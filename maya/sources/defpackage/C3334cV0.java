package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: cV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3334cV0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3334cV0() {
        super(1);
        this.O = 4;
        this.P = "_display_name";
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.P;
        switch (this.O) {
            case 0:
                C6630pf1 c6630pf1 = (C6630pf1) obj;
                c6630pf1.a("home");
                c6630pf1.c = -1;
                c6630pf1.e = false;
                c6630pf1.e = TX2.b(str, "home");
                c6630pf1.f = false;
                c6630pf1.b = true;
                return c0589Fq2;
            case 1:
                QC qc = (QC) obj;
                if (!qc.a) {
                    str = "user";
                }
                return AbstractC2628Zg2.l(str, ": \"", AbstractC1564Pa2.p0(140, qc.b), "\"");
            case 2:
                QC qc2 = (QC) obj;
                if (qc2.a) {
                    str = "Maya";
                }
                StringBuilder i = AbstractC1815Rl1.i(str, ": ");
                i.append(qc2.b);
                return i.toString();
            case 3:
                return C8811yO1.a((C8811yO1) obj, 0L, 0L, 0L, 0, "deferred: " + str, 0L, 0L, System.currentTimeMillis(), false, false, 30463);
            case 4:
                return AbstractC6454oy.g(new StringBuilder(), str, " LIKE ?");
            case 5:
                return Boolean.valueOf(AbstractC1564Pa2.x(str, (String) obj, false));
            case 6:
                return C0779Hm0.n((String) obj, str);
            case 7:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.d;
                WA0[] wa0Arr2 = AbstractC9081zT1.a;
                WA0 wa0 = wa0Arr2[2];
                at1.a(c6332oT1, str);
                AT1 at12 = C8581xT1.n;
                WA0 wa02 = wa0Arr2[9];
                at12.a(c6332oT1, Float.valueOf(0.0f));
                return c0589Fq2;
            case 8:
                return C6432os1.a((C6432os1) obj, 0L, null, this.P, 0, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388543);
            case 9:
                return C6432os1.a((C6432os1) obj, 0L, null, this.P, 0, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388543);
            case 10:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                return C2954az1.p("friend.add", intValue, new C1727Qp1("to", str));
            case 11:
                int intValue2 = ((Number) obj).intValue();
                List list2 = C2954az1.a;
                return C2954az1.p("invite.cancel", intValue2, new C1727Qp1("invite", str));
            case 12:
                int intValue3 = ((Number) obj).intValue();
                List list3 = C2954az1.a;
                return C2954az1.p("room.chat_request", intValue3, new C1727Qp1("room", str));
            case TYPE_UINT32_VALUE:
                int intValue4 = ((Number) obj).intValue();
                List list4 = C2954az1.a;
                return C2954az1.p("room.leave", intValue4, new C1727Qp1("room", str));
            case TYPE_ENUM_VALUE:
                int intValue5 = ((Number) obj).intValue();
                List list5 = C2954az1.a;
                return C2954az1.p("profile.set", intValue5, new C1727Qp1("name", str));
            case 15:
                int intValue6 = ((Number) obj).intValue();
                List list6 = C2954az1.a;
                return C2954az1.v("friend.remove", intValue6, str, new C1727Qp1[0]);
            case 16:
                int intValue7 = ((Number) obj).intValue();
                List list7 = C2954az1.a;
                return C2954az1.p("room.start", intValue7, new C1727Qp1("room", str));
            case TYPE_SINT32_VALUE:
                int intValue8 = ((Number) obj).intValue();
                List list8 = C2954az1.a;
                return C2954az1.v("unblock", intValue8, str, new C1727Qp1[0]);
            case TYPE_SINT64_VALUE:
                Set set = AbstractC9013zC1.a;
                return Boolean.valueOf(AbstractC9013zC1.c(str, ((C8763yC1) obj).c));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C8763yC1 c8763yC1 = (C8763yC1) obj;
                Set set2 = AbstractC9013zC1.a;
                return new C1727Qp1(c8763yC1, Double.valueOf(AbstractC9013zC1.e(str, c8763yC1.c)));
            case 20:
                return Boolean.valueOf(TX2.b(((DJ1) obj).a, str));
            case 21:
                return Boolean.valueOf(((String) obj).equalsIgnoreCase(AbstractC1564Pa2.s0(str).toString()));
            case 22:
                return Boolean.valueOf(AbstractC2396Xa2.o(((R31) obj).b, str));
            case 23:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC9081zT1.e((C6332oT1) obj, str);
                return c0589Fq2;
            case 25:
                ((JSONObject) obj).put("name", str);
                return c0589Fq2;
            case 26:
                ((JSONObject) obj).put("name", str);
                return c0589Fq2;
            case 27:
                return Boolean.valueOf(AbstractC2396Xa2.o(((C6965r02) obj).a, str));
            case 28:
                return Boolean.valueOf(AbstractC2396Xa2.o(((C6965r02) obj).a, AbstractC1564Pa2.s0(str).toString()));
            default:
                return C8970z12.a((C8970z12) obj, null, null, null, this.P, null, null, false, 0, false, null, null, null, 0L, 32751);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3334cV0(String str, int i) {
        super(1);
        this.O = i;
        this.P = str;
    }
}
